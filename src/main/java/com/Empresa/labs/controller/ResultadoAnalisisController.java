package com.Empresa.labs.controller;

import com.Empresa.labs.dto.*;
import com.Empresa.labs.service.ResultadoAnalisisService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/resultados")
public class ResultadoAnalisisController {
	private final ResultadoAnalisisService service;

	public ResultadoAnalisisController(ResultadoAnalisisService s) {
		this.service = s;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ResultadoAnalisisDTO crear(@Valid @RequestBody ResultadoAnalisisCreateDTO dto) {
		return service.crear(dto);
	}

	@GetMapping
	public List<ResultadoAnalisisDTO> listar(@RequestParam(required = false) Long labId,
			@RequestParam(required = false) Long usuarioId,
			@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime desde,
			@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime hasta) {
		if (labId != null)
			return service.listarPorLaboratorio(labId);
		if (usuarioId != null)
			return service.listarPorUsuario(usuarioId);
		if (desde != null && hasta != null)
			return service.listarPorFechaEntre(desde, hasta);
		return service.listar();
	}

	@GetMapping("/{id}")
	public ResultadoAnalisisDTO obtener(@PathVariable Long id) {
		return service.obtenerPorId(id);
	}
	
	@GetMapping("/listar-usuario/{idUsuario}")
	public List<ResultadoAnalisisDTO> listarPorUsuarioid(@PathVariable Long idUsuario) {
		return service.listarPorUsuario(idUsuario);
	}


	@PutMapping("/{id}")
	public ResultadoAnalisisDTO actualizar(@PathVariable Long id, @Valid @RequestBody ResultadoAnalisisUpdateDTO dto) {
		return service.actualizar(id, dto);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Map<String, Object>> eliminar(@PathVariable Long id) {
	    service.eliminar(id);

	    Map<String, Object> body = new HashMap<>();
	    body.put("message", "✅ El examen de laboratorio con ID " + id + " fue eliminado correctamente.");
	    body.put("status", HttpStatus.OK.value());

	    return ResponseEntity.ok(body);
	}

	
	@GetMapping("/entre")
	public List<ResultadoAnalisisDTO> listarEntre(
	        @RequestParam String desde,
	        @RequestParam String hasta) {

	    LocalDate d = parseFlexible(desde);
	    LocalDate h = parseFlexible(hasta);

	    // Rango inclusivo por día: [00:00 del desde, 00:00 del (hasta+1))
	    LocalDateTime inicio = d.atStartOfDay();
	    LocalDateTime finExclusivo = h.plusDays(1).atStartOfDay();

	    return service.listarPorFechaEntre(inicio, finExclusivo);
	}

	private static LocalDate parseFlexible(String raw) {
	    String s = raw.trim();
	    try { return LocalDate.parse(s, DateTimeFormatter.ofPattern("yyyy/MM/dd")); }
	    catch (Exception ignore) {}
	    try { return LocalDate.parse(s, DateTimeFormatter.ISO_LOCAL_DATE); } // yyyy-MM-dd
	    catch (Exception ignore) {}
	    throw new IllegalArgumentException("Fecha inválida: " + s + " (usa yyyy/MM/dd o yyyy-MM-dd)");
	}

}
