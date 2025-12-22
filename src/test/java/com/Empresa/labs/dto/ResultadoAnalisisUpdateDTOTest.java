package com.Empresa.labs.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ResultadoAnalisisUpdateDTOTest {

    private static Validator validator;

    @BeforeAll
    static void setupValidator() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void dtoVacio_esValido() {
        ResultadoAnalisisUpdateDTO dto = new ResultadoAnalisisUpdateDTO();

        Set<ConstraintViolation<ResultadoAnalisisUpdateDTO>> violations =
                validator.validate(dto);

        assertTrue(violations.isEmpty(),
                "DTO vacío debe ser válido porque no hay campos obligatorios");
    }

    @Test
    void dtoConDatosValidos_noDebeTenerErrores() {
        ResultadoAnalisisUpdateDTO dto = new ResultadoAnalisisUpdateDTO();
        dto.setTipo("Orina");
        dto.setValor("12.5");
        dto.setUnidad("mg/dL");
        dto.setObservacion("Observación normal");
        dto.setDescripcion("Descripción corta");
        dto.setResultado("Normal");
        dto.setFechaAnalisis(LocalDateTime.now());

        Set<ConstraintViolation<ResultadoAnalisisUpdateDTO>> violations =
                validator.validate(dto);

        assertTrue(violations.isEmpty());
    }

    @Test
    void dtoInvalido_sizeExcedido() {
        ResultadoAnalisisUpdateDTO dto = new ResultadoAnalisisUpdateDTO();
        dto.setTipo("T".repeat(61));          // max 60
        dto.setValor("V".repeat(201));        // max 200
        dto.setUnidad("U".repeat(21));        // max 20
        dto.setObservacion("O".repeat(4001)); // max 4000
        dto.setDescripcion("D".repeat(501));  // max 500
        dto.setResultado("R".repeat(201));    // max 200

        Set<ConstraintViolation<ResultadoAnalisisUpdateDTO>> violations =
                validator.validate(dto);

        assertFalse(violations.isEmpty());

        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("tipo")));
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("valor")));
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("unidad")));
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("observacion")));
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("descripcion")));
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("resultado")));
    }
}
