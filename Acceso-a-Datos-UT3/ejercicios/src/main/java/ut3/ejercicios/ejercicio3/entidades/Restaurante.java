package ut3.ejercicios.ejercicio3.entidades;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;




@Entity 
@Table (name = "RESTAURANTE",
    schema = "GASTRO",
    check = @CheckConstraint (constraint = "TELEFONO IS NULL OR TELEFONO ~ '^[0-9]{9}$'", name = "chk_telefono_nulo_o_completo")
)

public class Restaurante {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "ID")
    private Integer id;

    @Column(name = "NOMBRE", length = 100, nullable = false)
    private String nombre;

    @Column(name = "LOCALIDAD", length = 50, nullable = false)
    private String localidad;

    @Column(name = "FECHA_APERTURA", nullable = false)
    private LocalDate fechaApertura;

    @Column(name = "TELEFONO", columnDefinition = "CHAR(9)")
    private String telefono;

    @Column(name = "TERRAZA", nullable = false)
    private Boolean terraza;

    @OneToMany(mappedBy = "restaurante")
    private List<Plato> platos = new ArrayList<>();

    public Restaurante() {
    }

    public Restaurante(String nombre, String localidad, LocalDate fechaApertura,
                       String telefono, Boolean terraza) {
        this.nombre = nombre;
        this.localidad = localidad;
        this.fechaApertura = fechaApertura;
        this.telefono = telefono;
        this.terraza = terraza;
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

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public LocalDate getFechaApertura() {
        return fechaApertura;
    }

    public void setFechaApertura(LocalDate fechaApertura) {
        this.fechaApertura = fechaApertura;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Boolean getTerraza() {
        return terraza;
    }

    public void setTerraza(Boolean terraza) {
        this.terraza = terraza;
    }

    public List<Plato> getPlatos() {
        return platos;
    }

    public void setPlatos(List<Plato> platos) {
        this.platos = platos;
    }
}