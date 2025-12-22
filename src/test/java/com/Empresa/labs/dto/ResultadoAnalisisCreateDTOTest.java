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

class ResultadoAnalisisCreateDTOTest {

    private static Validator validator;

    @BeforeAll
    static void setupValidator() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void dtoValido_noDebeTenerErrores() {
        ResultadoAnalisisCreateDTO dto = new ResultadoAnalisisCreateDTO();
        dto.setIdLab(1L);
        dto.setIdUsuario(2L);
        dto.setTipo("Sangre");
        dto.setResultado("Normal");
        dto.setFechaAnalisis(LocalDateTime.now());

        Set<ConstraintViolation<ResultadoAnalisisCreateDTO>> violations =
                validator.validate(dto);

        assertTrue(violations.isEmpty(), "No debería tener errores de validación");
    }

    @Test
    void dtoInvalido_camposObligatorios() {
        ResultadoAnalisisCreateDTO dto = new ResultadoAnalisisCreateDTO();

        Set<ConstraintViolation<ResultadoAnalisisCreateDTO>> violations =
                validator.validate(dto);

        assertFalse(violations.isEmpty(), "Debería tener errores de validación");

        // Verificamos que fallen campos clave
        assertTrue(
                violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("idLab"))
        );
        assertTrue(
                violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("idUsuario"))
        );
        assertTrue(
                violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("tipo"))
        );
        assertTrue(
                violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("resultado"))
        );
    }

    @Test
    void dtoInvalido_sizeExcedido() {
        ResultadoAnalisisCreateDTO dto = new ResultadoAnalisisCreateDTO();
        dto.setIdLab(1L);
        dto.setIdUsuario(2L);
        dto.setTipo("T".repeat(61)); // max 60
        dto.setResultado("R".repeat(201)); // max 200

        Set<ConstraintViolation<ResultadoAnalisisCreateDTO>> violations =
                validator.validate(dto);

        assertFalse(violations.isEmpty());

        assertTrue(
                violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("tipo"))
        );
        assertTrue(
                violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("resultado"))
        );
    }
}
