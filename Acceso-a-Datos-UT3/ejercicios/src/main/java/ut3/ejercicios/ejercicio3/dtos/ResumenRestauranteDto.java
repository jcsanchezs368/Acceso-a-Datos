package ut3.ejercicios.ejercicio3.dtos;

public class ResumenRestauranteDto {

    private Integer id;
    private String nombre;
    private Long cantidadPlatos;
    private Double precioMedio;

    public ResumenRestauranteDto(Integer id, String nombre,
                                 Long cantidadPlatos, Double precioMedio) {
        this.id = id;
        this.nombre = nombre;
        this.cantidadPlatos = cantidadPlatos;
        this.precioMedio = precioMedio;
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

    public Long getCantidadPlatos() {
        return cantidadPlatos;
    }

    public void setCantidadPlatos(Long cantidadPlatos) {
        this.cantidadPlatos = cantidadPlatos;
    }

    public Double getPrecioMedio() {
        return precioMedio;
    }

    public void setPrecioMedio(Double precioMedio) {
        this.precioMedio = precioMedio;
    }
}