package es.gossan.sage.dto;

import java.io.Serializable;

public class ImpagoDTO implements Serializable {

    /**
     * serial uid
     */
    private static final long serialVersionUID = -3507358916763015568L;

    private String tipoFactura; // WTYP
    private String numFactura; // WNUM
    private String numLinea; // WLIG
    private String numVencLinea; // wdudlig;
    private String estado; // WZSTA
    private String numIncidencia; // WZOT
    private String dataLimitPagament;
    private boolean cobro; // true indica que la deuda se ha cobrado, false que es un impago.
    /*
     * codigos de error {0= ok, 1 = parametros obligatorios no informados, 2 Vencimiento no localizado, 3 el vencimiento no es ephos}
     */
    private Integer error; // werr
    private String message; // werrstr

    public ImpagoDTO() {
    }

    public String getTipoFactura() {
        return tipoFactura;
    }

    public void setTipoFactura(String tipoFactura) {
        this.tipoFactura = tipoFactura;
    }

    public String getNumFactura() {
        return numFactura;
    }

    public void setNumFactura(String numFactura) {
        this.numFactura = numFactura;
    }

    public String getNumLinea() {
        return numLinea;
    }

    public void setNumLinea(String numLinea) {
        this.numLinea = numLinea;
    }

    public String getNumVencLinea() {
        return numVencLinea;
    }

    public void setNumVencLinea(String numVencLinea) {
        this.numVencLinea = numVencLinea;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getNumIncidencia() {
        return numIncidencia;
    }

    public void setNumIncidencia(String numIncidencia) {
        this.numIncidencia = numIncidencia;
    }

    public Integer getError() {
        return error;
    }

    public void setError(Integer error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isCobro() {
        return cobro;
    }

    public void setCobro(boolean cobro) {
        this.cobro = cobro;
    }

    public String getDataLimitPagament() {
        return dataLimitPagament;
    }

    public void setDataLimitPagament(String dataLimitPagament) {
        this.dataLimitPagament = dataLimitPagament;
    }

}
