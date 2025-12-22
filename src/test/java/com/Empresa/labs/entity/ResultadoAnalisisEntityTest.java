package com.Empresa.labs.entity;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ResultadoAnalisisEntityTest {

    @Test
    void gettersAndSetters() {
        ResultadoAnalisis e = new ResultadoAnalisis();

        LocalDateTime fecha = LocalDateTime.now();

        e.setIdResultado(1L);
        e.setIdLab(2L);
        e.setIdUsuario(3L);
        e.setTipo("Sangre");
        e.setValor("12");
        e.setUnidad("mg");
        e.setDescripcion("Desc");
        e.setResultado("OK");
        e.setFechaAnalisis(fecha);

        assertEquals(1L, e.getIdResultado());
        assertEquals(2L, e.getIdLab());
        assertEquals(3L, e.getIdUsuario());
        assertEquals("Sangre", e.getTipo());
        assertEquals("12", e.getValor());
        assertEquals("mg", e.getUnidad());
        assertEquals("Desc", e.getDescripcion());
        assertEquals("OK", e.getResultado());
        assertEquals(fecha, e.getFechaAnalisis());
    }
}
