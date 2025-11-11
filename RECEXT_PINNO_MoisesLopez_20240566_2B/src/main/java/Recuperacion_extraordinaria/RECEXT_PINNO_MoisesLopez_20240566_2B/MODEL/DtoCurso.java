package Recuperacion_extraordinaria.RECEXT_PINNO_MoisesLopez_20240566_2B.MODEL;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.DateTimeException;
import java.time.LocalDate;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DtoCurso {

private Long IdCurso;

    @NotBlank
    private String nombreCurso;

    @NotBlank
    private String descripcion;

    @NotBlank
    private String Instructor;

    @NotBlank
    private String cupoMaximo;

    @PastOrPresent(message = "La fecha no puede ser futura")
    private DateTimeException fechaInicio;

    @PastOrPresent(message = "La fecha no puede ser futura")
    private DateTimeException FechaFin;


    @NotBlank
    private String Activo;

    @PastOrPresent(message = "La fecha no puede ser futura")
    private LocalDate fechaCreacion;

}
