public class PosicionCartera {

    private int idPosicion;
    private int idUsuario;
    private int idActivo;
    private decimal cantidad;
    private decimal precioCompra, precioSalida;
    private Date fechaCompra, fechaSalida;

    public PosicionCartera(int idPosicion, int idUsuario, int idActivo, decimal cantidad, decimal precioCompra,
            decimal precioSalida, Date fechaCompra, Date fechaSalida) {
        this.idPosicion = idPosicion;
        this.idUsuario = idUsuario;
        this.idActivo = idActivo;
        this.cantidad = cantidad;
        this.precioCompra = precioCompra;
        this.precioSalida = precioSalida;
        this.fechaCompra = fechaCompra;
        this.fechaSalida = fechaSalida;
    }
    
    public PosicionCartera(){

    }

    public int getIdPosicion() {
        return idPosicion;
    }

    public void setIdPosicion(int idPosicion) {
        this.idPosicion = idPosicion;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdActivo() {
        return idActivo;
    }

    public void setIdActivo(int idActivo) {
        this.idActivo = idActivo;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(decimal cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioCompra() {
        return precioCompra;
    }

    public void setPrecioCompra(decimal precioCompra) {
        this.precioCompra = precioCompra;
    }

    public double getPrecioSalida() {
        return precioSalida;
    }

    public void setPrecioSalida(decimal precioSalida) {
        this.precioSalida = precioSalida;
    }

    public Date getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(Date fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public Date getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(Date fechaSalida) {
        this.fechaSalida = fechaSalida;
    }
    


}
