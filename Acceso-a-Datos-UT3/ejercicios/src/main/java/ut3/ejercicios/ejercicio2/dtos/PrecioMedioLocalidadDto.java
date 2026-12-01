package ut3.ejercicios.ejercicio2.dtos;

public class PrecioMedioLocalidadDto {

    private String localidad;
    private Double precioMedio;

    public PrecioMedioLocalidadDto(String localidad, Double precioMedio) {
        this.localidad = localidad;
        this.precioMedio = precioMedio;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public Double getPrecioMedio() {
        return precioMedio;
    }

    public void setPrecioMedio(Double precioMedio) {
        this.precioMedio = precioMedio;
    }

    @Override
    public String toString() {
        return "Localidad: " + localidad
                + " | Precio medio: "
                + (precioMedio == null ? "Sin precios conocidos" : precioMedio + " €");
    }
}