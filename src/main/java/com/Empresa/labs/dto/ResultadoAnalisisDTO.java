package com.Empresa.labs.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResultadoAnalisisDTO {

    @Schema(description = "Identificador único del resultado")
    private Long idResultado;

    @Schema(description = "Identificador del laboratorio asociado")
    private Long idLab;

    @Schema(description = "Identificador del usuario asociado")
    private Long idUsuario;

    @Schema(description = "Descripción general del análisis realizado", example = "Evaluación química básica")
    private String descripcion;

    @Schema(description = "Resultado textual del análisis", example = "Negativo para contaminantes")
    private String resultado;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(description = "Fecha y hora en que se realizó el análisis", example = "2025-10-24T15:30:00")
    private LocalDateTime fechaAnalisis;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(description = "Fecha y hora en que se registró el resultado", example = "2025-10-24T16:00:00")
    private LocalDateTime fechaResultado;   // 🔹 AGREGADO
}
