package net.bodkasoft.common.handler;

import net.bodkasoft.common.model.MessageType;
import net.bodkasoft.common.model.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DataMessageHandler implements MessageHandler {

    private static final Logger logger = LoggerFactory.getLogger(DataMessageHandler.class);

    @Override
    public MessageType getSupportedType() {
        return MessageType.DATA;
    }

    @Override
    public void handle(String decryptedText, Session session) throws Exception {
        logger.info("[Session {}] Received data: {}", session.getSessionId(), decryptedText);
    }
}
