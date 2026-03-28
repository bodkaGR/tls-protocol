package net.bodkasoft.common.util;

import java.security.SecureRandom;

public class RandomUtil {

    public static byte[] generate(int size) {
        byte[] data = new byte[size];
        new SecureRandom().nextBytes(data);
        return data;
    }
}
