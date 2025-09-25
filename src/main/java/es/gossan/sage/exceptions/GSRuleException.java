package es.gossan.sage.exceptions;

public class GSRuleException extends Exception {

    private static final long serialVersionUID = 8758202697588334519L;

    public GSRuleException(String message) {
        super(message);
    }

    public GSRuleException(String message, Throwable cause) {
        super(message, cause);
    }
}
