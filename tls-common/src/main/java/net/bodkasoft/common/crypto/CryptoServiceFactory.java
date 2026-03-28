package net.bodkasoft.common.crypto;

public class CryptoServiceFactory {

    public enum CryptoType {
        RSA
    }

    public static EncryptionStrategy create(CryptoType type) {
        return switch (type) {
            case RSA -> new RSAEncryptionStrategy();
        };
    }
}
