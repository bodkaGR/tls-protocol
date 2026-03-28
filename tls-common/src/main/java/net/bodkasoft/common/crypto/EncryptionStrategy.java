package net.bodkasoft.common.crypto;

import java.security.Key;

public interface EncryptionStrategy {

    byte[] encrypt(byte[] data, Key key) throws Exception;

    byte[] decrypt(byte[] data, Key key) throws Exception;
}
