package org.acme.infrastructure.output;


import jakarta.ws.rs.Path;
import java.net.URI;
import java.util.concurrent.TimeUnit;

import lombok.extern.slf4j.Slf4j;
import org.acme.application.DragonBallCharactersOutPort;
import org.acme.domain.DragonBallCharacter;
import org.acme.infrastructure.output.config.RestClientConfig;
import org.eclipse.microprofile.rest.client.RestClientBuilder;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Slf4j
public class DragonBallCharactersAdapterImpl implements DragonBallCharactersOutPort {

    private String apiUrl= "https://dragonball-api.com";
    private RestClientConfig restClientConfig;


    @PostConstruct
    public void init() {
        this.restClientConfig = RestClientBuilder
                .newBuilder()
                .baseUri(URI.create(apiUrl))
                .connectTimeout(2,TimeUnit.SECONDS)
                .readTimeout(2,TimeUnit.SECONDS)
                .build(RestClientConfig.class);
    }


    @Override
    public DragonBallCharacter getCharacterById(long id) {
        // Ahora restClientConfig.getCharacterById(id) devuelve un DragonBallCharacter.
        // Simplemente lo retornamos directamente. No se necesita mapeo aquí.
        var character = restClientConfig.getCharacterById(id);
        log.info("Response from external API: {}", character);
        return character;
    }
}
