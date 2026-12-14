package ut5.ejercicios.ejercicio1.modelos;

import java.util.List;

import org.bson.codecs.pojo.annotations.BsonId;

public record Piloto(@BsonId Integer id, String nombre, String email, Boolean activo,
    Acreditacion acreditacion, List<String> especializades) {
}
