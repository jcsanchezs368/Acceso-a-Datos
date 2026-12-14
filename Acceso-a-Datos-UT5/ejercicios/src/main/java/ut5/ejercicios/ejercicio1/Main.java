package ut5.ejercicios.ejercicio1;

import static com.mongodb.client.model.Filters.and;
import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Filters.exists;
import static com.mongodb.client.model.Filters.gt;
import static com.mongodb.client.model.Filters.gte;
import static com.mongodb.client.model.Filters.in;
import static com.mongodb.client.model.Filters.lt;
import static com.mongodb.client.model.Filters.mod;
import static com.mongodb.client.model.Filters.or;
import static com.mongodb.client.model.Filters.regex;
import static com.mongodb.client.model.Projections.elemMatch;
import static com.mongodb.client.model.Projections.exclude;
import static com.mongodb.client.model.Projections.excludeId;
import static com.mongodb.client.model.Projections.fields;
import static com.mongodb.client.model.Projections.include;
import static com.mongodb.client.model.Sorts.descending;
import static com.mongodb.client.model.Updates.addToSet;
import static com.mongodb.client.model.Updates.combine;
import static com.mongodb.client.model.Updates.inc;
import static com.mongodb.client.model.Updates.set;
import static com.mongodb.client.model.Updates.unset;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.bson.Document;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Projections;

import ut5.ejercicios.ejercicio1.dtos.ResumenDron;
import ut5.ejercicios.ejercicio1.modelos.Acreditacion;
import ut5.ejercicios.ejercicio1.modelos.Dron;
import ut5.ejercicios.ejercicio1.modelos.Especificaciones;
import ut5.ejercicios.ejercicio1.modelos.Mision;
import ut5.ejercicios.ejercicio1.modelos.Piloto;
import ut5.ejercicios.ejercicio1.modelos.Recorrido;

public class Main {
    public static void main(String[] args) {
        MongoClient conexion = crearConexion1("localhost", 27017);
        MongoDatabase db = conexion.getDatabase("ut5ejercicio1");

        db.runCommand(new Document("ping", 1));
        System.out.println("Conexión comprobada. Base de datos: " + db.getName());

        MongoCollection<Dron> drones = db.getCollection("drones", Dron.class);
        MongoCollection<Piloto> pilotos = db.getCollection("pilotos", Piloto.class);
        MongoCollection<Mision> misiones = db.getCollection("misiones", Mision.class);

        borrarColecciones2(drones, pilotos, misiones);

        insertarDocumentosIniciales3(drones, pilotos, misiones);

    }

    private static MongoClient crearConexion1(String direccion, int puerto) {
        return MongoClients.create("mongodb://" + direccion + ":" + puerto);
    }

    private static void borrarColecciones2(MongoCollection<Dron> drones, MongoCollection<Piloto> pilotos,
            MongoCollection<Mision> misiones) {
        drones.drop();
        pilotos.drop();
        misiones.drop();
        return;
    }

    private static void insertarDocumentosIniciales3(MongoCollection<Dron> drones, MongoCollection<Piloto> pilotos,
            MongoCollection<Mision> misiones) {
        Calendar calendario = Calendar.getInstance();

        List<Dron> dronesInsert = new ArrayList<>(List.of(
                new Dron(1, "Atlas X1", 90, 45, true,
                        new Especificaciones("AeroLab", 1.8, 0.8),
                        List.of("camara", "termico")),

                new Dron(2, "Brisa Mini", 15, 25, true,
                        new Especificaciones("SkyWorks", 0.6, 0.2),
                        List.of("camara")),

                new Dron(3, "Eco Scout", 50, 30, false,
                        null,
                        List.of("camara", "gps"))));

        calendario.set(2030, Calendar.JANUARY, 1);

        List<Piloto> pilotosInsert = new ArrayList<>(List.of(
                new Piloto(1, "Lucia Vega", "lucia@example.com", true,
                        new Acreditacion("A2", calendario.getTime()),
                        List.of("inspeccion", "fotografia")),

                new Piloto(2, "Hugo Marin", "hugo@example.com", true,
                        new Acreditacion("A1", calendario.getTime()),
                        List.of("fotografia"))));

        List<Mision> misionesInsert = new ArrayList<>(List.of(
                new Mision(
                        1,
                        "Inspeccion de paneles solares",
                        1,
                        1,
                        null,
                        "PENDIENTE",
                        List.of(
                                new Recorrido("Paneles norte", "industrial", 90, false),
                                new Recorrido("Paneles sur", "industrial", 50, false))),
                new Mision(
                        2,
                        "Inspeccion de costa",
                        3,
                        2,
                        null,
                        "CANCELADA",
                        List.of(
                                new Recorrido("Muelle", "industrial", 40, false),
                                new Recorrido("Acantilado", "costera", 100, false))),
                new Mision(
                        3,
                        "Cartografia de prueba",
                        2,
                        2,
                        null,
                        "CANCELADA",
                        List.of(
                                new Recorrido("Zona de prueba", "rural", 30, false)))));

        drones.insertMany(dronesInsert);
        pilotos.insertMany(pilotosInsert);
        misiones.insertMany(misionesInsert);
    }

    private List<ResumenDron> buscarDronesDisponibles4(MongoCollection<Dron> drones, int bateriaMinima) {
        return drones.find(
                eq("disponible", true),
                ResumenDron.class
        )
        .projection(
                fields(
                        include("modelo", "autonomia", "bateria"), excludeId()
                )
        ).into(new ArrayList<ResumenDron>());

    }
    private List<Dron> buscarDronesPorFabricanteYSensor5(MongoCollection<Dron> drones, String 
        fabricante, String sensor) {

                return drones.find(
                        and(
                                eq("especificaciones.fabricante", fabricante),
                                in("sensores", sensor)
                        )
                ).into(new ArrayList<Dron>());

        }

        private List<Piloto> buscarPilotosPorCategoriaYEspecialidad6(MongoCollection<Piloto> pilotos, 
                String categoria, String especialidad) {
        return pilotos.find(
                and(
                        eq("activo", true),
                        eq("acreditacion.categoria", categoria),
                        in("especialidades", especialidad)
                )
        ).into(new ArrayList<Piloto>());
        }

        private List<Mision> buscarMisionesPorNombre7(MongoCollection<Mision> misiones, String texto) {
                return misiones.find(
                        regex("misiones", ".*misiones.*$", "i")
                ).into(new ArrayList<Mision>());
        }

        private List<Mision> buscarMisionesPorPuntoRecorrido8(MongoCollection<Mision> misiones, String 
        zona, int altitudMinima){
                return misiones.find(
                        elemMatch(
                                "recorrido",
                                and(
                                        regex("nombre", ".*"+zona+".*", "i"),
                                        gte("altitudMetros", altitudMinima)

                                )
                        )
                ).into(new ArrayList<Mision>());
        }

        List<Dron> buscarDronesConBateriaBajaONoDisponibles9(MongoCollection<Dron> drones, int 
        bateriaMinima) {
                return drones.find(
                        or(
                                eq("disponible", false),
                                lt("bateria", bateriaMinima)
                        )
                ).into(new ArrayList<Dron>());
        }

        private List<Mision> buscarMisionesPorEstados10(MongoCollection<Mision> misiones, List<String> 
        estados){
                return misiones.find(in("estado", estados)).into(new ArrayList<Mision>());
        }

        private List<Dron> buscarDronesConEspecificaciones11(MongoCollection<Dron> drones){
                return drones.find(exists("especificaciones")).into(new ArrayList<Dron>());
        }

        private List<Dron> buscarDosDronesConMayorAutonomia12(MongoCollection<Dron> drones) {
                return drones
                .find()
                .sort(descending("autonomiaMinutos"))
                .limit(2)
                .into(new ArrayList<Dron>());
        }

        private long contarMisiones13(MongoCollection<Mision> misiones){
                return misiones.countDocuments();
        }

        private long contarMisionesPorEstado14(MongoCollection<Mision> misiones, String estado) {
                return misiones.countDocuments(eq("estado", estado));
        }

        private long descontarBateriaDron15(MongoCollection<Dron> drones, Integer idDron, int consumo) {
                if(consumo > 0){
                        consumo = -consumo;
                }
                return drones.updateOne(eq("_id", idDron), inc("bateria", consumo)).getModifiedCount();
        }

        private long anadirSensorDron16(MongoCollection<Dron> drones, Integer idDron, String sensor) {
                return drones.updateOne(eq("_id", idDron), addToSet("sensores", sensor)).getModifiedCount();
        }

        private long cambiarNombreEstadoMision17(MongoCollection<Mision> misiones, Integer idMision, 
                String nombre, String estado) {
                return misiones.updateOne(
                        eq("_id", idMision),
                        combine(
                                set("nombre", nombre),
                                set("estado", estado)
                        )
                ).getModifiedCount();
        }

        private long desactivarDronesConBateriaBaja18(MongoCollection<Dron> drones, int bateriaMinima) {
                return drones.updateMany(lt("bateria", bateriaMinima), set("disponible", false)).getModifiedCount();
        }

        private long quitarFabricanteDron19(MongoCollection<Dron> drones, Integer idDron) {
                return drones.updateOne(eq("_id", idDron), unset("especificaciones")).getModifiedCount();
        }

        private long anadirPuntoMision20(MongoCollection<Mision> misiones, PuntoRecorrido punto) {
                
        }

}


