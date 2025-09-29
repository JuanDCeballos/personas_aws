package co.juan.personas.usecase.persona;

import co.juan.personas.model.exceptions.ResourceNotFoundException;
import co.juan.personas.model.persona.Persona;
import co.juan.personas.model.persona.gateways.PersonaRepository;
import co.juan.personas.model.utils.MensajesEnum;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class PersonaUseCase {

    private final PersonaRepository personaRepository;

    public Persona guardarPersona(Persona persona) {
        return personaRepository.guardarPersona(persona);
    }

    public Persona consultarPersona(Long idPersona) {
        return personaRepository.consultarPersona(idPersona)
                .orElseThrow(() -> new ResourceNotFoundException(
                        MensajesEnum.USUARIO_NO_ENCONTRADO_POR_ID.getMensaje() + idPersona));
    }
}
