public class EvaluacionTesis {

    private int idEvaluacion;
    private int idTesis;
    private decimal puntuacion;
    private String fortalezas;
    private String riesgos;
    private String modelo;
    private Date fecha;


    public EvaluacionTesis(int idEvaluacion, int idTesis, decimal puntuacion, String fortalezas, String riesgos,
            String modelo, Date fecha) {
        this.idEvaluacion = idEvaluacion;
        this.idTesis = idTesis;
        this.puntuacion = puntuacion;
        this.fortalezas = fortalezas;
        this.riesgos = riesgos;
        this.modelo = modelo;
        this.fecha = fecha;
    }

    public EvaluacionTesis(){

    }


    public int getIdEvaluacion() {
        return idEvaluacion;
    }

    public int getIdTesis() {
        return idTesis;
    }

    public double getPuntuacion() {
        return puntuacion;
    }

    public String getFortalezas() {
        return fortalezas;
    }

    public String getRiesgos() {
        return riesgos;
    }

    public String getModelo() {
        return modelo;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setIdEvaluacion(int idEvaluacion) {
        this.idEvaluacion = idEvaluacion;
    }

    public void setIdTesis(int idTesis) {
        this.idTesis = idTesis;
    }

    public void setPuntuacion(decimal puntuacion) {
        this.puntuacion = puntuacion;
    }

    public void setFortalezas(String fortalezas) {
        this.fortalezas = fortalezas;
    }

    public void setRiesgos(String riesgos) {
        this.riesgos = riesgos;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
    
    

}
