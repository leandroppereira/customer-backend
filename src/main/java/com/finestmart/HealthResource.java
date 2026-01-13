package com.finestmart;

import java.util.Map;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

/**
 * Fallback health endpoints compatible with OpenShift Helm values that expect /q/health/*.
 * Keeping these makes the demo resilient even if SmallRye Health is disabled/misrouted.
 */
@Path("/q/health")
@Produces(MediaType.APPLICATION_JSON)
public class HealthResource {

  @GET
  public Map<String, Object> root() {
    return Map.of("status", "UP");
  }

  @GET
  @Path("/ready")
  public Map<String, Object> ready() {
    return Map.of("status", "UP");
  }

  @GET
  @Path("/live")
  public Map<String, Object> live() {
    return Map.of("status", "UP");
  }

  @GET
  @Path("/started")
  public Map<String, Object> started() {
    return Map.of("status", "UP");
  }
}
