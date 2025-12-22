package com.Empresa.labs.mapper;

import com.Empresa.labs.dto.ResultadoAnalisisCreateDTO;
import com.Empresa.labs.dto.ResultadoAnalisisDTO;
import com.Empresa.labs.dto.ResultadoAnalisisUpdateDTO;
import com.Empresa.labs.entity.ResultadoAnalisis;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ResultadoAnalisisMapperTest {

    @Test
    void toDTO_null_retornaNull() {
        assertNull(ResultadoAnalisisMapper.toDTO(null));
    }

    @Test
    void toDTO_mapeaCamposPrincipales() {
        LocalDateTime fecha = LocalDateTime.of(2025, 12, 21, 10, 30);

        ResultadoAnalisis entity = new ResultadoAnalisis();
        entity.setIdResultado(10L);
        entity.setIdLab(1L);
        entity.setIdUsuario(2L);
        entity.setDescripcion("Desc");
        entity.setResultado("OK");
        entity.setFechaAnalisis(fecha);

        ResultadoAnalisisDTO dto = ResultadoAnalisisMapper.toDTO(entity);

        assertNotNull(dto);
        assertEquals(10L, dto.getIdResultado());
        assertEquals(1L, dto.getIdLab());
        assertEquals(2L, dto.getIdUsuario());
        assertEquals("Desc", dto.getDescripcion());
        assertEquals("OK", dto.getResultado());
        assertEquals(fecha, dto.getFechaAnalisis());
    }

    @Test
    void toEntity_null_retornaNull() {
        assertNull(ResultadoAnalisisMapper.toEntity(null));
    }

    @Test
    void toEntity_mapeaTodosLosCampos() {
        LocalDateTime fecha = LocalDateTime.of(2025, 12, 21, 11, 0);

        ResultadoAnalisisCreateDTO dto = new ResultadoAnalisisCreateDTO();
        dto.setIdLab(7L);
        dto.setIdUsuario(8L);
        dto.setTipo("Sangre");
        dto.setValor("12.5");
        dto.setUnidad("mg/dL");
        dto.setObservacion("Obs");
        dto.setDescripcion("Desc");
        dto.setResultado("Normal");
        dto.setFechaAnalisis(fecha);

        ResultadoAnalisis entity = ResultadoAnalisisMapper.toEntity(dto);

        assertNotNull(entity);
        assertEquals(7L, entity.getIdLab());
        assertEquals(8L, entity.getIdUsuario());
        assertEquals("Sangre", entity.getTipo());
        assertEquals("12.5", entity.getValor());
        assertEquals("mg/dL", entity.getUnidad());
        assertEquals("Obs", entity.getObservacion());
        assertEquals("Desc", entity.getDescripcion());
        assertEquals("Normal", entity.getResultado());
        assertEquals(fecha, entity.getFechaAnalisis());
    }

    @Test
    void applyUpdate_siDtoONull_noHaceNadaYNoFalla() {
        ResultadoAnalisis entity = new ResultadoAnalisis();
        entity.setDescripcion("A");

        // dto null
        ResultadoAnalisisMapper.applyUpdate(null, entity);
        assertEquals("A", entity.getDescripcion());

        // entity null
        ResultadoAnalisisUpdateDTO dto = new ResultadoAnalisisUpdateDTO();
        dto.setDescripcion("B");
        assertDoesNotThrow(() -> ResultadoAnalisisMapper.applyUpdate(dto, null));
    }

    @Test
    void applyUpdate_actualizaSoloCamposNoNulos() {
        LocalDateTime fechaOriginal = LocalDateTime.of(2025, 12, 20, 9, 0);
        LocalDateTime fechaNueva = LocalDateTime.of(2025, 12, 21, 9, 0);

        ResultadoAnalisis entity = new ResultadoAnalisis();
        entity.setDescripcion("Desc original");
        entity.setResultado("Res original");
        entity.setTipo("Tipo original");
        entity.setValor("Valor original");
        entity.setUnidad("Unidad original");
        entity.setObservacion("Obs original");
        entity.setFechaAnalisis(fechaOriginal);

        ResultadoAnalisisUpdateDTO dto = new ResultadoAnalisisUpdateDTO();
        dto.setDescripcion("Desc nueva");   // se actualiza
        dto.setValor("Valor nuevo");       // se actualiza
        dto.setFechaAnalisis(fechaNueva);  // se actualiza
        // el resto queda null -> no debería tocarse

        ResultadoAnalisisMapper.applyUpdate(dto, entity);

        assertEquals("Desc nueva", entity.getDescripcion());
        assertEquals("Res original", entity.getResultado());
        assertEquals("Tipo original", entity.getTipo());
        assertEquals("Valor nuevo", entity.getValor());
        assertEquals("Unidad original", entity.getUnidad());
        assertEquals("Obs original", entity.getObservacion());
        assertEquals(fechaNueva, entity.getFechaAnalisis());
    }

    @Test
    void applyUpdate_actualizaTodoCuandoVieneCompleto() {
        LocalDateTime fechaNueva = LocalDateTime.of(2025, 12, 21, 12, 0);

        ResultadoAnalisis entity = new ResultadoAnalisis();
        entity.setDescripcion("x");
        entity.setResultado("x");
        entity.setTipo("x");
        entity.setValor("x");
        entity.setUnidad("x");
        entity.setObservacion("x");
        entity.setFechaAnalisis(LocalDateTime.of(2025, 1, 1, 0, 0));

        ResultadoAnalisisUpdateDTO dto = new ResultadoAnalisisUpdateDTO();
        dto.setDescripcion("Desc");
        dto.setResultado("OK");
        dto.setTipo("Orina");
        dto.setValor("100");
        dto.setUnidad("ml");
        dto.setObservacion("Todo bien");
        dto.setFechaAnalisis(fechaNueva);

        ResultadoAnalisisMapper.applyUpdate(dto, entity);

        assertEquals("Desc", entity.getDescripcion());
        assertEquals("OK", entity.getResultado());
        assertEquals("Orina", entity.getTipo());
        assertEquals("100", entity.getValor());
        assertEquals("ml", entity.getUnidad());
        assertEquals("Todo bien", entity.getObservacion());
        assertEquals(fechaNueva, entity.getFechaAnalisis());
    }
}
