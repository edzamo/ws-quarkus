package org.acme.infrastructure.output;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.acme.domain.DragonBallCharacter;
import org.acme.infrastructure.output.config.RestClientConfig;
import org.acme.infrastructure.output.integration.DragonBallCharactersAdapter;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

@QuarkusTest
class DragonBallCharactersAdapterTest {

    @Inject
    DragonBallCharactersAdapter dragonBallCharactersAdapter;

    // Con @InjectMock, Quarkus reemplaza el RestClientConfig real por un mock.
    // Esto evita que se haga una llamada HTTP real durante el test.
    @InjectMock
    RestClientConfig restClientConfig;

    @Test
    void testGetCharacterById_Success() {
        // 1. Given (Dado que...)
        // Creamos un objeto que simularemos como respuesta del API externa.
        long characterId = 1L;
        DragonBallCharacter vegeta = new DragonBallCharacter(
            (int) characterId, "Vegeta", "120,000,000", "240,000,000", "Saiyan", "Male", "Prince of all Saiyans", "vegeta.png", "Z Fighter", null
        );

        // Configuramos el mock: cuando se llame a getCharacterById en el cliente REST, devolverá nuestro objeto 'vegeta'.
        Mockito.when(restClientConfig.getCharacterById(characterId)).thenReturn(vegeta);

        // 2. When (Cuando...)
        // Ejecutamos el método del adaptador que queremos probar.
        DragonBallCharacter result = dragonBallCharactersAdapter.getCharacterById(characterId);

        // 3. Then (Entonces...)
        // Verificamos que el resultado es el esperado.
        Assertions.assertNotNull(result);
        Assertions.assertEquals("Vegeta", result.name());
        Assertions.assertEquals("Prince of all Saiyans", result.description());

        // Verificamos que el método del mock (el cliente REST) fue llamado exactamente una vez.
        // Esto confirma que el adaptador está delegando la llamada correctamente.
        Mockito.verify(restClientConfig, Mockito.times(1)).getCharacterById(characterId);
    }
}
