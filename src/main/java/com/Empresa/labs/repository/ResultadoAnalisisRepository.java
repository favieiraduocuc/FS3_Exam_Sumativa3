package com.Empresa.labs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Empresa.labs.entity.ResultadoAnalisis;
import java.time.LocalDateTime;
import java.util.List;

public interface ResultadoAnalisisRepository extends JpaRepository<ResultadoAnalisis, Long> {
	List<ResultadoAnalisis> findByIdLab(Long idLab);

	List<ResultadoAnalisis> findByIdUsuario(Long idUsuario);

	List<ResultadoAnalisis> findByFechaAnalisisBetween(LocalDateTime desde, LocalDateTime hasta);
}
