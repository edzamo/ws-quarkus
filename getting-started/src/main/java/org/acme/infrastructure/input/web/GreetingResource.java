package org.acme.infrastructure.input.web;

import static jakarta.ws.rs.core.MediaType.APPLICATION_JSON;

import java.util.List;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.acme.domain.Book;
import org.acme.domain.BookRepository;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/api")// comparate with spring boot @RestController
@Slf4j
@RequiredArgsConstructor
public class GreetingResource {

// comparate with spring boot @Autowired
    private final BookRepository bookRepository;


    @GET // comparate with spring boot @GetMapping
    @Produces(APPLICATION_JSON) // comparate with spring boot @ResponseBody here could be json,text,xml etc...
    @Path("/greeting") // comparate with spring boot @RequestMapping
    public String hello() {
        return "Hello from Quarkus REST";
    }

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    @Path("/books")
    public List<Book> getBooks() {
      log.info("Fetching books from the database...");
        return bookRepository.getBooksFromDatabase();
    }

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    @Path("/books/{id}")
    public Book getBookById(Integer id) {
        List<Book> books = bookRepository.getBooksFromDatabase();
        return books.stream()
                .filter(book -> book.id().equals(id))
                .findFirst()
                .orElse(null);
    }


}
