package ut3.ejercicios.ejercicio2.dtos;

import java.math.BigDecimal;

public class ResumenPropietarioDto {

    private int propietarioId;
    private String nombre;
    private Long cantidadViviendas;
    private BigDecimal superficieTotal;

    public ResumenPropietarioDto(int propietarioId, String nombre, Long cantidadViviendas, BigDecimal superficieTotal) {
        this.propietarioId = propietarioId;
        this.nombre = nombre;
        this.cantidadViviendas = cantidadViviendas;
        this.superficieTotal = superficieTotal;
    }

    public int getPropietarioId() {
        return propietarioId;
    }

    public void setPropietarioId(int propietarioId) {
        this.propietarioId = propietarioId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getCantidadViviendas() {
        return cantidadViviendas;
    }

    public void setCantidadViviendas(Long cantidadViviendas) {
        this.cantidadViviendas = cantidadViviendas;
    }

    public BigDecimal getSuperficieTotal() {
        return superficieTotal;
    }

    public void setSuperficieTotal(BigDecimal superficieTotal) {
        this.superficieTotal = superficieTotal;
    }

    @Override
    public String toString() {
        return "Propietario ID: " + propietarioId
                + " | Nombre: " + nombre
                + " | Viviendas: " + cantidadViviendas
                + " | Superficie total: " + superficieTotal;
    }
}
