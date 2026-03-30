package net.bodkasoft.server.service;

import net.bodkasoft.common.crypto.AESCryptoService;
import net.bodkasoft.common.exception.ClientDisconnectException;
import net.bodkasoft.common.model.Message;
import net.bodkasoft.common.model.Session;
import net.bodkasoft.common.registry.MessageHandlerRegistry;
import net.bodkasoft.common.util.HexUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.io.EOFException;
import java.io.ObjectInputStream;
import java.net.SocketException;

public class MessageService {

    private static final Logger logger = LoggerFactory.getLogger(MessageService.class);

    private final AESCryptoService aesCryptoService = new AESCryptoService();
    private final MessageHandlerRegistry registry;
    private final Session session;

    public MessageService(Session session, MessageHandlerRegistry registry) {
        this.session = session;
        this.registry = registry;
    }

    public void receive(ObjectInputStream in) throws Exception {
        while (true) {
            try {
                Message msg = (Message) in.readObject();
                byte[] decrypted = aesCryptoService.decrypt(msg.getPayload(), session.getSessionKey());
                String text = new String(decrypted);

                logger.debug("Dispatching message type={}", msg.getType());
                registry.getHandler(msg.getType()).handle(text, session);

            } catch (ClientDisconnectException e) {
                logger.info("Client disconnected gracefully: {}", e.getMessage());
                return;
            } catch (EOFException | SocketException e) {
                logger.info("Client disconnected abruptly");
                return;
            }
        }
    }
}
