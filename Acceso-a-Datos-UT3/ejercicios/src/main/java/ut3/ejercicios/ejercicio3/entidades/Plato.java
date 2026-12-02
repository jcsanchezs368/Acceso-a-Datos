package ut3.ejercicios.ejercicio3.entidades;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;


@Entity
@Table(
    name = "PLATO",
    schema = "GASTRO",
    check = {
        @CheckConstraint (constraint = "DISPONIBLE = FALSE OR (DISPONIBLE = TRUE AND PRECIO IS NOT NULL)", name = "chk_disponible_precio" ),
        @CheckConstraint (constraint = "calorias IS NULL OR calorias BETWEEN 1 AND 3000", name = "chk_rango_calorias")
    }
)

public class Plato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Integer id;

    @Column(name = "NOMBRE", length = 100, nullable = false)
    private String nombre;

    @Column(name = "PRECIO", precision = 6, scale = 2)
    private BigDecimal precio;

    @Column(name = "CALORIAS")
    private Integer calorias;

    @Column(name = "DISPONIBLE", nullable = false)
    private Boolean disponible;

    @ManyToOne(optional = false)
    @JoinColumn (name = "RESTAURANTE_ID", nullable = false)
    private Restaurante restaurante;

    @OneToMany(mappedBy = "plato")
    @OrderBy("numPaso ASC")
    private List<PasoReceta> pasos = new ArrayList<>();

    public Plato() {
    }

    public Plato(String nombre, BigDecimal precio, Integer calorias,
                 Boolean disponible, Restaurante restaurante) {
        this.nombre = nombre;
        this.precio = precio;
        this.calorias = calorias;
        this.disponible = disponible;
        this.restaurante = restaurante;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Integer getCalorias() {
        return calorias;
    }

    public void setCalorias(Integer calorias) {
        this.calorias = calorias;
    }

    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }

    public Restaurante getRestaurante() {
        return restaurante;
    }

    public void setRestaurante(Restaurante restaurante) {
        this.restaurante = restaurante;
    }

    public List<PasoReceta> getPasos() {
        return pasos;
    }

    public void setPasos(List<PasoReceta> pasos) {
        this.pasos = pasos;
    }
}