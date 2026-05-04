package com.yk.quarkus;

import com.yk.quarkus.downstream.NumberProxy;
import io.quarkus.logging.Log;
import jakarta.inject.Inject;
import jakarta.json.bind.JsonbBuilder;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.logging.Logger;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.Instant;

@Path("/api/books")
@Tag(name = "Book rest endpoint")
public class BookResource {

    @Inject
    Logger log;

    @RestClient
    @Inject
    NumberProxy numberServiceProxy;

    @GET
    public Response getAllBooks() {
        log.info("Get all books");
        Book book = Book.builder().isbn13("abcd").title("abcd").author("abcd").genre("abcd").yearOfPublication(2026).creationDate(Instant.now()).build();
        log.info("Return all books" + book);
        return Response.ok(book).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "Creates a book", description = "Creates a book using rest number service")

    @Retry(maxRetries = 3,delay = 3000)
    @Fallback(fallbackMethod ="fallBackCreateBook")
    public Response createBook(@FormParam("title") String title, @FormParam("author") String author, @FormParam("year") int yearOfPublication, @FormParam("genre") String genre) {
        log.info("Create Book Request");
        Book book = Book.builder()
                .title(title)
                .author(author)
                .yearOfPublication(yearOfPublication)
                .genre(genre)
                .creationDate(Instant.now())
                .build();

        Log.info("Fetching isbn number from number api");
        String isbn13 = numberServiceProxy.generateISBN().getIsbn13();
        book.setIsbn13(isbn13);
        Log.info("Return isbn number from number api" + isbn13);
        log.info("Book created: " + book);
        return Response.status(201).entity(book).build();
    }


    public Response fallBackCreateBook(String title, String author, int yearOfPublication, String genre) throws FileNotFoundException {
        log.info("fallback method for create Book");
        Book book = Book.builder()
                .title(title)
                .author(author)
                .isbn13("Will be set later")
                .yearOfPublication(yearOfPublication)
                .genre(genre)
                .creationDate(Instant.now())
                .build();

        saveBookOnDisk(book);
        log.warn("Book saved on disk: " + book);
        return Response.status(206).entity(book).build();
    }

    private void saveBookOnDisk(Book book) throws FileNotFoundException {
        String bookJSON= JsonbBuilder.create().toJson(book);
        try(PrintWriter out = new PrintWriter("book-"+Instant.now().toEpochMilli()+".json")) {
            out.println(bookJSON);
        }
    }
}
