package com.loan_marketplace.loan_marketplace.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

    // Secret key (later we'll move it to application.properties)
    private static final String SECRET =
            "mySecretKeyForLoanMarketplaceJwtAuthentication123456";

    private final SecretKey key =
            Keys.hmacShaKeyFor(SECRET.getBytes());

    // Token valid for 24 hours
    private static final long EXPIRATION =
            1000 * 60 * 60 * 24;


    public String generateToken(String email) {

        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(
                        new Date(
                                System.currentTimeMillis()
                                        + EXPIRATION
                        )
                )
                .signWith(key)
                .compact();
    }


    public String extractUsername(String token) {

        Claims claims =
                Jwts.parser()
                        .verifyWith(key)
                        .build()
                        .parseSignedClaims(token)
                        .getPayload();

        return claims.getSubject();
    }


    public boolean validateToken(
            String token,
            String email
    ) {

        return extractUsername(token)
                .equals(email);
    }
}