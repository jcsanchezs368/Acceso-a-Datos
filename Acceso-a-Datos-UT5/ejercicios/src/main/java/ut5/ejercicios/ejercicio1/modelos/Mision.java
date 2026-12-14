package ut5.ejercicios.ejercicio1.modelos;

import java.util.Date;
import java.util.List;

import org.bson.codecs.pojo.annotations.BsonId;

public record Mision(@BsonId Integer id, String nombre, Integer dronId, 
    Integer pilotoId, Date fecha, String estado, List<Recorrido> recorrido) {
}


