public class ActivoFinanciero {

    private int idActivo;
    private String ticker;
    private String nombre;
    private String divisa;
    private String sector;

    public ActivoFinanciero(int idActivo, String ticker, String nombre, String divisa, String sector) {
        this.idActivo = idActivo;
        this.ticker = ticker;
        this.nombre = nombre;
        this.divisa = divisa;
        this.sector = sector;
    }

    public ActivoFinanciero(){

    }

    public int getIdActivo() {
        return idActivo;
    }

    public void setIdActivo(int idActivo) {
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
