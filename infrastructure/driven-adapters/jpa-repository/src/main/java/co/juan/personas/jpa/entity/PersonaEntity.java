package co.juan.personas.jpa.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "personas")
@Data
public class PersonaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nro_identificacion")
    private Long nroIdentificacion;

    private String nombre;
    private String email;
}
