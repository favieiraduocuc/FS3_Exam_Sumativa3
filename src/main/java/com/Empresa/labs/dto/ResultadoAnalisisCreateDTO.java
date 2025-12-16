package com.Empresa.labs.dto;

import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResultadoAnalisisCreateDTO {

    @NotNull
    private Long idLab;

    @NotNull
    private Long idUsuario;

    @NotBlank
    @Size(max = 60)
    private String tipo;

    @Size(max = 200)
    private String valor;

    @Size(max = 20)
    private String unidad;

    @Size(max = 4000)
    private String observacion;

    @Size(max = 500)
    private String descripcion;

    @NotBlank
    @Size(max = 200)
    private String resultado;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime fechaAnalisis;
}
