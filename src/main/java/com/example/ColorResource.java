package com.example;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import org.eclipse.microprofile.config.inject.ConfigProperty;

@Path("/api/color")
public class ColorResource {

    @ConfigProperty(name = "app.color", defaultValue = "steelblue")
    String color;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public ColorResponse get() {
        return new ColorResponse(color);
    }

    public record ColorResponse(String color) {}
}
