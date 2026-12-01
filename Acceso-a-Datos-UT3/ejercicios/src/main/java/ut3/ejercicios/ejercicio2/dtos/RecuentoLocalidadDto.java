package ut3.ejercicios.ejercicio2.dtos;

public class RecuentoLocalidadDto {

    private String localidad;
    private Long cantidad;

    public RecuentoLocalidadDto(String localidad, Long cantidad) {
        this.localidad = localidad;
        this.cantidad = cantidad;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public Long getCantidad() {
        return cantidad;
    }

    public void setCantidad(Long cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "Localidad: " + localidad + " | Viviendas disponibles: " + cantidad;
    }
}
