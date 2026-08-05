package org.acme.domain;

import org.acme.infrastructure.input.web.DragonBallResponse;

public interface DragonBallRepository {

    DragonBallResponse getCharacterById(long id);
    
}
