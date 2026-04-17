package com.trabajo3.universidad.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
@Table(name = "facultades")
public class Facultad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @ManyToOne
    @JoinColumn(name = "universidad_id")
    private Universidad universidad;

    @OneToMany(mappedBy = "facultad", cascade = CascadeType.ALL)
    private List<Programa> programas;

    public void gestionarPrograma() {
        System.out.println("Gestionando programas de " + nombre);
    }
}