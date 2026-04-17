package com.trabajo3.universidad.entity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "docentes")
@PrimaryKeyJoinColumn(name = "persona_id")
public class Docente extends PersonaBase {

    private String titulo;

    @Enumerated(EnumType.STRING)
    private TipoDocente tipoDocente;

    @ManyToOne
    @JoinColumn(name = "facultad_id")
    private Facultad facultad;

    public void dictarClase() {
        System.out.println(getNombre() + " está dictando clase.");
    }

    public enum TipoDocente {
        CATEDRA, PLANTA, INVESTIGADOR
    }
}