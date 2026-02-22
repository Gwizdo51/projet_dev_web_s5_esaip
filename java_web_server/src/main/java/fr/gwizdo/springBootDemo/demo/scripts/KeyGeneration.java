package fr.gwizdo.springBootDemo.demo.scripts;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Encoders;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.SecretKey;

public class KeyGeneration {

    private static final Logger logger = LoggerFactory.getLogger(KeyGeneration.class);

    /**
     * Run this file to generate a new secret key to sign JWT with
     * the HS256 algorithm.
     */
    public static void main(String[] args) {
        SecretKey key = Jwts.SIG.HS256.key().build();
        String b64key = Encoders.BASE64.encode(key.getEncoded());
        KeyGeneration.logger.info("JWT secret key : {}", b64key);
    }
}
