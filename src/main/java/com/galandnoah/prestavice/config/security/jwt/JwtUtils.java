package com.galandnoah.prestavice.config.security.jwt;

import com.galandnoah.prestavice.config.security.service.UserDetailsImpl;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
@Slf4j
public class JwtUtils {
    @Value("${spring.jwt.secret}")
    private String jwtSecret;

    @Value("${spring.jwt.expirationMs}")
    private int jwtExpirationMs;


    private Key key()
    {
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret));
    }

    public String generateJwtToken(String username)
    {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
                .signWith(key(), SignatureAlgorithm.HS256)
                .compact();
    }

    public String generateJwtToken(UserDetailsImpl userPrincipal) {
        return generateJwtToken(userPrincipal.getUsername());
    }

    public boolean validateJwtToken(String token) {
        try
        {
            Jwts.parserBuilder().setSigningKey(key()).build().parse(token);
            return true;

        }catch (ExpiredJwtException e)
        {
           log.error("Jwt token expired : {}", e.getMessage());
        }
        catch (MalformedJwtException e)
        {
            log.error("Invalid JWT Token: {}", e.getMessage());
        } catch (UnsupportedJwtException e) {

            log.error("Unsupported JWT token: {}", e.getMessage());
        }catch (IllegalArgumentException e)
        {
            log.error("JWT claims string is empty: {}", e.getMessage());
        }
        return false;
    }

    public String getUsernameFromJwtToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}
