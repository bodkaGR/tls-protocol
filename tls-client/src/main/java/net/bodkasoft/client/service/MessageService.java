package net.bodkasoft.client.service;

import net.bodkasoft.common.crypto.AESCryptoService;
import net.bodkasoft.common.model.Message;
import net.bodkasoft.common.model.MessageType;
import net.bodkasoft.common.model.Session;
import net.bodkasoft.common.util.HexUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ObjectOutputStream;

public class MessageService {

    private static final Logger logger = LoggerFactory.getLogger(MessageService.class);

    private final AESCryptoService aesCryptoService = new AESCryptoService();
    private final Session session;

    public MessageService(Session session) {
        this.session = session;
    }

    public void send(ObjectOutputStream out, MessageType type, String message) throws Exception {
        logger.debug("Original message: {}", message);

        byte[] encrypted = aesCryptoService.encrypt(message.getBytes(), session.getSessionKey());
        logger.debug("Encrypted message: {}", HexUtil.toHex(encrypted));

        Message msg = new Message(type, encrypted);

        out.writeObject(msg);
        logger.info("Message sent");
    }
}
