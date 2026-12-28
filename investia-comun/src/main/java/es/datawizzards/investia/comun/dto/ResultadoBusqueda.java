package es.datawizzards.investia.comun.dto;

public class ResultadoBusqueda {
    private String symbol;
    private String longname;
    private String exchDisp;
    private String sector;

    public ResultadoBusqueda() {
    }


    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }
    public void setLongname(String longname) {
        this.longname = longname;
    }
    public void setExchDisp(String exchDisp) {
        this.exchDisp = exchDisp;
    }
    public void setSector(String sector) {
        this.sector = sector;
    }
    public String getSymbol() {
        return symbol;
    }
    public String getLongname() {
        return longname;
    }
    public String getExchDisp() {
        return exchDisp;
    }
    public String getSector() {
        return sector;
    }

    


}
