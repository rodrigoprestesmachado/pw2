package dev.rpmhub;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import org.eclipse.microprofile.rest.client.inject.RestClient;

@Path("/client")
public class Client {

    @Inject
    @RestClient
    MyRemoteService service;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public long client() {
        return service.sum(2, 2);
    }

}
