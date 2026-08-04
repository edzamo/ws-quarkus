package org.acme.domain;

import org.acme.infrastructure.input.DragonBallResponse;

public interface DragonBallRepository {

    DragonBallResponse getCharacterById(long id);
    
}
