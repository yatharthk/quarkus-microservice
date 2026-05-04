package org.yk.quarkus;

import io.quarkus.arc.All;
import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.json.bind.annotation.JsonbTransient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.time.Instant;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Several ISBN numbers for books")
public class IsbnNumbers {


    @Schema(required = true)
    @JsonbProperty("isbn_13")
    private String isbn13;

    @Schema(required = true)
    @JsonbProperty("isbn_10")
    private String isbn10;
    @JsonbTransient()
    private Instant generationDate;

}
