package com.yk.quarkus.downstream;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/api/numbers")
@RegisterRestClient(configKey = "number.proxy")  //this is used to register this interface as proxy
public interface NumberProxy {

    @GET
    @Consumes(MediaType.APPLICATION_JSON)
    ISBNThirteen generateISBN();
}
