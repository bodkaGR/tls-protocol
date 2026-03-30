package net.bodkasoft.server.service;

import net.bodkasoft.common.crypto.AESCryptoService;
import net.bodkasoft.common.model.Session;
import net.bodkasoft.common.util.HexUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.io.ObjectInputStream;

public class MessageService {

    private static final Logger logger = LoggerFactory.getLogger(MessageService.class);

    private final AESCryptoService aesCryptoService = new AESCryptoService();
    private final Session session;

    public MessageService(Session session) {
        this.session = session;
    }

    public void receive(ObjectInputStream in) throws Exception {
        byte[] encrypted = (byte[]) in.readObject();
        logger.debug("Encrypted message received: {}", HexUtil.toHex(encrypted));

        byte[] decrypted = aesCryptoService.decrypt(encrypted, session.getSessionKey());
        logger.info("Decrypted message: {}", new String(decrypted));
    }
}
