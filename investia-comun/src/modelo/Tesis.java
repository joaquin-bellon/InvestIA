public class Tesis {

    private int idTesis;
    private int idPosicion;
    private Date fecha;
    private String desarrolloTesis;
    private String tipoAnalisis;

    public Tesis(){

    }

    public Tesis(int idTesis, int idPosicion, Date fecha, String desarrolloTesis, String tipoAnalisis) {
        this.idTesis = idTesis;
        this.idPosicion = idPosicion;
        this.fecha = fecha;
        this.desarrolloTesis = desarrolloTesis;
        this.tipoAnalisis = tipoAnalisis;
    }

    public int getIdTesis() {
        return idTesis;
    }

    public void setIdTesis(int idTesis) {
        this.idTesis = idTesis;
    }

    public int getIdPosicion() {
        return idPosicion;
    }

    public void setIdPosicion(int idPosicion) {
        this.idPosicion = idPosicion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getDesarrolloTesis() {
        return desarrolloTesis;
    }

    public void setDesarrolloTesis(String desarrolloTesis) {
        this.desarrolloTesis = desarrolloTesis;
    }

    public String getTipoAnalisis() {
        return tipoAnalisis;
    }

    public void setTipoAnalisis(String tipoAnalisis) {
        this.tipoAnalisis = tipoAnalisis;
    }
    

}
