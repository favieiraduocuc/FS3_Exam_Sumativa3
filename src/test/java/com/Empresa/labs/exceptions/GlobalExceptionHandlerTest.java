package com.Empresa.labs.exceptions;

import jakarta.validation.ConstraintViolationException;
import org.junit.jupiter.api.Test;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void handleValidation_shouldReturnValidationErrorWithFieldDetails() {
        // Arrange: simulamos errores de validación de campos
        Object target = new Object();
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(target, "target");

        bindingResult.addError(new FieldError("target", "nombre", "es obligatorio"));
        bindingResult.addError(new FieldError("target", "email", "formato inválido"));

        MethodArgumentNotValidException ex = new MethodArgumentNotValidException(null, bindingResult);

        // Act
        Map<String, Object> body = handler.handleValidation(ex);

        // Assert
        assertNotNull(body);
        assertEquals("ValidationError", body.get("error"));

        assertTrue(body.containsKey("details"));
        Object detailsObj = body.get("details");
        assertNotNull(detailsObj);
        assertTrue(detailsObj instanceof Map);

        @SuppressWarnings("unchecked")
        Map<String, String> details = (Map<String, String>) detailsObj;

        assertEquals(2, details.size());
        assertEquals("es obligatorio", details.get("nombre"));
        assertEquals("formato inválido", details.get("email"));
    }

    @Test
    void handleConstraint_shouldReturnConstraintViolationWithMessage() {
        // Arrange
        ConstraintViolationException ex = new ConstraintViolationException("violación de constraint", Set.of());

        // Act
        Map<String, Object> body = handler.handleConstraint(ex);

        // Assert
        assertNotNull(body);
        assertEquals("ConstraintViolation", body.get("error"));
        assertEquals("violación de constraint", body.get("details"));
    }

    @Test
    void handleNotFound_shouldReturnNotFoundWithMessage() {
        // Arrange
        NotFoundException ex = new NotFoundException("Recurso no encontrado");

        // Act
        Map<String, Object> body = handler.handleNotFound(ex);

        // Assert
        assertNotNull(body);
        assertEquals("NotFound", body.get("error"));
        assertEquals("Recurso no encontrado", body.get("message"));
    }

    @Test
    void handleGeneric_shouldReturnServerErrorWithMessage() {
        // Arrange
        Exception ex = new Exception("Algo explotó");

        // Act
        Map<String, Object> body = handler.handleGeneric(ex);

        // Assert
        assertNotNull(body);
        assertEquals("ServerError", body.get("error"));
        assertEquals("Algo explotó", body.get("message"));
    }
}
