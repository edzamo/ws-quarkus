package org.acme;

import java.util.List;

import org.jboss.logging.Logger;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/api") // comparate with spring boot @RestController
public class GreetingResource {

    @Inject // comparate with spring boot @Autowired
    private BookRepository bookRepository;
    private static final Logger LOG = Logger.getLogger(GreetingResource.class);


    @GET // comparate with spring boot @GetMapping
    @Produces(MediaType.TEXT_PLAIN) // comparate with spring boot @ResponseBody here could be json,text,xml etc...
    @Path("/greeting") // comparate with spring boot @RequestMapping
    public String hello() {
        return "Hello from Quarkus REST..";
    }

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    @Path("/books")
    public List<Book> getBooks() {
        LOG.info("Fetching books from the database...");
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
