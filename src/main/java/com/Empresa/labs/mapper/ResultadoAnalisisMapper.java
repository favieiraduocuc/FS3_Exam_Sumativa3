package com.Empresa.labs.mapper;

import com.Empresa.labs.dto.ResultadoAnalisisDTO;
import com.Empresa.labs.dto.ResultadoAnalisisCreateDTO;
import com.Empresa.labs.dto.ResultadoAnalisisUpdateDTO;
import com.Empresa.labs.entity.ResultadoAnalisis;

public class ResultadoAnalisisMapper {

    private ResultadoAnalisisMapper() {
    }

    public static ResultadoAnalisisDTO toDTO(ResultadoAnalisis e) {
        if (e == null)
            return null;

        ResultadoAnalisisDTO d = new ResultadoAnalisisDTO();
        d.setIdResultado(e.getIdResultado());
        d.setIdLab(e.getIdLab());
        d.setIdUsuario(e.getIdUsuario());
        d.setDescripcion(e.getDescripcion());
        d.setResultado(e.getResultado());
        d.setFechaAnalisis(e.getFechaAnalisis());
        return d;
    }

    public static ResultadoAnalisis toEntity(ResultadoAnalisisCreateDTO dto) {
        if (dto == null)
            return null;

        ResultadoAnalisis e = new ResultadoAnalisis();
        e.setIdLab(dto.getIdLab());
        e.setIdUsuario(dto.getIdUsuario());
        e.setTipo(dto.getTipo());
        e.setValor(dto.getValor());
        e.setUnidad(dto.getUnidad());
        e.setObservacion(dto.getObservacion());
        e.setDescripcion(dto.getDescripcion());
        e.setResultado(dto.getResultado());
        e.setFechaAnalisis(dto.getFechaAnalisis());
        return e;
    }

    public static void applyUpdate(ResultadoAnalisisUpdateDTO dto, ResultadoAnalisis e) {
        if (dto == null || e == null)
            return;

        if (dto.getDescripcion() != null)
            e.setDescripcion(dto.getDescripcion());
        if (dto.getResultado() != null)
            e.setResultado(dto.getResultado());
        if (dto.getTipo() != null)
            e.setTipo(dto.getTipo());
        if (dto.getValor() != null)
            e.setValor(dto.getValor());
        if (dto.getUnidad() != null)
            e.setUnidad(dto.getUnidad());
        if (dto.getObservacion() != null)
            e.setObservacion(dto.getObservacion());
        if (dto.getFechaAnalisis() != null)
            e.setFechaAnalisis(dto.getFechaAnalisis());
    }
}
