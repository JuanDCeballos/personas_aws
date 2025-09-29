package co.juan.personas.api.utils;

import co.juan.personas.api.dto.persona.PersonaRequestDto;
import co.juan.personas.api.dto.persona.PersonaResponseDto;
import co.juan.personas.model.persona.Persona;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PersonaMapper {

    Persona toPersona(PersonaRequestDto requestDto);

    PersonaResponseDto toPersonaResponse(Persona persona);
}
