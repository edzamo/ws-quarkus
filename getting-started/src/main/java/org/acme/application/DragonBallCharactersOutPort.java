package org.acme.application;

import org.acme.domain.DragonBallCharacter;

public interface DragonBallCharactersOutPort {

    DragonBallCharacter getCharacterById(long id);

    
}
