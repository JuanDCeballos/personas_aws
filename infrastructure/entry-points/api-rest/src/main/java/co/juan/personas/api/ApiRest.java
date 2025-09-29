package co.juan.personas.api;

import co.juan.personas.api.dto.ApiSuccessResponse;
import co.juan.personas.api.dto.persona.PersonaRequestDto;
import co.juan.personas.api.dto.persona.PersonaResponseDto;
import co.juan.personas.api.utils.PersonaMapper;
import co.juan.personas.model.persona.Persona;
import co.juan.personas.usecase.persona.PersonaUseCase;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/v1/personas", produces = MediaType.APPLICATION_JSON_VALUE)
@AllArgsConstructor
public class ApiRest {

    private final PersonaUseCase personaUseCase;
    private final PersonaMapper personaMapper;

    @PostMapping("/")
    public ResponseEntity<ApiSuccessResponse<PersonaResponseDto>> guardarPersona(@Valid @RequestBody PersonaRequestDto requestDto) {
        Persona persona = personaMapper.toPersona(requestDto);

        Persona personaGuardada = personaUseCase.guardarPersona(persona);

        PersonaResponseDto responseDto = personaMapper.toPersonaResponse(personaGuardada);

        return ResponseEntity.ok(new ApiSuccessResponse<>(responseDto));
    }

    @GetMapping("/{idPersona}")
    public ResponseEntity<ApiSuccessResponse<PersonaResponseDto>> consultarPersona(@PathVariable("idPersona") Long idPersona) {
        Persona persona = personaUseCase.consultarPersona(idPersona);

        PersonaResponseDto responseDto = personaMapper.toPersonaResponse(persona);

        return ResponseEntity.ok(new ApiSuccessResponse<>(responseDto));
    }
}
