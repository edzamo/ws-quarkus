package org.acme.application.port;

import org.acme.domain.DragonBallCharacter;

public interface DragonBallCharactersInputPort {

    DragonBallCharacter getCharacterById(long id);

    
}
