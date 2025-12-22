package com.Empresa.labs.service.impl;

import com.Empresa.labs.dto.ResultadoAnalisisCreateDTO;
import com.Empresa.labs.dto.ResultadoAnalisisDTO;
import com.Empresa.labs.entity.ResultadoAnalisis;
import com.Empresa.labs.repository.ResultadoAnalisisRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class ResultadoAnalisisServiceImplTest {

    @Mock
    private ResultadoAnalisisRepository repository;

    @InjectMocks
    private ResultadoAnalisisServiceImpl service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void crear_ok() {
        ResultadoAnalisisCreateDTO dto = new ResultadoAnalisisCreateDTO();
        dto.setDescripcion("Test");
        dto.setResultado("OK");
        dto.setIdLab(1L);
        dto.setIdUsuario(1L);
        dto.setFechaAnalisis(LocalDateTime.now());

        ResultadoAnalisis entity = new ResultadoAnalisis();
        entity.setIdResultado(10L);
        entity.setDescripcion("Test");
        entity.setResultado("OK");

        when(repository.save(any(ResultadoAnalisis.class))).thenReturn(entity);

        ResultadoAnalisisDTO result = service.crear(dto);

        assertNotNull(result);
        assertEquals("Test", result.getDescripcion());
    }

    @Test
    void obtenerPorId_ok() {
        ResultadoAnalisis entity = new ResultadoAnalisis();
        entity.setIdResultado(5L);

        when(repository.findById(5L)).thenReturn(java.util.Optional.of(entity));

        ResultadoAnalisisDTO dto = service.obtenerPorId(5L);

        assertNotNull(dto);
        assertEquals(5L, dto.getIdResultado());
    }
}
