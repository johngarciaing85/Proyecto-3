package com.trabajo3.universidad.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
@Table(name = "universidades")
public class Universidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    private String ciudad;

    @Enumerated(EnumType.STRING)
    private TipoUniversidad tipo;

    @OneToMany(mappedBy = "universidad", cascade = CascadeType.ALL)
    private List<Facultad> facultades;

    public void ofrecerCarrera(String carrera) {
        System.out.println(nombre + " ofrece: " + carrera);
    }

    public enum TipoUniversidad {
        PUBLICA, PRIVADA, VIRTUAL
    }
}