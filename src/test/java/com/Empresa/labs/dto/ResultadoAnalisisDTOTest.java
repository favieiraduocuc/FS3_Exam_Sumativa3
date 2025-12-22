package com.Empresa.labs.dto;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ResultadoAnalisisDTOTest {

    @Test
    void gettersAndSetters() {
        ResultadoAnalisisDTO dto = new ResultadoAnalisisDTO();
        LocalDateTime fecha = LocalDateTime.now();

        dto.setIdResultado(1L);
        dto.setIdLab(2L);
        dto.setIdUsuario(3L);
        dto.setDescripcion("Desc");
        dto.setResultado("OK");
        dto.setFechaAnalisis(fecha);

        assertEquals(1L, dto.getIdResultado());
        assertEquals(2L, dto.getIdLab());
        assertEquals(3L, dto.getIdUsuario());
        assertEquals("Desc", dto.getDescripcion());
        assertEquals("OK", dto.getResultado());
        assertEquals(fecha, dto.getFechaAnalisis());
    }
}
