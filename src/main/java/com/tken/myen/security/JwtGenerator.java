package com.tken.myen.security;

import java.util.Base64;

import javax.crypto.SecretKey;

import io.jsonwebtoken.security.Keys;

public class JwtGenerator {
    public static void main(String[] args) {
        byte[] keyBytes = new byte[32];
        new java.security.SecureRandom().nextBytes(keyBytes);

        SecretKey key = Keys.hmacShaKeyFor(keyBytes);

        String encodedKey = Base64.getEncoder().encodeToString(key.getEncoded());
        System.out.println("Secretkey: " + encodedKey);
    }
}
