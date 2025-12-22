package com.Empresa.labs.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ResultadoAnalisisTest {

    @Test
    void gettersAndSetters() {
        ResultadoAnalisis e = new ResultadoAnalisis();

        e.setIdResultado(1L);
        e.setDescripcion("Desc");
        e.setResultado("OK");

        assertEquals(1L, e.getIdResultado());
        assertEquals("Desc", e.getDescripcion());
        assertEquals("OK", e.getResultado());
    }
}
