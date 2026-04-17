package com.trabajo3.universidad.entity;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "programas")
public class Programa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Enumerated(EnumType.STRING)
    private TipoPrograma tipo;

    @ManyToOne
    @JoinColumn(name = "facultad_id")
    private Facultad facultad;

    @ManyToOne
    @JoinColumn(name = "area_id")
    private AreaEstudio areaEstudio;

    public void inscribirEstudiante(Estudiante e) {
        System.out.println(e.getNombre() + " inscrito en " + nombre);
    }

    public enum TipoPrograma {
        PREGRADO, TECNOLOGIA, POSGRADO
    }
}