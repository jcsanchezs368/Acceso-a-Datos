package ut3.ejercicios.ejercicio3.entidades;

import java.util.UUID;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;


@Entity
@Table(
    name = "PASO_RECETA",
    schema = "GASTRO",
    check = @CheckConstraint (constraint = "TRIM(DESCRIPCION) <> ''", name = "chk_descripcion_vacia" ),
    uniqueConstraints = @UniqueConstraint(
            columnNames = {"PLATO_ID", "NUM_PASO"}
    )
)

public class PasoReceta {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "ID")
    private UUID id;

    @Column(name = "DESCRIPCION", length = 500, nullable = false)
    private String descripcion;

    @Column(name = "TIEMPO_MINUTOS")
    private Integer tiempoMinutos;

    @Column(name = "NUM_PASO", nullable = false)
    private Integer numPaso;

    @ManyToOne 
    @JoinColumn (name = "PLATO_ID", nullable = false)
    private Plato plato;

    @ManyToOne
    @JoinColumn(name = "INGREDIENTE_NOMBRE")
    private Ingrediente ingrediente;

    public PasoReceta() {
    }

    public PasoReceta(String descripcion, Integer tiempoMinutos,
                      Integer numPaso, Plato plato, Ingrediente ingrediente) {
        this.descripcion = descripcion;
        this.tiempoMinutos = tiempoMinutos;
        this.numPaso = numPaso;
        this.plato = plato;
        this.ingrediente = ingrediente;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getTiempoMinutos() {
        return tiempoMinutos;
    }

    public void setTiempoMinutos(Integer tiempoMinutos) {
        this.tiempoMinutos = tiempoMinutos;
    }

    public Integer getNumPaso() {
        return numPaso;
    }

    public void setNumPaso(Integer numPaso) {
        this.numPaso = numPaso;
    }

    public Plato getPlato() {
        return plato;
    }

    public void setPlato(Plato plato) {
        this.plato = plato;
    }

    public Ingrediente getIngrediente() {
        return ingrediente;
    }

    public void setIngrediente(Ingrediente ingrediente) {
        this.ingrediente = ingrediente;
    }
}
