package Recuperacion_extraordinaria.RECEXT_PINNO_MoisesLopez_20240566_2B.ENTITY;

import jakarta.persistence.*;
import lombok.*;

import java.time.DateTimeException;
import java.time.LocalDate;

@Entity
@Table(name = "cursos")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EntityCurso {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_curso_id")
    @SequenceGenerator(sequenceName = "seq_curso_id", name = "seq_curso_id", allocationSize = 1)
    @Column(name = "CURSO_ID")
    private Long idcurso;
    @Column(name = "NOMBRE")
    private String nombreCurso;
    @Column(name = "DESCRIPCION")
    private String descripcionCurso;
    @Column(name = "INSTRUCTOR")
    private String instructorcurso;
    @Column(name = "CUPO_MAXIMO")
    private String CupoMaximo;
    @Column(name = "FECHAINICIO")
    private DateTimeException fechaInICIO;
    @Column(name = "FECHAFIN")
    private DateTimeException fechaFin;
    @Column (name = "ACTIVO")
    private String Activo;
    @Column(name = "FECHACREACION")
    private LocalDate fechacreacion;



}
