package com.finestmart;

import java.time.OffsetDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import org.eclipse.microprofile.config.inject.ConfigProperty;

@Path("/customer")
public class CustomerResource {

  @ConfigProperty(name = "app.stage", defaultValue = "local")
  String stage;

  @GET
  @Path("/{name}")
  @Produces(MediaType.APPLICATION_JSON)
  public Map<String, Object> get(@PathParam("name") String name) {
    Map<String, Object> res = new LinkedHashMap<>();
    res.put("customer", name);
    res.put("stage", stage);
    res.put("timestamp", OffsetDateTime.now().toString());
    return res;
  }
}
