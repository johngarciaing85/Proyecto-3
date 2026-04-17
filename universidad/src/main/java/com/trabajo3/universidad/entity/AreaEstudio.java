package com.trabajo3.universidad.entity;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "areas_estudio")
public class AreaEstudio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Enumerated(EnumType.STRING)
    private TipoArea tipo;

    public void asignarPensum(String pensum) {
        System.out.println("Pensum " + pensum + " asignado a " + nombre);
    }

    public enum TipoArea {
        CIENCIAS_EXACTAS, CIENCIAS_SOCIALES, ARTES_DISENO,
        INGENIERIA, CIENCIAS_SALUD
    }
}