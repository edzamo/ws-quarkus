package org.acme.infrastructure.input.web;

import static jakarta.ws.rs.core.MediaType.APPLICATION_JSON;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.acme.application.port.DragonBallCharactersInputPort;
import org.acme.domain.DragonBallCharacter;

@Path("/api/dragonball")
@Slf4j
@RequiredArgsConstructor
public class DragonBallController {


  private final DragonBallCharactersInputPort dragonBallService;

  @GET
  @Produces(APPLICATION_JSON)
  @Path("/characters/{id}")
  public DragonBallResponse getDragonBallCharacterById(Long id){
    // 1. Obtenemos el objeto COMPLETO desde el servicio.
    //    Lo llamamos 'character' para no confundirlo con la respuesta.
    DragonBallCharacter character = dragonBallService.getCharacterById(id);
    log.info("controller", character);

    // 2. Creamos la respuesta SIMPLIFICADA, pasando solo los campos que existen
    //    en el record DragonBallResponse.
    return new DragonBallResponse(
        character.id(),
        character.name(),
        character.ki(),
        character.maxKi(),
        character.race(),
        character.gender(),
        character.description()
      //  character.image()
    );
  }
}
