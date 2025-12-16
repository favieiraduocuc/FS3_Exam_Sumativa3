package com.Empresa.labs.service;

import com.Empresa.labs.dto.*;
import java.time.LocalDateTime;
import java.util.List;

public interface ResultadoAnalisisService {
	ResultadoAnalisisDTO crear(ResultadoAnalisisCreateDTO dto);

	ResultadoAnalisisDTO actualizar(Long id, ResultadoAnalisisUpdateDTO dto);

	ResultadoAnalisisDTO obtenerPorId(Long id);

	List<ResultadoAnalisisDTO> listar();

	void eliminar(Long id);

	List<ResultadoAnalisisDTO> listarPorLaboratorio(Long idLab);

	List<ResultadoAnalisisDTO> listarPorUsuario(Long idUsuario);

	List<ResultadoAnalisisDTO> listarPorFechaEntre(LocalDateTime desde, LocalDateTime hasta);
}
