package ut3.ejercicios.ejercicio3.entidades;

import java.util.ArrayList;
import java.util.List;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "INGREDIENTE", schema = "GASTRO")
public class Ingrediente {

    @Id
    @Column(name = "NOMBRE", length = 50)
    private String nombre;

    @Column(name = "ALERGENO", nullable = false)
    private Boolean alergeno;

    @OneToMany(mappedBy = "ingrediente")
    private List<PasoReceta> pasos = new ArrayList<>();

    public Ingrediente() {
    }

    public Ingrediente(String nombre, Boolean alergeno) {
        this.nombre = nombre;
        this.alergeno = alergeno;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Boolean getAlergeno() {
        return alergeno;
    }

    public void setAlergeno(Boolean alergeno) {
        this.alergeno = alergeno;
    }

    public List<PasoReceta> getPasos() {
        return pasos;
    }

    public void setPasos(List<PasoReceta> pasos) {
        this.pasos = pasos;
    }
}
