package org.acme;

import static org.hamcrest.CoreMatchers.is;
import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;
import static io.restassured.RestAssured.given;
import static jakarta.ws.rs.core.HttpHeaders.ACCEPT;
import static jakarta.ws.rs.core.MediaType.APPLICATION_JSON;
import jakarta.ws.rs.core.Response;

@QuarkusTest // comparate with spring boot @SpringBootTest
class GreetingResourceTest {



    // en espanol es como una HU
    // dado un endpoint,
    // cuando se hace un GET,
    // debe retornar un 200 y un body con el texto "Hello from Quarkus REST"

    @Test
    void testHelloEndpoint() {
        given() // comparate with spring boot MockMvc
                .when().get("/hello") // comparate with spring boot @RequestMapping
                .then()// comparate with spring boot MockMvc
                .statusCode(200) // comparate with spring boot @ResponseStatus
                .body(is("Hello from Quarkus REST")); // comparate with spring boot @ResponseBody
    }

    @Test
    void testGetBook() {
        given()
                .when().get("/api/books/1")
                .then()
                .statusCode(Response.Status.OK.getStatusCode())
                .body(is("Book[id=1, title=The Great Gatsby, author=F. Scott Fitzgerald, publicationYear=2020]"));
    }

    @Test
    void testGetBookById() {
        given()
        .header(ACCEPT, APPLICATION_JSON)
                .when().get("/api/books/1")
                .then()
                .statusCode(Response.Status.OK.getStatusCode())
                .body(is("Book[id=1, title=The Great Gatsby, author=F. Scott Fitzgerald, publicationYear=2020]"));
    }


}