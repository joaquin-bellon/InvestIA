package es.datawizzards.investia.comun.modelo;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "EVALUACION_TESIS")
public class EvaluacionTesis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_EVALUACION")
    private Integer idEvaluacion;

    @ManyToOne
    @JoinColumn(name = "ID_TESIS")
    private Tesis tesis;

    @Column(name = "PUNTUACION")
    private Double puntuacion;

    @Column(name = "MODELO")
    private String modelo;

    @Column(name = "FECHA_EVALUACION")
    private LocalDate fecha;

    public EvaluacionTesis(Integer idEvaluacion, Tesis tesis, Double puntuacion,
            String modelo, LocalDate fecha) {
        this.idEvaluacion = idEvaluacion;
        this.tesis = tesis;
        this.puntuacion = puntuacion;
        this.modelo = modelo;
        this.fecha = fecha;
    }

    public EvaluacionTesis() {

    }

    public Integer getIdEvaluacion() {
        return idEvaluacion;
    }

    public Tesis getTesis() {
        return tesis;
    }

    public Double getPuntuacion() {
        return puntuacion;
    }

    public String getModelo() {
        return modelo;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setIdEvaluacion(Integer idEvaluacion) {
        this.idEvaluacion = idEvaluacion;
    }

    public void setTesis(Tesis tesis) {
        this.tesis = tesis;
    }

    public void setPuntuacion(Double puntuacion) {
        this.puntuacion = puntuacion;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

}
