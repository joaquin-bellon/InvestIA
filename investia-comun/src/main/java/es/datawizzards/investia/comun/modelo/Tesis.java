package es.datawizzards.investia.comun.modelo;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "TESIS")
public class Tesis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_TESIS")
    private Integer idTesis;

    @ManyToOne
    @JoinColumn(name = "ID_POSICION")  
    private PosicionCartera posicionCartera;

    @Column(name = "FECHA_TESIS")
    private LocalDate fecha;

    @Column(name = "DESARROLLO_TESIS")
    private String desarrolloTesis;

    @Enumerated(EnumType.STRING)
    @Column(name = "TIPO_ANALISIS")
    private TipoAnalisis tipoAnalisis;

    public Tesis() {

    }

    public Tesis(Integer idTesis, PosicionCartera posicionCartera, LocalDate fecha, String desarrolloTesis, TipoAnalisis tipoAnalisis) {
        this.idTesis = idTesis;
        this.posicionCartera = posicionCartera;
        this.fecha = fecha;
        this.desarrolloTesis = desarrolloTesis;
        this.tipoAnalisis = tipoAnalisis;
    }

    public Integer getIdTesis() {
        return idTesis;
    }

    public void setIdTesis(Integer idTesis) {
        this.idTesis = idTesis;
    }

    public PosicionCartera getPosicionCartera() {
        return posicionCartera;
    }

    public void setPosicionCartera(PosicionCartera posicionCartera) {
        this.posicionCartera = posicionCartera;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getDesarrolloTesis() {
        return desarrolloTesis;
    }

    public void setDesarrolloTesis(String desarrolloTesis) {
        this.desarrolloTesis = desarrolloTesis;
    }

    public TipoAnalisis getTipoAnalisis() {
        return tipoAnalisis;
    }

    public void setTipoAnalisis(TipoAnalisis tipoAnalisis) {
        this.tipoAnalisis = tipoAnalisis;
    }

}
