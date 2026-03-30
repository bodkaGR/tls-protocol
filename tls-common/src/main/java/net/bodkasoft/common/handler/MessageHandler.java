package net.bodkasoft.common.handler;

import net.bodkasoft.common.model.MessageType;
import net.bodkasoft.common.model.Session;

public interface MessageHandler {

    MessageType getSupportedType();

    void handle(String decryptedText, Session session) throws Exception;
}
