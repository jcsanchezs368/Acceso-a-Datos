package ut3.ejercicios.ejercicio2.dtos;

import java.math.BigDecimal;

public class ComparacionViviendaDto {

    private int viviendaId;
    private String localidad;
    private BigDecimal precio;
    private BigDecimal valorCatastral;

    public ComparacionViviendaDto(int viviendaId, String localidad, BigDecimal precio, BigDecimal valorCatastral) {
        this.viviendaId = viviendaId;
        this.localidad = localidad;
        this.precio = precio;
        this.valorCatastral = valorCatastral;
    }

    public int getViviendaId() {
        return viviendaId;
    }

    public void setViviendaId(int viviendaId) {
        this.viviendaId = viviendaId;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public BigDecimal getValorCatastral() {
        return valorCatastral;
    }

    public void setValorCatastral(BigDecimal valorCatastral) {
        this.valorCatastral = valorCatastral;
    }

    @Override
    public String toString() {
        return "Vivienda ID: " + viviendaId
                + " | Localidad: " + localidad
                + " | Precio: " + precio
                + " | Valor catastral: " + valorCatastral;
    }
}
