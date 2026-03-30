package net.bodkasoft.client.service;

import net.bodkasoft.common.crypto.AESCryptoService;
import net.bodkasoft.common.model.Message;
import net.bodkasoft.common.model.MessageType;
import net.bodkasoft.common.model.Session;
import net.bodkasoft.common.util.HexUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ObjectOutputStream;

public class MessageService implements AutoCloseable {

    private static final Logger logger = LoggerFactory.getLogger(MessageService.class);

    private final AESCryptoService aesCryptoService = new AESCryptoService();
    private final ObjectOutputStream out;
    private final Session session;

    public MessageService(ObjectOutputStream out, Session session) {
        this.out = out;
        this.session = session;
    }

    public void send(MessageType type, String message) throws Exception {
        logger.debug("[{}] Sending type={} message='{}'", session.getSessionId(), type, message);

        byte[] encrypted = aesCryptoService.encrypt(message.getBytes(), session.getSessionKey());
        out.writeObject(new Message(type, encrypted));
        out.flush();

        logger.info("[{}] Sent: type={}", session.getSessionId(), type);
    }

    @Override
    public void close() throws Exception {
        try {
            send(MessageType.EXIT, "");
        } catch (Exception ignored) {}
    }
}
