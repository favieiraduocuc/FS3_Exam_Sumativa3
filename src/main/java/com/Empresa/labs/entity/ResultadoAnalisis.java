package com.Empresa.labs.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "RESULTADO_ANALISIS", schema = "LABS")
public class ResultadoAnalisis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_RESULTADO")
    private Long idResultado;

    @NotNull
    @Column(name = "ID_LAB", nullable = false)
    private Long idLab;

    @NotNull
    @Column(name = "ID_USUARIO", nullable = false)
    private Long idUsuario;

    // 🔹 FECHA_RESULTADO: la llena la BD con SYSDATE
    @Column(name = "FECHA_RESULTADO", nullable = false, updatable = false, insertable = false)
    private LocalDateTime fechaResultado;

    // 🔹 FECHA_ANALISIS: opcional (tu tabla la define como NULL permitido)
    @Column(name = "FECHA_ANALISIS")
    private LocalDateTime fechaAnalisis;

    @NotBlank
    @Size(max = 60)
    @Column(name = "TIPO", nullable = false, length = 60)
    private String tipo;

    @Size(max = 200)
    @Column(name = "VALOR", length = 200)
    private String valor;

    @Size(max = 20)
    @Column(name = "UNIDAD", length = 20)
    private String unidad;

    @Size(max = 4000)
    @Column(name = "OBSERVACION", length = 4000)
    private String observacion;

    @Size(max = 500)
    @Column(name = "DESCRIPCION", length = 500)
    private String descripcion;

    @Size(max = 200)
    @Column(name = "RESULTADO", length = 200)
    private String resultado;
}
