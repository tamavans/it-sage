package es.gossan.sage.dto;

// Referenced classes of package es.gossan.sage.dto:
//            DatosConexion

public class SFacturaDTO {

    /**
     * serial uid
     */
    private static final long serialVersionUID = -2435897431964650402L;

    public SFacturaDTO() {
    }

    public final Long getCodCliente() {
        return codCliente;
    }

    public final void setCodCliente(Long codCliente) {
        this.codCliente = codCliente;
    }

    public final Long getNumFactIntero() {
        return numFactIntero;
    }

    public final void setNumFactIntero(Long numFactIntero) {
        this.numFactIntero = numFactIntero;
    }

    public final String getNombreFactura() {
        return nombreFactura;
    }

    public final void setNombreFactura(String nombreFactura) {
        this.nombreFactura = nombreFactura;
    }

    public final String getFechaPago() {
        return fechaPago;
    }

    public final void setFechaPago(String fechaPago) {
        this.fechaPago = fechaPago;
    }

    public final String getEstado() {
        return estado;
    }

    public final void setEstado(String estado) {
        this.estado = estado;
    }

    public final String getMotivoDevolucion() {
        return motivoDevolucion;
    }

    public final void setMotivoDevolucion(String motivoDevolucion) {
        this.motivoDevolucion = motivoDevolucion;
    }

    private Long codCliente;
    private Long numFactIntero;
    private String nombreFactura;
    private String fechaPago;
    private String estado;
    private String motivoDevolucion;
}
