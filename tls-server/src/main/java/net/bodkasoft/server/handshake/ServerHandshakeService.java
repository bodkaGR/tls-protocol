package net.bodkasoft.server.handshake;

import net.bodkasoft.common.crypto.CryptoServiceFactory;
import net.bodkasoft.common.crypto.EncryptionStrategy;
import net.bodkasoft.common.model.Session;
import net.bodkasoft.common.util.HexUtil;
import net.bodkasoft.common.util.RandomUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.Cipher;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.SecureRandom;

public class ServerHandshakeService {

    private static final Logger logger = LoggerFactory.getLogger(ServerHandshakeService.class);

    private final EncryptionStrategy encryptionStrategy = CryptoServiceFactory.create(CryptoServiceFactory.CryptoType.RSA);

    public Session handle(ObjectInputStream in, ObjectOutputStream out) throws Exception {
        byte[] clientRandom = (byte[]) in.readObject();
        logger.debug("Received client random {}", HexUtil.toHex(clientRandom));

        byte[] serverRandom = RandomUtil.generate(32);
        logger.debug("Generated server random {}", HexUtil.toHex(serverRandom));

        KeyPairGenerator gen = KeyPairGenerator.getInstance("RSA");
        gen.initialize(2048);
        KeyPair keyPair = gen.generateKeyPair();

        logger.debug("Sending public key to client");
        out.writeObject(serverRandom);
        out.writeObject(keyPair.getPublic());

        byte[] encryptedPremaster = (byte[]) in.readObject();
        logger.debug("Received encrypted premaster");

        byte[] premaster = encryptionStrategy.decrypt(encryptedPremaster, keyPair.getPrivate());
        logger.debug("Decrypted premaster {}", HexUtil.toHex(premaster));

        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        digest.update(clientRandom);
        digest.update(serverRandom);
        digest.update(premaster);

        byte[] sessionKey = new byte[16];
        System.arraycopy(digest.digest(), 0, sessionKey, 0, 16);

        return new Session(sessionKey);
    }
}
