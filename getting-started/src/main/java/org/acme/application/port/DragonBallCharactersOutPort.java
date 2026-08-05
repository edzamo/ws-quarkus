package org.acme.application.port;

import org.acme.domain.DragonBallCharacter;

public interface DragonBallCharactersOutPort {

    DragonBallCharacter getCharacterById(long id);

    
}
