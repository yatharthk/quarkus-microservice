package com.yk.quarkus;

import jakarta.json.bind.annotation.JsonbDateFormat;
import jakarta.json.bind.annotation.JsonbProperty;
import lombok.*;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "This is a Book")
public class Book {

    @Schema(required = true)
    @JsonbProperty("isbn_13")
    private String isbn13;
    @Schema(required = true)
    private String title;
    private String author;
    private String genre;
    @JsonbProperty("year_of_publication")
    private int yearOfPublication;

    @Schema(implementation = String.class,format = "date")
    @JsonbDateFormat("yyyy/MM/dd")
    @JsonbProperty("creation_date")
    private Instant creationDate;
}
