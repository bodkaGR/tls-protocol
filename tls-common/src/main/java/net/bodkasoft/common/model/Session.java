package net.bodkasoft.common.model;

import java.util.UUID;

public class Session {

    private final UUID id = UUID.randomUUID();
    private final byte[] sessionKey;

    public Session(byte[] sessionKey) {
        this.sessionKey = sessionKey;
    }

    public byte[] getSessionKey() {
        return sessionKey;
    }

    public UUID getSessionId() {
        return id;
    }
}
