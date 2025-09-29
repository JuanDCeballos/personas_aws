package co.juan.personas.api.dto.persona;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PersonaResponseDto {

    private Long id;
    private Long nroIdentificacion;
    private String nombre;
    private String email;
}
