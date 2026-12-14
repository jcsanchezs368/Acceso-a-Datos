package ut5.ejercicios.ejercicio1.dtos;

public class ResumenDron {
    private String modelo;
    private Integer bateria;
    private Integer autonomía;

    public ResumenDron(String modelo, Integer bateria, Integer autonomia) {
        this.modelo = modelo;
        this.bateria = bateria;
        this.autonomía = autonomia;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Integer getBateria() {
        return bateria;
    }

    public void setBateria(Integer bateria) {
        this.bateria = bateria;
    }

    public Integer getAutonomía() {
        return autonomía;
    }

    public void setAutonomía(Integer autonomía) {
        this.autonomía = autonomía;
    }

    
}
