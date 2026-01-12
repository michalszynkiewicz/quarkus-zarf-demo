package com.example;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import org.eclipse.microprofile.config.inject.ConfigProperty;

@Path("/api")
public class AppResource {

    @ConfigProperty(name = "app.color", defaultValue = "steelblue")
    String color;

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

    public record ColorResponse(String color) {}
}
