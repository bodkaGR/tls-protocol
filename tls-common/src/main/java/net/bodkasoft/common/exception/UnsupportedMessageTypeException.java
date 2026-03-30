package net.bodkasoft.common.exception;

import net.bodkasoft.common.model.MessageType;

public class UnsupportedMessageTypeException extends RuntimeException {
    public UnsupportedMessageTypeException(String message, MessageType type) {
        super(String.format(message, type));
    }
}
