package co.juan.personas.usecase.persona;

import co.juan.personas.model.exceptions.ResourceNotFoundException;
import co.juan.personas.model.persona.Persona;
import co.juan.personas.model.persona.gateways.PersonaRepository;
import co.juan.personas.model.utils.MensajesEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PersonaUseCaseTest {

    @InjectMocks
    PersonaUseCase personaUseCase;

    @Mock
    PersonaRepository personaRepository;

    private Persona persona;
    private final Long idPersona = 1L;

    @BeforeEach
    void initMocks() {
        persona = new Persona();
        persona.setId(1L);
        persona.setNroIdentificacion(123654L);
        persona.setNombre("Juan Ceballos");
        persona.setEmail("juan.ceballos@correo.com.co");
    }

    @Test
    void guardarPersona() {
        when(personaRepository.guardarPersona(any(Persona.class))).thenReturn(persona);

        Persona personaGuardada = personaUseCase.guardarPersona(persona);
        assertNotNull(personaGuardada);
        assertEquals(1L, personaGuardada.getId());
        assertEquals(123654L, personaGuardada.getNroIdentificacion());
        assertEquals("Juan Ceballos", personaGuardada.getNombre());
        assertEquals("juan.ceballos@correo.com.co", personaGuardada.getEmail());

        verify(personaRepository, times(1)).guardarPersona(any(Persona.class));
    }

    @Test
    void consultarPersona() {
        when(personaRepository.consultarPersona(anyLong())).thenReturn(Optional.of(persona));

        Persona personaObtenida = personaUseCase.consultarPersona(idPersona);
        assertNotNull(personaObtenida);
        assertEquals(1L, personaObtenida.getId());
        assertEquals(123654L, personaObtenida.getNroIdentificacion());
        assertEquals("Juan Ceballos", personaObtenida.getNombre());
        assertEquals("juan.ceballos@correo.com.co", personaObtenida.getEmail());

        verify(personaRepository, times(1)).consultarPersona(anyLong());
    }

    @Test
    void consultarPersona_retornaException_cuandoNoExistePersonaPoId() {
        when(personaRepository.consultarPersona(anyLong())).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, () ->
                personaUseCase.consultarPersona(idPersona)
        );
        assertEquals(MensajesEnum.USUARIO_NO_ENCONTRADO_POR_ID.getMensaje() + idPersona,
                exception.getMessage());

        verify(personaRepository, times(1)).consultarPersona(anyLong());
    }
}
