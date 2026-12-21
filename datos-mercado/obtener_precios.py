import yfinance as yf
import pandas as pd
import numpy as np
import sys
import json

class TickerNoEncontrado(Exception):
    pass

def datos_superior(tickerString):
    df = yf.Ticker(tickerString)
    info = df.info
    if info.get("regularMarketPrice") is None:
        raise TickerNoEncontrado(f"Ticker no encontrado: {tickerString}")
    ticker = info.get("symbol")
    ultimoPrecio = info.get("regularMarketPrice")
    porcentajeCambio = info.get("regularMarketChangePercent")
    return {
        "ticker": ticker,
        "ultimoPrecio": ultimoPrecio,
        "porcentajeCambio": porcentajeCambio
    }

def datos_panel(tickerString):
    info = yf.Ticker(tickerString).info
    if info.get("regularMarketPrice") is None:
        raise TickerNoEncontrado(f"Ticker no encontrado: {tickerString}")

    precio = info.get("regularMarketPrice")
    minimo52 = info.get("fiftyTwoWeekLow")
    maximo52 = info.get("fiftyTwoWeekHigh")
    capitalizacion = info.get("marketCap")
    flujoCajaLibre = info.get("freeCashflow")
    objetivoMedio = info.get("targetMeanPrice")

    datos = {}

    datos["cabecera"] = {
        "nombre": info.get("longName"),
        "divisa": info.get("currency"),
        "sector": info.get("sector"),
        "precio": precio,
        "cambio": info.get("regularMarketChangePercent"),
        "apertura": info.get("regularMarketOpen"),
        "cierre": info.get("regularMarketPreviousClose"),
        "minimo": info.get("dayLow"),
        "maximo": info.get("dayHigh"),
        "minimo52": minimo52,
        "maximo52": maximo52,
        "precioVS52": round((precio - maximo52) / maximo52 * 100, 2) if precio and maximo52 else None,
    }

    datos["estadisticas"] = {
        "capitalizacion": capitalizacion,
        "valorEmpresa": info.get("enterpriseValue"),
        "PER": info.get("trailingPE"),
        "BPA": info.get("trailingEps"),
        "rentabilidadDividendos": info.get("dividendYield"),
        "payout": info.get("payoutRatio"),
        "fechaDividendos": info.get("exDividendDate"),
        "volumen": info.get("volume"),
        "volumenMedio": info.get("averageVolume"),
        "numeroAcciones": info.get("sharesOutstanding"),
        "ProximosResultados": info.get("earningsDate"),
    }

    datos["analistas"] = {
        "objetivoMedio": objetivoMedio,
        "objetivoMinimo": info.get("targetLowPrice"),
        "objetivoMaximo": info.get("targetHighPrice"),
        "potencial": round((objetivoMedio - precio) / precio * 100, 2) if objetivoMedio and precio else None,
        "recomendacion": info.get("recommendationKey"),
        "numeroAnalistas": info.get("numberOfAnalystOpinions"),
    }

    datos["fundamental"] = {
        "PerFuturo": info.get("forwardPE"),
        "PEG": info.get("trailingPegRatio"),
        "P/VC": info.get("priceToBook"),
        "EVEBITDA": info.get("enterpriseToEbitda"),
        "ingresos": info.get("totalRevenue"),
        "crecimientoIngresos": info.get("revenueGrowth"),
        "crecimientoGanancias": info.get("earningsGrowth"),
        "margenBruto": info.get("grossMargins"),
        "margenOperativo": info.get("operatingMargins"),
        "margenBeneficio": info.get("profitMargins"),
        "ROE": info.get("returnOnEquity"),
        "ROA": info.get("returnOnAssets"),
        "deudaPatrimonio": info.get("debtToEquity"),
        "ratioCorriente": info.get("currentRatio"),
        "efectivo": info.get("totalCash"),
        "deudaTotal": info.get("totalDebt"),
        "flujoCajaLibre": flujoCajaLibre,
        "rentabilidadFlujoCajaLibre": round(float(flujoCajaLibre) / float(capitalizacion), 2) if capitalizacion and flujoCajaLibre else None,
        "porcentajeDirectivos": info.get("heldPercentInsiders"),
        "porcentajeInstituciones": info.get("heldPercentInstitutions"),
        "porcentajeCorto": info.get("shortPercentOfFloat"),
    }

    datos["tecnico"] = {
        "mediaMovil50": info.get("fiftyDayAverage"),
        "mediaMovil200": info.get("twoHundredDayAverage"),
        "beta": info.get("beta"),
        **datos_tecnicos(tickerString),
    }

    return datos


def datos_tecnicos(tickerString):
    cierre = yf.Ticker(tickerString).history(period="1y", interval="1d")["Close"].dropna()
    cierreIndice = yf.Ticker("^GSPC").history(period="1y", interval="1d")["Close"].dropna()
    cierre.index = cierre.index.tz_localize(None).normalize()
    cierreIndice.index = cierreIndice.index.tz_localize(None).normalize()

    rentabilidades = cierre.pct_change().dropna()
    rentabilidadesIndice = cierreIndice.pct_change().dropna()

    variacion = cierre.diff()
    ganancia = variacion.clip(lower=0).ewm(alpha=1/14, adjust=False).mean()
    perdida = -variacion.clip(upper=0).ewm(alpha=1/14, adjust=False).mean()
    rsi = 100 - 100 / (1 + ganancia / perdida)

    macd = cierre.ewm(span=12, adjust=False).mean() - cierre.ewm(span=26, adjust=False).mean()
    senal = macd.ewm(span=9, adjust=False).mean()

    media20 = cierre.rolling(20).mean()
    desviacion20 = cierre.rolling(20).std()

    return {
        "rsi": round(float(rsi.iloc[-1]), 2),
        "macd": round(float(macd.iloc[-1]), 2),
        "macdSenal": round(float(senal.iloc[-1]), 2),
        "bollingerSuperior": round(float(media20.iloc[-1] + 2 * desviacion20.iloc[-1]), 2),
        "bollingerMedia": round(float(media20.iloc[-1]), 2),
        "bollingerInferior": round(float(media20.iloc[-1] - 2 * desviacion20.iloc[-1]), 2),
        "volatilidad": round(float(rentabilidades.std() * np.sqrt(252) * 100), 2),
        "maximaCaida": round(float((cierre / cierre.cummax() - 1).min() * 100), 2),
        "sharpe": round(float(rentabilidades.mean() / rentabilidades.std() * np.sqrt(252)), 2),
        "correlacionSP500": round(float(rentabilidades.corr(rentabilidadesIndice)), 2),
    }


def datos_cartera(tickerString):
    df = yf.Ticker(tickerString)
    info = df.info
    if info.get("regularMarketPrice") is None:
        raise TickerNoEncontrado(f"Ticker no encontrado: {tickerString}")
    ticker = info.get("symbol")
    ultimoPrecio = info.get("regularMarketPrice")
    porcentajeCambio = info.get("regularMarketChangePercent")
    dividend = info.get("dividendRate")
    return {
        "ticker": ticker,
        "ultimoPrecio": ultimoPrecio,
        "porcentajeCambio": porcentajeCambio,
        "dividend": dividend
    }

def datos_historico(tickerString, periodo, intervalo):
    df = yf.Ticker(tickerString)
    historial = df.history(period=periodo, interval=intervalo)
    historial = historial.dropna(subset=["Close"])
    if historial.empty:
        raise TickerNoEncontrado(f"Ticker no encontrado: {tickerString}")
    if intervalo.endswith("m") or intervalo.endswith("h"):
        historial["time"]= historial.index.as_unit("s").astype("int64")
    else:
        historial["time"] = historial.index.strftime('%Y-%m-%d')

    precio = historial[["time", "Close"]].rename(columns={"Close": "value"}).to_dict(orient="records")

    return precio

try:
    tipoDato = sys.argv[1]
    tickerString = sys.argv[2]

    if tipoDato == "superior":
        datos = datos_superior(tickerString)
    elif tipoDato == "historico":
        periodo = sys.argv[3]
        intervalo = sys.argv[4]
        datos = datos_historico(tickerString, periodo, intervalo)
    elif tipoDato == "cartera":
        datos = datos_cartera(tickerString)
    elif tipoDato == "panel":
        datos = datos_panel(tickerString)
    else:
        raise ValueError(f"Tipo de dato no válido: {tipoDato}")

    json.dump(datos, sys.stdout, indent=4, ensure_ascii=False, allow_nan=False)


except TickerNoEncontrado as error:
    json.dump({"error":str(error)}, sys.stdout,ensure_ascii=False)
    sys.exit(3)

except Exception as error:
    json.dump({"error": str(error)}, sys.stdout, ensure_ascii=False)
    sys.exit(1)