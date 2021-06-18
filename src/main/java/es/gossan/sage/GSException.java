package es.gossan.sage;

import java.util.List;

public class GSException extends Exception {

    private static final long serialVersionUID = 0xcd2c536bcff0dd54L;
    private List<String> errores;

    public GSException(List<String> msgs) {
        errores = msgs;
    }

    public GSException(Throwable th, List<String> msgs) {
        super(th);
        errores = msgs;
    }

    public GSException(String message, Throwable th, List<String> msgs) {
        super(message, th);
        errores = msgs;
    }

    public final List<String> getErrores() {
        return errores;
    }

}
