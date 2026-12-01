package ut3.ejercicios.ejercicio2.entidades;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "CARACTERISTICA", schema = "INMOBILIARIA")
public class Caracteristica {

    @Id
    @SequenceGenerator(name = "caracteristica_seq", sequenceName = "CARACTERISTICA_SEQ", allocationSize = 1, initialValue = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "caracteristica_seq")
    private int id;

    @Column(length = 50, nullable = false, unique = true)
    private String nombre;

    @ManyToMany(mappedBy = "caracteristicas")
    private List<Vivienda> viviendas = new ArrayList<>();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Vivienda> getViviendas() {
        return viviendas;
    }

    public void setViviendas(List<Vivienda> viviendas) {
        this.viviendas = viviendas;
    }

}