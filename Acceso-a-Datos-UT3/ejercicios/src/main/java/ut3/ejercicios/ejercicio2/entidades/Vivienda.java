package ut3.ejercicios.ejercicio2.entidades;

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
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "VIVIENDA", schema = "INMOBILIARIA", check = {
        @CheckConstraint(name = "chk_superficie_mayor_cero", constraint = "superficie > 0"),

        @CheckConstraint(name = "chk_precio_no_negativo", constraint = "precio >= 0"),

        @CheckConstraint(name = "chk_tipo_vivienda", constraint = "tipo IN ('PISO', 'CASA', 'ESTUDIO')")
})
public class Vivienda {

    @Id
    @SequenceGenerator(allocationSize = 1, initialValue = 1, name = "vivienda_seq", sequenceName = "VIVIENDA_SEQ")
    @GeneratedValue(generator = "vivienda_seq", strategy = GenerationType.SEQUENCE)
    private int id;

    @Column(length = 150, nullable = false)
    private String localidad;

    @Column(nullable = false)
    private int anyo_construccion;

    @Column(precision = 8, scale = 2, nullable = false)
    private BigDecimal superficie;

    @Column(precision = 12, scale = 2)
    private BigDecimal precio;

    @Column(nullable = false)
    private boolean disponible;

    @Column(length = 7, nullable = false)
    private String tipo;

    @ManyToOne
    @JoinColumn(name = "propietario_id")
    private Propietario propietario;

    @OneToMany(mappedBy = "vivienda")
    private List<FichaCatastral> fichasCatastrales = new ArrayList<>();

    @ManyToMany
    @JoinTable(name = "VIVIENDA_CARACTERISTICA", schema = "inmobiliaria", joinColumns = @JoinColumn(name = "vivienda_id"), inverseJoinColumns = @JoinColumn(name = "caracteristica_id"))
    private List<Caracteristica> caracteristicas = new ArrayList<>();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAnyo_construccion() {
        return anyo_construccion;
    }

    public void setAnyo_construccion(int anyo_construccion) {
        this.anyo_construccion = anyo_construccion;
    }

    public BigDecimal getSuperficie() {
        return superficie;
    }

    public void setSuperficie(BigDecimal superficie) {
        this.superficie = superficie;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
    }

    public List<FichaCatastral> getFichasCatastrales() {
        return fichasCatastrales;
    }

    public void setFichasCatastrales(List<FichaCatastral> fichasCatastrales) {
        this.fichasCatastrales = fichasCatastrales;
    }

    public List<Caracteristica> getCaracteristicas() {
        return caracteristicas;
    }

    public void setCaracteristicas(List<Caracteristica> caracteristicas) {
        this.caracteristicas = caracteristicas;
    }

}
