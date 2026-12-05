package com.quantitymeasurement.config;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.DefaultSecurityFilterChain;
import org.springframework.security.web.SecurityFilterChain;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.RETURNS_DEEP_STUBS;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Project Name : Quantity Measurement App
 * Module : UC17 - Spring Boot Integration
 * Author : Hemang
 * Date : 15-11-2026
 * Description : Verifies the development security filter chain configuration.
 */
class SecurityConfigTest {

    // The security class must be registered with Spring.
    @Test
    void givenSecurityConfig_whenClassInspected_shouldBeConfiguration() {

        assertTrue(
                SecurityConfig.class.isAnnotationPresent(Configuration.class)
        );
    }

    // The filter chain method must be exposed as a bean.
    @Test
    void givenSecurityConfig_whenFilterChainMethodInspected_shouldBeBean()
            throws NoSuchMethodException {

        assertTrue(
                SecurityConfig.class
                        .getMethod("securityFilterChain", HttpSecurity.class)
                        .isAnnotationPresent(Bean.class)
        );
    }

    // The method must return the chain produced by the supplied builder.
    @Test
    void givenHttpSecurity_whenFilterChainBuilt_shouldReturnBuiltChain()
            throws Exception {

        HttpSecurity http = mock(HttpSecurity.class, RETURNS_DEEP_STUBS);
        DefaultSecurityFilterChain chain = mock(DefaultSecurityFilterChain.class);

        when(http.build()).thenReturn(chain);

        assertSame(chain, new SecurityConfig().securityFilterChain(http));
    }

    // CSRF protection must be customized for the stateless development API.
    @Test
    void givenHttpSecurity_whenFilterChainBuilt_shouldConfigureCsrf()
            throws Exception {

        HttpSecurity http = mockFluentSecurity();

        new SecurityConfig().securityFilterChain(http);

        verify(http).csrf(any());
    }

    // Request authorization must be customized for all endpoints.
    @Test
    void givenHttpSecurity_whenFilterChainBuilt_shouldConfigureAuthorization()
            throws Exception {

        HttpSecurity http = mockFluentSecurity();

        new SecurityConfig().securityFilterChain(http);

        verify(http).authorizeHttpRequests(any());
    }

    // Response headers must allow the H2 console to render frames.
    @Test
    void givenHttpSecurity_whenFilterChainBuilt_shouldConfigureHeaders()
            throws Exception {

        HttpSecurity http = mockFluentSecurity();

        new SecurityConfig().securityFilterChain(http);

        verify(http).headers(any());
    }

    // The configuration class must be instantiable by the container.
    @Test
    void givenSecurityConfig_whenInstantiated_shouldNotBeNull() {

        assertNotNull(new SecurityConfig());
    }

    // Builds a fluent HttpSecurity mock that returns itself for chained calls.
    private HttpSecurity mockFluentSecurity() throws Exception {

        HttpSecurity http = mock(HttpSecurity.class, RETURNS_DEEP_STUBS);

        when(http.csrf(any())).thenReturn(http);
        when(http.authorizeHttpRequests(any())).thenReturn(http);
        when(http.headers(any())).thenReturn(http);
        when(http.build()).thenReturn(mock(DefaultSecurityFilterChain.class));

        return http;
    }
}
