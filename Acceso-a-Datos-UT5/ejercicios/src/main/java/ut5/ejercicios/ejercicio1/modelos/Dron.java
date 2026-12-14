package ut5.ejercicios.ejercicio1.modelos;

import java.util.List;

import org.bson.codecs.pojo.annotations.BsonId;

public record Dron(@BsonId Integer id, String modelo, Integer bateria, Integer autonomiaMinutos,
    Boolean disponible, Especificaciones especificaciones, List<String> sensores) {
}

