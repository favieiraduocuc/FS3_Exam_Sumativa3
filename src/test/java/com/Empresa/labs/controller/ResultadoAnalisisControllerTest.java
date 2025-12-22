package com.Empresa.labs.controller;

import com.Empresa.labs.dto.ResultadoAnalisisCreateDTO;
import com.Empresa.labs.dto.ResultadoAnalisisDTO;
import com.Empresa.labs.service.ResultadoAnalisisService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ResultadoAnalisisControllerTest {

    private ResultadoAnalisisService service;
    private ResultadoAnalisisController controller;

    @BeforeEach
    void setUp() {
        service = mock(ResultadoAnalisisService.class);
        controller = new ResultadoAnalisisController(service);
    }

    @Test
    void crear_retornaDTO() {
        ResultadoAnalisisCreateDTO input = new ResultadoAnalisisCreateDTO();
        ResultadoAnalisisDTO output = new ResultadoAnalisisDTO();
        output.setIdResultado(1L);

        when(service.crear(input)).thenReturn(output);

        ResultadoAnalisisDTO result = controller.crear(input);

        assertNotNull(result);
        assertEquals(1L, result.getIdResultado());
        verify(service).crear(input);
    }

    @Test
    void listar_sinFiltros_usaListar() {
        when(service.listar()).thenReturn(List.of(new ResultadoAnalisisDTO()));

        var result = controller.listar(null, null, null, null);

        assertEquals(1, result.size());
        verify(service).listar();
    }

    @Test
    void listar_conRangoFechas_usaListarPorFechaEntre() {
        LocalDateTime desde = LocalDateTime.of(2025, 12, 1, 0, 0);
        LocalDateTime hasta = LocalDateTime.of(2025, 12, 2, 0, 0);

        when(service.listarPorFechaEntre(desde, hasta)).thenReturn(List.of(new ResultadoAnalisisDTO(), new ResultadoAnalisisDTO()));

        var result = controller.listar(null, null, desde, hasta);

        assertEquals(2, result.size());
        verify(service).listarPorFechaEntre(desde, hasta);
    }

    @Test
    void eliminar_retornaMensajeYStatus() {
        doNothing().when(service).eliminar(7L);

        ResponseEntity<Map<String, Object>> response = controller.eliminar(7L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(200, response.getBody().get("status"));
        assertTrue(response.getBody().get("message").toString().contains("ID 7"));

        verify(service).eliminar(7L);
    }
}
