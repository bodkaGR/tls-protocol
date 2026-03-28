package net.bodkasoft.client.handshake;

import net.bodkasoft.common.model.Session;
import net.bodkasoft.common.util.HexUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.Cipher;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.SecureRandom;

public class ClientHandshakeService {

    private static final Logger logger = LoggerFactory.getLogger(ClientHandshakeService.class);

    public Session handle(ObjectInputStream in, ObjectOutputStream out) throws Exception {
        byte[] clientRandom = new byte[32];
        new SecureRandom().nextBytes(clientRandom);
        logger.debug("Generated client random: {}", HexUtil.toHex(clientRandom));

        out.writeObject(clientRandom);

        byte[] serverRandom = (byte[]) in.readObject();
        logger.debug("Received server random: {}", HexUtil.toHex(serverRandom));

        PublicKey publicKey = (PublicKey) in.readObject();
        logger.debug("Received public key from server");

        byte[] premaster = new byte[48];
        new SecureRandom().nextBytes(premaster);
        logger.debug("Generated premaster: {}", HexUtil.toHex(premaster));

        Cipher rsa = Cipher.getInstance("RSA");
        rsa.init(Cipher.ENCRYPT_MODE, publicKey);

        byte[] encryptedPremaster = rsa.doFinal(premaster);
        out.writeObject(encryptedPremaster);
        logger.debug("Encrypted premaster and sent to server");

        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        digest.update(clientRandom);
        digest.update(serverRandom);
        digest.update(premaster);

        byte[] sessionKey = new byte[16];
        System.arraycopy(digest.digest(), 0, sessionKey, 0, 16);

        return new Session(sessionKey);
    }
}
