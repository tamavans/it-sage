package es.gossan.sage.dto;

import java.io.Serializable;

// Referenced classes of package es.gossan.sage.dto:
//            DatosConexion

public class SClienteDTO implements Serializable {

    private static final long serialVersionUID = 0x63a124fda18f3970L;

    private Long codCliente; // id sage sin formato
    private String nContrato; // num contrato para la direccion

    private String bpcnum; // id sage con formato

    private String nombre;
    private String apellido1;
    private String apellido2;
    private String identificador;
    private Long tipoIdentificador;
    private String catCliente;
    private String tipoCatCliente;
    private String cuentaContable;
    private String activo; // 1 no activo, 2 activo.
    private String idioma;

    private String iban;
    private String nombreBanco;
    private String bic;

    private String telf1;
    private String telf2;
    private String fax;
    private String mail;

    // codigo de direccion
    private String BPCADD;
    // facturacion
    private String fPais;
    private String fPaisNom;
    private String fProvincia;
    private String fLocalidad;
    private String fCPostal;
    private String fCalle;
    private String fNumero;

    // instalacion
    private String iPais;
    private String iPaisNom;
    private String iProvincia;
    private String iLocalidad;
    private String iCPostal;
    private String iCalle;
    private String iNumero;

    private SMandatoDTO mandato;

    private boolean formaPagoBanco = false;

    public SClienteDTO() {
    }

    public final Long getCodCliente() {
        return codCliente;
    }

    public final void setCodCliente(Long codCliente) {
        this.codCliente = codCliente;
    }

    public final String getNombre() {
        return nombre;
    }

    public final void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public final String getApellido1() {
        return apellido1;
    }

    public final void setApellido1(String apellido1) {
        this.apellido1 = apellido1;
    }

    public final String getApellido2() {
        return apellido2;
    }

    public final void setApellido2(String apellido2) {
        this.apellido2 = apellido2;
    }

    public final String getIdentificador() {
        return identificador;
    }

    public final void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    public final Long getTipoIdentificador() {
        return tipoIdentificador;
    }

    public final void setTipoIdentificador(Long tipoIdentificador) {
        this.tipoIdentificador = tipoIdentificador;
    }

    public final String getCatCliente() {
        return catCliente;
    }

    public final void setCatCliente(String catCliente) {
        this.catCliente = catCliente;
    }

    public final String getTipoCatCliente() {
        return tipoCatCliente;
    }

    public final void setTipoCatCliente(String tipoCatCliente) {
        this.tipoCatCliente = tipoCatCliente;
    }

    public final String getIban() {
        return iban;
    }

    public final void setIban(String iban) {
        this.iban = iban;
    }

    public final String getNombreBanco() {
        return nombreBanco;
    }

    public final void setNombreBanco(String nombreBanco) {
        this.nombreBanco = nombreBanco;
    }

    public final String getBic() {
        return bic;
    }

    public final void setBic(String bic) {
        this.bic = bic;
    }

    public final String getTelf1() {
        return telf1;
    }

    public final void setTelf1(String telf1) {
        this.telf1 = telf1;
    }

    public final String getTelf2() {
        return telf2;
    }

    public final void setTelf2(String telf2) {
        this.telf2 = telf2;
    }

    public final String getFax() {
        return fax;
    }

    public final void setFax(String fax) {
        this.fax = fax;
    }

    public final String getMail() {
        return mail;
    }

    public final void setMail(String mail) {
        this.mail = mail;
    }

    public final String getBpcnum() {
        return bpcnum;
    }

    public final void setBpcnum(String bpcnum) {
        this.bpcnum = bpcnum;
    }

    /**
     * @return the fPais
     */
    public final String getfPais() {
        return fPais;
    }

    /**
     * @param fPais
     *            the fPais to set
     */
    public final void setfPais(String fPais) {
        this.fPais = fPais;
    }

    /**
     * @return the fProvincia
     */
    public final String getfProvincia() {
        return fProvincia;
    }

    /**
     * @param fProvincia
     *            the fProvincia to set
     */
    public final void setfProvincia(String fProvincia) {
        this.fProvincia = fProvincia;
    }

    /**
     * @return the fLocalidad
     */
    public final String getfLocalidad() {
        return fLocalidad;
    }

    /**
     * @param fLocalidad
     *            the fLocalidad to set
     */
    public final void setfLocalidad(String fLocalidad) {
        this.fLocalidad = fLocalidad;
    }

    /**
     * @return the fCPostal
     */
    public final String getfCPostal() {
        return fCPostal;
    }

    /**
     * @param fCPostal
     *            the fCPostal to set
     */
    public final void setfCPostal(String fCPostal) {
        this.fCPostal = fCPostal;
    }

    /**
     * @return the fCalle
     */
    public final String getfCalle() {
        return fCalle;
    }

    /**
     * @param fCalle
     *            the fCalle to set
     */
    public final void setfCalle(String fCalle) {
        this.fCalle = fCalle;
    }

    /**
     * @return the fNumero
     */
    public final String getfNumero() {
        return fNumero;
    }

    /**
     * @param fNumero
     *            the fNumero to set
     */
    public final void setfNumero(String fNumero) {
        this.fNumero = fNumero;
    }

    /**
     * @return the iPais
     */
    public final String getiPais() {
        return iPais;
    }

    /**
     * @param iPais
     *            the iPais to set
     */
    public final void setiPais(String iPais) {
        this.iPais = iPais;
    }

    /**
     * @return the iProvincia
     */
    public final String getiProvincia() {
        return iProvincia;
    }

    /**
     * @param iProvincia
     *            the iProvincia to set
     */
    public final void setiProvincia(String iProvincia) {
        this.iProvincia = iProvincia;
    }

    /**
     * @return the iLocalidad
     */
    public final String getiLocalidad() {
        return iLocalidad;
    }

    /**
     * @param iLocalidad
     *            the iLocalidad to set
     */
    public final void setiLocalidad(String iLocalidad) {
        this.iLocalidad = iLocalidad;
    }

    /**
     * @return the iCPostal
     */
    public final String getiCPostal() {
        return iCPostal;
    }

    /**
     * @param iCPostal
     *            the iCPostal to set
     */
    public final void setiCPostal(String iCPostal) {
        this.iCPostal = iCPostal;
    }

    /**
     * @return the iCalle
     */
    public final String getiCalle() {
        return iCalle;
    }

    /**
     * @param iCalle
     *            the iCalle to set
     */
    public final void setiCalle(String iCalle) {
        this.iCalle = iCalle;
    }

    /**
     * @return the iNumero
     */
    public final String getiNumero() {
        return iNumero;
    }

    /**
     * @param iNumero
     *            the iNumero to set
     */
    public final void setiNumero(String iNumero) {
        this.iNumero = iNumero;
    }

    /**
     * @return the cuentaContable
     */
    public final String getCuentaContable() {
        return cuentaContable;
    }

    /**
     * @param cuentaContable
     *            the cuentaContable to set
     */
    public final void setCuentaContable(String cuentaContable) {
        this.cuentaContable = cuentaContable;
    }

    /**
     * @return the bPCADD
     */
    public final String getBPCADD() {
        return BPCADD;
    }

    /**
     * @param bPCADD
     *            the bPCADD to set
     */
    public final void setBPCADD(String bPCADD) {
        BPCADD = bPCADD;
    }

    /**
     * @return the activo
     */
    public final String getActivo() {
        return activo;
    }

    /**
     * @param activo
     *            the activo to set
     */
    public final void setActivo(String activo) {
        this.activo = activo;
    }

    /**
     * @return the mandato
     */
    public final SMandatoDTO getMandato() {
        return mandato;
    }

    /**
     * @param mandato
     *            the mandato to set
     */
    public final void setMandato(SMandatoDTO mandato) {
        this.mandato = mandato;
    }

    public boolean isFormaPagoBanco() {
        return formaPagoBanco;
    }

    public void setFormaPagoBanco(boolean formaPagoBanco) {
        this.formaPagoBanco = formaPagoBanco;
    }

    public String getnContrato() {
        return nContrato;
    }

    public void setnContrato(String nContrato) {
        this.nContrato = nContrato;
    }

    public String getfPaisNom() {
        return fPaisNom;
    }

    public void setfPaisNom(String fPaisNom) {
        this.fPaisNom = fPaisNom;
    }

    public String getiPaisNom() {
        return iPaisNom;
    }

    public void setiPaisNom(String iPaisNom) {
        this.iPaisNom = iPaisNom;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

}
