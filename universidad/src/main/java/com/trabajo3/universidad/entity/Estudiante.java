package com.trabajo3.universidad.entity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "estudiantes")
@PrimaryKeyJoinColumn(name = "persona_id")
public class Estudiante extends PersonaBase {

    private String codigoEstudiantil;

    @Enumerated(EnumType.STRING)
    private TipoEstudiante tipoEstudiante;

    @ManyToOne
    @JoinColumn(name = "programa_id")
    private Programa programa;

    public void matricularMaterias() {
        System.out.println(getNombre() + " matriculando materias.");
    }

    public enum TipoEstudiante {
        PREGRADO, POSGRADO, INTERCAMBIO
    }
}