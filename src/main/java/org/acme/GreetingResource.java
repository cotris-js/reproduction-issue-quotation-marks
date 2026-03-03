package org.acme;

import io.quarkus.logging.Log;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/hello")
public class GreetingResource {

    @GET
    @Transactional
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {

        Log.info("hello endpoint was called");

        Test test = new Test();
        test.field = "test";
        test.persist();

        Test get = Test.find("field", "test").firstResult();
        Log.infof("found entity with field: %s", get.field);

        return "Hello from Quarkus REST";
    }
}
