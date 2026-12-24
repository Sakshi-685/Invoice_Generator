package com.invoicegenerator.security;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

class JwtServiceTest {
    private final UserDetails user = User.withUsername("user@example.com").password("password").authorities("ROLE_USER").build();

    @Test
    void generatesAndValidatesToken() {
        JwtService service = new JwtService("this-is-a-test-secret-with-at-least-32-bytes", 60_000);
        String token = service.generateToken(user);

        assertThat(service.extractUsername(token)).isEqualTo("user@example.com");
        assertThat(service.isTokenValid(token, user)).isTrue();
    }
}
