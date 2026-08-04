package org.acme.infrastructure.output.config;

import org.acme.domain.DragonBallCharacter; // Importamos el record correcto
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import static jakarta.ws.rs.core.MediaType.APPLICATION_JSON;

@Produces(APPLICATION_JSON)
@Consumes(APPLICATION_JSON)
public interface RestClientConfig {

    @GET
    @Path("/api/characters/{id}")
    DragonBallCharacter getCharacterById(@PathParam("id") Long id);
    
}
