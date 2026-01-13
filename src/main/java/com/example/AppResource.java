package com.example;

import java.util.Base64;
import java.util.Map;
import java.util.Optional;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.jboss.logging.Logger;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

@Path("/api")
public class AppResource {

    private static final Logger LOG = Logger.getLogger(AppResource.class);

    @ConfigProperty(name = "app.color", defaultValue = "steelblue")
    String color;

    @Inject
    ObjectMapper objectMapper;

    @GET
    @Path("/hello")
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        return "Hello from Quarkus REST";
    }

    @GET
    @Path("/color")
    @Produces(MediaType.APPLICATION_JSON)
    public ColorResponse color() {
        return new ColorResponse(color);
    }

    @GET
    @Path("/token")
    @Produces(MediaType.APPLICATION_JSON)
    public TokenResponse token(@HeaderParam("Authorization") String authHeader) {
        return decodeToken(authHeader)
                .map(claims -> new TokenResponse(true, claims))
                .orElse(new TokenResponse(false, null));
    }

    private Optional<Map<String, Object>> decodeToken(String authHeader) {
        if (authHeader == null || !authHeader.toLowerCase().startsWith("bearer ")) {
            return Optional.empty();
        }

        String token = authHeader.substring(7);
        String[] parts = token.split("\\.");
        if (parts.length != 3) {
            return Optional.empty();
        }

        try {
            byte[] payload = Base64.getUrlDecoder().decode(parts[1]);
            Map<String, Object> claims = objectMapper.readValue(payload, new TypeReference<>() {});
            return Optional.of(claims);
        } catch (Exception e) {
            LOG.debug("Failed to decode JWT token", e);
            return Optional.empty();
        }
    }

    public record ColorResponse(String color) {}
    public record TokenResponse(boolean authenticated, Map<String, Object> claims) {}
}
