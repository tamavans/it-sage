package es.gossan.sage.dto;

public class SageKey {

    private static final long TIME_EXPIRED = 1000 * 60 * 60 * 23; // 23h
    private String key;
    private long time;

    public SageKey(String key) {
        this.key = key;
        time = System.currentTimeMillis();
    }

    public boolean isValid() {
        return System.currentTimeMillis() - time < TIME_EXPIRED;
    }

    public String getKey() {
        return key;
    }

}
