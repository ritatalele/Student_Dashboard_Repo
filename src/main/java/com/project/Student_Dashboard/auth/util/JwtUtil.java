package com.project.Student_Dashboard.auth.util;

import java.security.Key;
import java.util.Date;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

public class JwtUtil {

    //must be at least 32 characters
    private static final String SECRET =
            "THIS_IS_A_VERY_SECURE_32_CHAR_SECRET_KEY";

    private static final long EXPIRATION_TIME =
            24 * 60 * 60 * 1000; // 1 day

    private static final Key key =
            Keys.hmacShaKeyFor(SECRET.getBytes());

    public static String generateToken(String subject, String role) {

        return Jwts.builder()
                .setSubject(subject)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(
                    new Date(System.currentTimeMillis() + EXPIRATION_TIME)
                )
                .signWith(key)
                .compact();
    }
}
