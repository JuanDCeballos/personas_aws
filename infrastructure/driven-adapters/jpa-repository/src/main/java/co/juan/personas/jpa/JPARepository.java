package co.juan.personas.jpa;

import co.juan.personas.jpa.entity.PersonaEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.QueryByExampleExecutor;

public interface JPARepository extends CrudRepository<PersonaEntity, Long>, QueryByExampleExecutor<PersonaEntity> {
}
