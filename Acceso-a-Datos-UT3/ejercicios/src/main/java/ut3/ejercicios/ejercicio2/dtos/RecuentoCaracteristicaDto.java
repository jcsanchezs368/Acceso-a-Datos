package ut3.ejercicios.ejercicio2.dtos;

public class RecuentoCaracteristicaDto {

    private String nombre;
    private Long cantidadViviendas;

    public RecuentoCaracteristicaDto(String nombre, Long cantidadViviendas) {
        this.nombre = nombre;
        this.cantidadViviendas = cantidadViviendas;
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

    @Override
    public String toString() {
        return "Característica: " + nombre
                + " | Viviendas asociadas: " + cantidadViviendas;
    }
}
