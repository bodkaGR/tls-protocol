package net.bodkasoft.common.handler;

import net.bodkasoft.common.model.MessageType;
import net.bodkasoft.common.model.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ReadyMessageHandler implements MessageHandler {

    private static final Logger logger = LoggerFactory.getLogger(ReadyMessageHandler.class);

    @Override
    public MessageType getSupportedType() {
        return MessageType.READY;
    }

    @Override
    public void handle(String decryptedText, Session session) throws Exception {
        logger.info("[Session {}] Client is ready", session.getSessionId());
    }
}
