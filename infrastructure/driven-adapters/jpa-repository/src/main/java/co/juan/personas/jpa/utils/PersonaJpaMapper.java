package co.juan.personas.jpa.utils;

import co.juan.personas.jpa.entity.PersonaEntity;
import co.juan.personas.model.persona.Persona;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PersonaJpaMapper {

    Persona toDomain(PersonaEntity entity);

    PersonaEntity toEntity(Persona persona);
}
