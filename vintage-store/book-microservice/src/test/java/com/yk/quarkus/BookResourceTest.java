package com.yk.quarkus;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.startsWith;

@QuarkusTest
public class BookResourceTest {

    @Test
    public void testBookResource() {
        RestAssured.given()
                .formParam("title", "ABCD")
                .formParam("author", "ABCD")
                .formParam("year", "2026")
                .formParam("genre", "IT")
                .post("/api/books")
                .then()
                .statusCode(201)
                .body("isbn_13",startsWith("13-"))
                .body("title",is("ABCD"))
                .body("author",is("ABCD"))
                .body("year_of_publication",is(2026))
                .body("genre",is("IT"))
                .body("creation_date",startsWith("20"));
    }
}
