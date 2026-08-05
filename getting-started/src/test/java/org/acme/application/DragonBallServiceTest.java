package org.acme.application;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import org.acme.application.service.DragonBallService;
import org.acme.domain.DragonBallCharacter;
import org.acme.infrastructure.output.integration.DragonBallCharactersAdapter;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import jakarta.inject.Inject;

@QuarkusTest
class DragonBallServiceTest {

    @Inject
    DragonBallService dragonBallService;

    @InjectMock
    DragonBallCharactersAdapter dragonBallCharactersAdapter;

    @Test
    void testGetCharacterById() {
        // 1. Given (Dado que...)
        // Creamos un personaje de prueba que nuestro mock deberá devolver.
        DragonBallCharacter goku = new DragonBallCharacter(1, "Goku", "150,000,000", "300,000,000", "Saiyan", "Male", "The main protagonist...", "goku.png", "Z Fighter", null);
        long characterId = 1L;

        // Configuramos el mock: cuando se llame a getCharacterById con el ID 1, devolverá nuestro objeto 'goku'.
        Mockito.when(dragonBallCharactersAdapter.getCharacterById(characterId)).thenReturn(goku);

        // 2. When (Cuando...)
        // Ejecutamos el método del servicio que queremos probar.
        DragonBallCharacter result = dragonBallService.getCharacterById(characterId);

        // 3. Then (Entonces...)
        // Verificamos que el resultado es el esperado.
        Assertions.assertNotNull(result);
        Assertions.assertEquals("Goku", result.name());
        Assertions.assertEquals("Saiyan", result.race());

        // Verificamos que el método del mock fue llamado exactamente una vez con el ID correcto.
        // Esto confirma que el servicio está delegando la llamada como se espera.
        Mockito.verify(dragonBallCharactersAdapter, Mockito.times(1)).getCharacterById(characterId);
    }
}
