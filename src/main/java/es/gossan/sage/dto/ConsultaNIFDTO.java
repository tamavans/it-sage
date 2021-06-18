package es.gossan.sage.dto;

public class ConsultaNIFDTO {
    /**
     * serial uid
     */
    private static final long serialVersionUID = -757624479193266015L;

    private String error;
    private String message;
    private String nif;
    private String bpcnum;
    private String bprnum;
    private String bpsnum;

    public ConsultaNIFDTO() {
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getNif() {
        return nif;
    }

    public void setNif(String nif) {
        this.nif = nif;
    }

    public String getBpcnum() {
        return bpcnum;
    }

    public void setBpcnum(String bpcnum) {
        this.bpcnum = bpcnum;
    }

    public String getBprnum() {
        return bprnum;
    }

    public void setBprnum(String bprnum) {
        this.bprnum = bprnum;
    }

    public String getBpsnum() {
        return bpsnum;
    }

    public void setBpsnum(String bpsnum) {
        this.bpsnum = bpsnum;
    }

}
