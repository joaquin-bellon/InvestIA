package es.datawizzards.investia.comun.modelo;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Entity
@Table(name = "POSICION_CARTERA")
public class PosicionCartera {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_POSICION")
    private Integer idPosicion;

    @ManyToOne
    @JoinColumn(name = "ID_USUARIO")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "ID_ACTIVO")
    private ActivoFinanciero activo;
    @Column(name = "CANTIDAD")
    private BigDecimal cantidad;
    @Column(name = "PRECIO_COMPRA")
    private BigDecimal precioCompra;
    @Column(name = "PRECIO_SALIDA")
    private BigDecimal precioSalida;
    @Column(name = "FECHA_COMPRA")
    private LocalDate fechaCompra;
    @Column(name = "FECHA_SALIDA")
    private LocalDate fechaSalida;

    public PosicionCartera(Integer idPosicion, Usuario usuario, ActivoFinanciero activo, BigDecimal cantidad,
            BigDecimal precioCompra,
            BigDecimal precioSalida, LocalDate fechaCompra, LocalDate fechaSalida) {
        this.idPosicion = idPosicion;
        this.usuario = usuario;
        this.activo = activo;
        this.cantidad = cantidad;
        this.precioCompra = precioCompra;
        this.precioSalida = precioSalida;
        this.fechaCompra = fechaCompra;
        this.fechaSalida = fechaSalida;
    }

    public PosicionCartera() {

    }

    public Integer getIdPosicion() {
        return idPosicion;
    }

    public void setIdPosicion(Integer idPosicion) {
        this.idPosicion = idPosicion;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public ActivoFinanciero getActivo() {
        return activo;
    }

    public void setActivo(ActivoFinanciero activo) {
        this.activo = activo;
    }

    public BigDecimal getCantidad() {
        return cantidad;
    }

    public void setCantidad(BigDecimal cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioCompra() {
        return precioCompra;
    }

    public void setPrecioCompra(BigDecimal precioCompra) {
        this.precioCompra = precioCompra;
    }

    public BigDecimal getPrecioSalida() {
        return precioSalida;
    }

    public void setPrecioSalida(BigDecimal precioSalida) {
        this.precioSalida = precioSalida;
    }

    public LocalDate getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(LocalDate  fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }
    


}
