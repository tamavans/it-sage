package es.gossan.sage.utils;

public class GosConnectionException extends Exception {

    private static final long serialVersionUID = -6335159867663701138L;

    public GosConnectionException(String msg, Throwable th) {
        super(msg, th);
    }

    public GosConnectionException(String msg) {
        super(msg);
    }
}
