
package com.example.booksapi.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.function.Function;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.access-token-expiration}")
    private long accessTokenExpiration;

    @Value("${jwt.refresh-token-expiration}")
    private long refreshTokenExpiration;

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(
                secret.getBytes(StandardCharsets.UTF_8)
        );
    }

    public String generateAccessToken(UserDetails userDetails) {
        return generateToken(
                userDetails,
                accessTokenExpiration,
                "ACCESS"
        );
    }

    public String generateRefreshToken(UserDetails userDetails) {
        return generateToken(
                userDetails,
                refreshTokenExpiration,
                "REFRESH"
        );
    }

    private String generateToken(
            UserDetails userDetails,
            long expiration,
            String tokenType) {

        return Jwts.builder()
                .subject(userDetails.getUsername())
                .claim("tokenType", tokenType)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getSigningKey())
                .compact();
    }

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public String extractTokenType(String token) {
        return extractClaim(
                token,
                claims -> claims.get("tokenType", String.class)
        );
    }

    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    public <T> T extractClaim(
            String token,
            Function<Claims, T> claimsResolver) {

        Claims claims = Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();

        return claimsResolver.apply(claims);
    }

    public boolean isTokenValid(
            String token,
            UserDetails userDetails) {

        try {
            return extractUsername(token).equals(userDetails.getUsername())
                    && "ACCESS".equals(extractTokenType(token))
                    && !extractExpiration(token).before(new Date());

        } catch (Exception exception) {
            return false;
        }
    }

    public boolean isRefreshTokenValid(String token) {

        try {
            return "REFRESH".equals(extractTokenType(token))
                    && !extractExpiration(token).before(new Date());

        } catch (Exception exception) {
            return false;
        }
    }
}
