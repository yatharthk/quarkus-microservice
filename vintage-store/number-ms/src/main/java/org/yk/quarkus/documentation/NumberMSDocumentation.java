package org.yk.quarkus.documentation;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;
import jdk.jshell.SourceCodeAnalysis;
import org.eclipse.microprofile.openapi.annotations.ExternalDocumentation;
import org.eclipse.microprofile.openapi.annotations.OpenAPIDefinition;
import org.eclipse.microprofile.openapi.annotations.info.Contact;
import org.eclipse.microprofile.openapi.annotations.info.Info;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@ApplicationPath("/")
@OpenAPIDefinition(
        info = @Info(title = "Number Microservice",
                description ="This Microservice generates ISBN numbers for Books" , version ="1.0.0",
                contact = @Contact(name = "yk",url="https://abcd.com")
                ),
        externalDocs = @ExternalDocumentation(url = "https://github.com/yatharthk/quarkus-microservice/numbers-micro-service"),
        tags = {
                @Tag(name = "api",description = "Api that can be used to create ISBN numbers"),
                @Tag(name = "numbers",description = "ISBN numbers ")
        })
public class NumberMSDocumentation extends Application {

}
