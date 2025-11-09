package com.estho.controller;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/")
public class HealthController {
    
    @GET
    @Path("/health")
    public String isHealthy() {
        return "UP";
    }
}
