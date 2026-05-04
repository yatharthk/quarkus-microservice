package com.yk.quarkus;

import com.yk.quarkus.downstream.ISBNThirteen;
import com.yk.quarkus.downstream.NumberProxy;
import io.quarkus.test.Mock;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.Random;

@Mock
@RestClient
public class NumberProxyMock implements NumberProxy {

    @Override
    public ISBNThirteen generateISBN() {
        ISBNThirteen  isbn = new ISBNThirteen();
        isbn.setIsbn13("13-mock"+new Random().nextInt(9));
        return isbn;
    }
}
