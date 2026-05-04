package com.yk.quarkus.downstream;


import jakarta.json.bind.annotation.JsonbProperty;
import lombok.Data;

@Data
public class ISBNThirteen {
    @JsonbProperty("isbn_13")
    private String  isbn13;
}
