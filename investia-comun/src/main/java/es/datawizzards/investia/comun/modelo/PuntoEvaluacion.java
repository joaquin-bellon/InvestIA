package es.datawizzards.investia.comun.modelo;
import jakarta.persistence.*;


@Entity
@Table(name = "PUNTO_EVALUACION")
public class PuntoEvaluacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PUNTO")
    private Integer idPunto;

    @ManyToOne
    @JoinColumn(name = "ID_EVALUACION")
    private EvaluacionTesis evaluacion;

	@Enumerated(EnumType.STRING)
    @Column(name = "TIPO")
    private TipoPunto tipo;

    @Column(name = "TEXTO")
    private String texto;

    public PuntoEvaluacion() {
    }

    public PuntoEvaluacion(Integer idPunto, EvaluacionTesis evaluacion, TipoPunto tipo, String texto) {
        this.idPunto = idPunto;
        this.evaluacion = evaluacion;
        this.tipo = tipo;
        this.texto = texto;
    }

    public Integer getIdPunto() {
        return idPunto;
    }

    public EvaluacionTesis getEvaluacion() {
        return evaluacion;
    }

    public TipoPunto getTipo() {
        return tipo;
    }

    public String getTexto() {
        return texto;
    }

	public void setIdPunto(Integer idPunto) {
		this.idPunto = idPunto;
	}

	public void setEvaluacion(EvaluacionTesis evaluacion) {
		this.evaluacion = evaluacion;
	}

	public void setTipo(TipoPunto tipo) {
		this.tipo = tipo;
	}

	public void setTexto(String texto) {
		this.texto = texto;
	}
}
