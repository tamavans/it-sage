package es.gossan.sage.dto;

import java.io.Serializable;
import java.util.List;

public class ConsultaEstadoImpagosDTO implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -8022269808707034583L;

    private String error;
    private String msg;
    private List<ImpagoDTO> list;

    public ConsultaEstadoImpagosDTO() {
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public List<ImpagoDTO> getList() {
        return list;
    }

    public void setList(List<ImpagoDTO> list) {
        this.list = list;
    }

}
