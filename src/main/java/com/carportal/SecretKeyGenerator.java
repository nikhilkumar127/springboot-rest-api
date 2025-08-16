package com.carportal;

import java.security.SecureRandom;
import java.util.HexFormat;

public class SecretKeyGenerator {
    public static void main(String[] args) {

        SecureRandom secureRandom = new SecureRandom();
        byte[] keyBytes = new byte[32];
        secureRandom.nextBytes(keyBytes);

        System.out.println(HexFormat.of().formatHex(keyBytes));
    }
}
