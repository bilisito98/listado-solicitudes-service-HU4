package co.com.crediya.solicitudes.config;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.*;
import java.util.stream.Collectors;

@Component
public class JwtProvider {

    private final Key key = Keys.hmacShaKeyFor("EstaEsUnaClaveMuyLargaParaTest_y_no_usarla_en_produccion123456".getBytes());
    private final long validity = 1000L * 60 * 60 * 24; // 24 horas

    public String generateToken(Long id, String email, String rolesCsv) {
        Date now = new Date();
        Date exp = new Date(now.getTime() + validity);

        return Jwts.builder()
                .setSubject(String.valueOf(id))
                .claim("email", email)
                .claim("roles", rolesCsv)
                .setIssuedAt(now)
                .setExpiration(exp)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public Jws<Claims> validateAndGetClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token);
    }

    public Long getUserIdFromToken(String token) {
        Claims claims = validateAndGetClaims(token).getBody();
        return Long.parseLong(claims.getSubject());
    }

    public Collection<? extends GrantedAuthority> getAuthorities(String token) {
        Claims claims = validateAndGetClaims(token).getBody();
        String roles = claims.get("roles", String.class);

        if (roles == null || roles.isBlank()) {
            return Collections.emptyList();
        }

        return Arrays.stream(roles.split(","))
                .map(String::trim)
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
    }
}
