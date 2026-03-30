package net.bodkasoft.common.handler;

import net.bodkasoft.common.exception.ClientDisconnectException;
import net.bodkasoft.common.model.MessageType;
import net.bodkasoft.common.model.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExitMessageHandler implements MessageHandler {

    private static final Logger logger = LoggerFactory.getLogger(ExitMessageHandler.class);

    @Override
    public MessageType getSupportedType() {
        return MessageType.EXIT;
    }

    @Override
    public void handle(String decryptedText, Session session) throws Exception {
        logger.info("[Session {}] Client requested disconnect", session.getSessionId());
        throw new ClientDisconnectException("EXIT received");
    }
}
