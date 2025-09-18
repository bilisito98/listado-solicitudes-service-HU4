package co.com.crediya.solicitudes.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.authentication.ReactiveAuthenticationManager;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.stream.Collectors;

public class JwtAuthenticationManager implements ReactiveAuthenticationManager {

    private final JwtProvider jwtProvider;

    public JwtAuthenticationManager(JwtProvider jwtProvider) {
        this.jwtProvider = jwtProvider;
    }

    @Override
    public Mono<org.springframework.security.core.Authentication> authenticate(org.springframework.security.core.Authentication authentication) {
        String token = (String) authentication.getCredentials();
        try {
            Jws<Claims> claims = jwtProvider.validateAndGetClaims(token);
            String email = claims.getBody().get("email", String.class);
            String roles = claims.getBody().get("roles", String.class);
            var authorities = Arrays.stream(roles.split(","))
                    .map(SimpleGrantedAuthority::new)
                    .collect(Collectors.toList());

            AbstractAuthenticationToken auth = new AbstractAuthenticationToken(authorities) {
                @Override public Object getCredentials() { return token; }
                @Override public Object getPrincipal() { return email; }
            };
            auth.setAuthenticated(true);
            return Mono.just(auth);
        } catch (Exception ex) {
            return Mono.empty();
        }
    }
}
