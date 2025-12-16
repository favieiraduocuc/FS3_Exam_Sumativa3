package com.Empresa.labs.service.impl;

import com.Empresa.labs.dto.*;
import com.Empresa.labs.entity.*;
import com.Empresa.labs.exceptions.NotFoundException;
import com.Empresa.labs.mapper.ResultadoAnalisisMapper;
import com.Empresa.labs.repository.*;
import com.Empresa.labs.service.ResultadoAnalisisService;

import jakarta.validation.Valid;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional
public class ResultadoAnalisisServiceImpl implements ResultadoAnalisisService {
    private final ResultadoAnalisisRepository repo;

    public ResultadoAnalisisServiceImpl(ResultadoAnalisisRepository repo) {
        this.repo = repo;
    }

    @Override
    public ResultadoAnalisisDTO crear(@Valid ResultadoAnalisisCreateDTO dto) {
        log.info("Creando nuevo resultado de análisis: {}", dto);

        ResultadoAnalisis e = ResultadoAnalisisMapper.toEntity(dto);
        // Normalizamos algunos campos por si vienen en blanco
        e.setValor(nonBlankOrNull(e.getValor()));
        e.setUnidad(nonBlankOrDefault(e.getUnidad(), "N/A"));
        e.setObservacion(nonBlankOrNull(e.getObservacion()));
        e.setDescripcion(nonBlankOrNull(e.getDescripcion()));
        e.setResultado(nonBlankOrNull(e.getResultado()));
        if (e.getFechaAnalisis() == null) {
            e.setFechaAnalisis(LocalDateTime.now());
        }

        ResultadoAnalisis saved = repo.save(e);
        log.debug("Resultado de análisis creado con ID: {}", saved.getIdResultado());
        return ResultadoAnalisisMapper.toDTO(saved);
    }

    private static String nonBlankOrNull(String s) {
        return (s != null && !s.isBlank()) ? s : null;
    }

    private static String nonBlankOrDefault(String s, String def) {
        return (s != null && !s.isBlank()) ? s : def;
    }

    @Transactional
    @Override
    public ResultadoAnalisisDTO actualizar(Long id, ResultadoAnalisisUpdateDTO dto) {
        log.info("Actualizando resultado de análisis ID: {}", id);
        ResultadoAnalisis e = repo.findById(id)
                .orElseThrow(() -> {
                    log.error("Resultado con ID {} no encontrado para actualización", id);
                    return new NotFoundException("Resultado no encontrado");
                });

        if (dto.getDescripcion() != null) e.setDescripcion(dto.getDescripcion());
        if (dto.getResultado() != null) e.setResultado(dto.getResultado());
        if (dto.getTipo() != null) e.setTipo(dto.getTipo());
        if (dto.getValor() != null) e.setValor(dto.getValor());
        if (dto.getUnidad() != null) e.setUnidad(dto.getUnidad());
        if (dto.getObservacion() != null) e.setObservacion(dto.getObservacion());
        if (dto.getFechaAnalisis() != null) e.setFechaAnalisis(dto.getFechaAnalisis());

        ResultadoAnalisis actualizado = repo.save(e);
        log.debug("Resultado de análisis actualizado correctamente: {}", actualizado.getIdResultado());
        return ResultadoAnalisisMapper.toDTO(actualizado);
    }

    @Transactional(readOnly = true)
    public ResultadoAnalisisDTO obtenerPorId(Long id) {
        log.info("Obteniendo resultado de análisis ID: {}", id);
        return repo.findById(id)
                .map(ResultadoAnalisisMapper::toDTO)
                .orElseThrow(() -> {
                    log.warn("Resultado con ID {} no encontrado", id);
                    return new NotFoundException("Resultado no encontrado");
                });
    }

    @Transactional(readOnly = true)
    public List<ResultadoAnalisisDTO> listar() {
        log.info("Listando todos los resultados de análisis");
        return repo.findAll()
                .stream()
                .map(ResultadoAnalisisMapper::toDTO)
                .collect(Collectors.toList());
    }

    public void eliminar(Long id) {
        log.info("Eliminando resultado de análisis ID: {}", id);
        if (!repo.existsById(id)) {
            log.error("Intento de eliminar resultado inexistente con ID {}", id);
            throw new NotFoundException("Resultado no encontrado");
        }
        repo.deleteById(id);
        log.debug("Resultado de análisis eliminado con ID {}", id);
    }

    @Transactional(readOnly = true)
    public List<ResultadoAnalisisDTO> listarPorLaboratorio(Long idLab) {
        log.info("Listando resultados de análisis por laboratorio ID: {}", idLab);
        return repo.findByIdLab(idLab)
                .stream()
                .map(ResultadoAnalisisMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ResultadoAnalisisDTO> listarPorUsuario(Long idUsuario) {
        log.info("Listando resultados de análisis por usuario ID: {}", idUsuario);
        return repo.findByIdUsuario(idUsuario)
                .stream()
                .map(ResultadoAnalisisMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ResultadoAnalisisDTO> listarPorFechaEntre(LocalDateTime desde, LocalDateTime hasta) {
        log.info("Listando resultados de análisis entre {} y {}", desde, hasta);
        return repo.findByFechaAnalisisBetween(desde, hasta)
                .stream()
                .map(ResultadoAnalisisMapper::toDTO)
                .collect(Collectors.toList());
    }
}
