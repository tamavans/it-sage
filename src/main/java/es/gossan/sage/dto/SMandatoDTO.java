package es.gossan.sage.dto;

import java.io.Serializable;
import java.util.Date;

public class SMandatoDTO implements Serializable {

    /**
     * serial uid
     */
    private static final long serialVersionUID = 9028716928408932933L;

    private Long codCliente;

    private String bpcNum;
    private String contrato;

    private String refRemesa;
    private String paisBank;
    private String nomBank;
    private String ccc;
    private String bicCode;

    private Date fechaFirmaContrato;
    private String lugarFirmaContrato;

    public SMandatoDTO() {
    }

    /**
     * @return the codCliente
     */
    public final Long getCodCliente() {
        return codCliente;
    }

    /**
     * @param codCliente
     *            the codCliente to set
     */
    public final void setCodCliente(Long codCliente) {
        this.codCliente = codCliente;
    }

    /**
     * @return the refRemesa
     */
    public final String getRefRemesa() {
        return refRemesa;
    }

    /**
     * @param refRemesa
     *            the refRemesa to set
     */
    public final void setRefRemesa(String refRemesa) {
        this.refRemesa = refRemesa;
    }

    /**
     * @return the bpcNum
     */
    public final String getBpcNum() {
        return bpcNum;
    }

    /**
     * @param bpcNum
     *            the bpcNum to set
     */
    public final void setBpcNum(String bpcNum) {
        this.bpcNum = bpcNum;
    }

    /**
     * @return the ccc
     */
    public final String getCcc() {
        return ccc;
    }

    /**
     * @param ccc
     *            the ccc to set
     */
    public final void setCcc(String ccc) {
        this.ccc = ccc;
    }

    /**
     * @return the bicCode
     */
    public final String getBicCode() {
        return bicCode;
    }

    /**
     * @param bicCode
     *            the bicCode to set
     */
    public final void setBicCode(String bicCode) {
        this.bicCode = bicCode;
    }

    /**
     * @return the fechaFirmaContrato
     */
    public final Date getFechaFirmaContrato() {
        return fechaFirmaContrato;
    }

    /**
     * @param fechaFirmaContrato
     *            the fechaFirmaContrato to set
     */
    public final void setFechaFirmaContrato(Date fechaFirmaContrato) {
        this.fechaFirmaContrato = fechaFirmaContrato;
    }

    /**
     * @return the lugarFirmaContrato
     */
    public final String getLugarFirmaContrato() {
        return lugarFirmaContrato;
    }

    /**
     * @param lugarFirmaContrato
     *            the lugarFirmaContrato to set
     */
    public final void setLugarFirmaContrato(String lugarFirmaContrato) {
        this.lugarFirmaContrato = lugarFirmaContrato;
    }

    public String getContrato() {
        return contrato;
    }

    public void setContrato(String contrato) {
        this.contrato = contrato;
    }

    public String getNomBank() {
        return nomBank;
    }

    public void setNomBank(String nomBank) {
        this.nomBank = nomBank;
    }

    public String getPaisBank() {
        return paisBank;
    }

    public void setPaisBank(String paisBank) {
        this.paisBank = paisBank;
    }

}
