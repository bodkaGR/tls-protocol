package net.bodkasoft.common.model;

public class Session {

    private final byte[] sessionKey;

    public Session(byte[] sessionKey) {
        this.sessionKey = sessionKey;
    }

    public byte[] getSessionKey() {
        return sessionKey;
    }
}
