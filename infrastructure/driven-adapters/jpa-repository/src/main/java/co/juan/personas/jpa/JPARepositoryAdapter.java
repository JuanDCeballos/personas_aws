package co.juan.personas.jpa;

import co.juan.personas.jpa.entity.PersonaEntity;
import co.juan.personas.jpa.helper.AdapterOperations;
import co.juan.personas.jpa.utils.PersonaJpaMapper;
import co.juan.personas.model.persona.Persona;
import co.juan.personas.model.persona.gateways.PersonaRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JPARepositoryAdapter extends AdapterOperations<Persona, PersonaEntity, Long, JPARepository>
        implements PersonaRepository {

    private final PersonaJpaMapper personaJpaMapper;

    public JPARepositoryAdapter(JPARepository repository, ObjectMapper mapper,
                                PersonaJpaMapper personaJpaMapper) {
        super(repository, mapper, d -> mapper.map(d, Persona.class));
        this.personaJpaMapper = personaJpaMapper;
    }

    @Override
    public Persona guardarPersona(Persona persona) {
        return save(persona);
    }

    @Override
    public Optional<Persona> consultarPersona(Long idPersona) {
        return repository.findById(idPersona)
                .map(personaJpaMapper::toDomain);
    }
}
