package es.datawizzards.investia.comun.modelo;
import jakarta.persistence.*;

@Entity
@Table(name = "ACTIVO_FINANCIERO")
public class ActivoFinanciero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "ID_ACTIVO")
    private Integer idActivo;
    @Column (name = "TICKER")
    private String ticker;
    @Column (name = "NOMBRE")
    private String nombre;
    @Column (name = "DIVISA")
    private String divisa;
    @Column (name = "SECTOR")
    private String sector;

    public ActivoFinanciero(Integer idActivo, String ticker, String nombre, String divisa, String sector) {
        this.idActivo = idActivo;
        this.ticker = ticker;
        this.nombre = nombre;
        this.divisa = divisa;
        this.sector = sector;
    }

    public ActivoFinanciero(){

    }

    public Integer getIdActivo() {
        return idActivo;
    }

    public void setIdActivo(Integer idActivo) {
        this.idActivo = idActivo;
    }

    public String getTicker() {
        return ticker;
    }

    public void setTicker(String ticker) {
        this.ticker = ticker;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDivisa() {
        return divisa;
    }

    public void setDivisa(String divisa) {
        this.divisa = divisa;
    }

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    
}
