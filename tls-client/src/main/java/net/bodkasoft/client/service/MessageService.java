package net.bodkasoft.client.service;

import net.bodkasoft.common.model.Session;
import net.bodkasoft.common.util.HexUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.io.ObjectOutputStream;

public class MessageService {

    private static final Logger logger = LoggerFactory.getLogger(MessageService.class);

    private final Session session;

    public MessageService(Session session) {
        this.session = session;
    }

    public void send(ObjectOutputStream out, String message) throws Exception {
        logger.debug("Original message: {}", message);

        Cipher aes = Cipher.getInstance("AES");
        aes.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(session.getSessionKey(), "AES"));

        byte[] encrypted = aes.doFinal(message.getBytes());
        logger.debug("Encrypted message: {}", HexUtil.toHex(encrypted));

        out.writeObject(encrypted);
        logger.info("Message sent");
    }
}
