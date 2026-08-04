package org.acme.application;

import org.acme.domain.DragonBallCharacter;
import org.acme.infrastructure.output.DragonBallCharactersAdapterImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped // comparate with spring boot @Component or @Service
public class DragonBallService implements DragonBallCharactersOutPort{


    private final DragonBallCharactersAdapterImpl dragonBallCharactersAdapter;

    
    @Inject
    public DragonBallService(DragonBallCharactersAdapterImpl dragonBallCharactersAdapter) {
        this.dragonBallCharactersAdapter = dragonBallCharactersAdapter;
    }
    

    @Override
    public DragonBallCharacter getCharacterById(long id) {
        return dragonBallCharactersAdapter.getCharacterById(id);
    }

  

    
    
}
