package co.juan.personas.model.persona.gateways;

import co.juan.personas.model.persona.Persona;

import java.util.Optional;

public interface PersonaRepository {

    Persona guardarPersona(Persona persona);

    Optional<Persona> consultarPersona(Long idPersona);
}
