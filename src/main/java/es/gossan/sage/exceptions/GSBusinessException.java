package es.gossan.sage.exceptions;

public class GSBusinessException extends Exception {

    private static final long serialVersionUID = 0xcd2c536bcff0dd54L;

    public GSBusinessException(String message) {
        super(message);
    }

    public GSBusinessException(String message, Throwable cause) {
        super(message, cause);
    }
}
