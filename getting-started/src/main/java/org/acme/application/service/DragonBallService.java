package org.acme.application.service;

import lombok.RequiredArgsConstructor;
import org.acme.application.port.DragonBallCharactersInputPort;
import org.acme.application.port.DragonBallCharactersOutPort;
import org.acme.domain.DragonBallCharacter;
import org.acme.infrastructure.output.integration.DragonBallCharactersAdapter;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped // comparate with spring boot @Component or @Service
@RequiredArgsConstructor
public class DragonBallService implements DragonBallCharactersInputPort {


    private final DragonBallCharactersAdapter dragonBallCharactersAdapter;

    

    @Override
    public DragonBallCharacter getCharacterById(long id) {
        return dragonBallCharactersAdapter.getCharacterById(id);
    }

  

    
    
}
