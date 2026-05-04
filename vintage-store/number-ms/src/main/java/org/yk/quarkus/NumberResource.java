package org.yk.quarkus;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.jboss.logging.Logger;

import java.time.Instant;
import java.util.Random;

@Path("/api/numbers")
@Tag(name = "Number REST Endpoint")
public class NumberResource {

    @Inject
    Logger logger;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Operation(summary = "Generates book numbers",description = "ISBN 13 AND ISBN 10 Numbers")
    public IsbnNumbers getNumbers() {
        IsbnNumbers isbnNumbers = new IsbnNumbers();
        isbnNumbers.setIsbn13("13-"+ new Random().nextInt(100_000_00));
        isbnNumbers.setIsbn10("10-"+ new Random().nextInt(100_000));
        isbnNumbers.setGenerationDate(Instant.now());
        logger.info("Numbers generated "+ isbnNumbers);
        return isbnNumbers;
    }

}
