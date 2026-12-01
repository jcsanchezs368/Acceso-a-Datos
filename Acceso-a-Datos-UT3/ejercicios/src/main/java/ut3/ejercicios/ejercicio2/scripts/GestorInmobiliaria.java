package ut3.ejercicios.ejercicio2.scripts;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import ut3.ejercicios.ejercicio2.entidades.Propietario;
import ut3.ejercicios.ejercicio2.entidades.Vivienda;
import ut3.ejercicios.ejercicio2.entidades.Caracteristica;

import ut3.ejercicios.ejercicio2.dtos.ComparacionViviendaDto;
import ut3.ejercicios.ejercicio2.dtos.PrecioMedioLocalidadDto;
import ut3.ejercicios.ejercicio2.dtos.RecuentoLocalidadDto;
import ut3.ejercicios.ejercicio2.dtos.ResumenPropietarioDto;
import ut3.ejercicios.ejercicio2.dtos.RecuentoCaracteristicaDto;

public class GestorInmobiliaria {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("ejercicio2")) {

            int opcion;

            do {
                System.out.println("1. Buscar propietarios por nombre");
                System.out.println("2. Buscar viviendas disponibles");
                System.out.println("3. Consultar viviendas de un propietario");
                System.out.println("4. Consultar viviendas sin ficha catastral");
                System.out.println("5. Consultar propietarios sin viviendas");
                System.out.println("6. Comparar precio y valor catastral");
                System.out.println("7. Top 5 viviendas más baratas por metro cuadrado");
                System.out.println("8. Consultar precio medio por localidad");
                System.out.println("9. Consultar localidades con un mínimo de viviendas disponibles");
                System.out.println("10. Consultar resumen por propietario");
                System.out.println("11. Consultar viviendas sin características");
                System.out.println("12. Consultar características de una vivienda");
                System.out.println("13. Buscar viviendas por característica y localidad");
                System.out.println("14. Consultar propietarios con viviendas con piscina");
                System.out.println("15. Contar viviendas por característica");
                System.out.println("16. Consultar viviendas con garaje o terraza");
                System.out.println("0. Salir");

                System.out.print("\nSelecciona una opción: ");
                opcion = Integer.parseInt(teclado.nextLine());

                switch (opcion) {

                    case 1: {
                        System.out.print("Introduce el nombre del propietario: ");
                        String texto = teclado.nextLine();

                        List<Propietario> resultados = consultarPropietariosPorNombre1(emf, texto);

                        if (resultados.isEmpty()) {
                            System.out.println("No se han encontrado propietarios.");
                        } else {
                            for (Propietario propietario : resultados) {
                                System.out.println("ID: " + propietario.getId()
                                        + " | NIF: " + propietario.getNif()
                                        + " | Nombre: " + propietario.getNombre());
                            }
                        }
                        break;
                    }

                    case 2: {
                        System.out.print("Introduce el precio máximo: ");
                        BigDecimal precioMaximo = new BigDecimal(teclado.nextLine());

                        System.out.print("Introduce la superficie mínima: ");
                        BigDecimal superficieMinima = new BigDecimal(teclado.nextLine());

                        List<Vivienda> resultados = consultarViviendasDisponibles2(
                                emf, precioMaximo, superficieMinima);

                        if (resultados.isEmpty()) {
                            System.out.println("No se han encontrado viviendas.");
                        } else {
                            for (Vivienda vivienda : resultados) {
                                System.out.println("ID: " + vivienda.getId()
                                        + " | Localidad: " + vivienda.getLocalidad()
                                        + " | Precio: " + vivienda.getPrecio()
                                        + " | Superficie: " + vivienda.getSuperficie());
                            }
                        }
                        break;
                    }

                    case 3: {
                        System.out.print("Introduce el NIF del propietario: ");
                        String nif = teclado.nextLine();

                        List<Vivienda> resultados = consultarViviendasPorNifPropietario3(emf, nif);

                        if (resultados.isEmpty()) {
                            System.out.println("No se han encontrado viviendas para ese propietario.");
                        } else {
                            for (Vivienda vivienda : resultados) {
                                System.out.println("ID: " + vivienda.getId()
                                        + " | Localidad: " + vivienda.getLocalidad()
                                        + " | Precio: " + vivienda.getPrecio());
                            }
                        }
                        break;
                    }

                    case 4: {
                        List<Vivienda> resultados = consultarViviendasSinFichaCatastral4(emf);

                        if (resultados.isEmpty()) {
                            System.out.println("No se han encontrado viviendas sin ficha catastral.");
                        } else {
                            for (Vivienda vivienda : resultados) {
                                System.out.println("ID: " + vivienda.getId()
                                        + " | Localidad: " + vivienda.getLocalidad());
                            }
                        }
                        break;
                    }

                    case 5: {
                        List<Propietario> resultados = consultarPropietariosSinViviendas5(emf);

                        if (resultados.isEmpty()) {
                            System.out.println("No se han encontrado propietarios sin viviendas.");
                        } else {
                            for (Propietario propietario : resultados) {
                                System.out.println("ID: " + propietario.getId()
                                        + " | Nombre: " + propietario.getNombre()
                                        + " | NIF: " + propietario.getNif());
                            }
                        }
                        break;
                    }

                    case 6: {
                        List<ComparacionViviendaDto> resultados = consultarViviendasConPrecioSuperiorAlValorCatastral6(
                                emf);

                        if (resultados.isEmpty()) {
                            System.out.println("No se han encontrado viviendas que cumplan la condición.");
                        } else {
                            for (ComparacionViviendaDto resultado : resultados) {
                                System.out.println(resultado);
                            }
                        }
                        break;
                    }

                    case 7: {
                        System.out.print("Introduce la localidad: ");
                        String localidad = teclado.nextLine();

                        List<Vivienda> resultados = consultarTop5ViviendasMasBaratasPorMetroCuadrado7(
                                emf, localidad);

                        if (resultados.isEmpty()) {
                            System.out.println("No se han encontrado viviendas en esa localidad.");
                        } else {
                            for (Vivienda vivienda : resultados) {
                                System.out.println("ID: " + vivienda.getId()
                                        + " | Localidad: " + vivienda.getLocalidad()
                                        + " | Precio: " + vivienda.getPrecio()
                                        + " | Superficie: " + vivienda.getSuperficie());
                            }
                        }
                        break;
                    }

                    case 8: {
                        List<PrecioMedioLocalidadDto> resultados = consultarPrecioMedioPorLocalidad8(emf);

                        if (resultados.isEmpty()) {
                            System.out.println("No se han encontrado localidades con viviendas disponibles.");
                        } else {
                            for (PrecioMedioLocalidadDto resultado : resultados) {
                                System.out.println(resultado);
                            }
                        }
                        break;
                    }

                    case 9: {
                        System.out.print("Introduce el mínimo de viviendas disponibles: ");
                        long minimo = Long.parseLong(teclado.nextLine());

                        List<RecuentoLocalidadDto> resultados = consultarLocalidadesConMinimoViviendasDisponibles9(emf,
                                minimo);

                        if (resultados.isEmpty()) {
                            System.out.println("No se han encontrado localidades que cumplan el mínimo.");
                        } else {
                            for (RecuentoLocalidadDto resultado : resultados) {
                                System.out.println(resultado);
                            }
                        }
                        break;
                    }

                    case 10: {
                        List<ResumenPropietarioDto> resultados = consultarResumenViviendasPorPropietario10(emf);

                        if (resultados.isEmpty()) {
                            System.out.println("No se han encontrado propietarios.");
                        } else {
                            for (ResumenPropietarioDto resultado : resultados) {
                                System.out.println(resultado);
                            }
                        }
                        break;
                    }

                    case 11: {
                        List<Vivienda> resultados = consultarViviendasSinCaracteristicas11(emf);

                        if (resultados.isEmpty()) {
                            System.out.println("No se han encontrado viviendas sin características.");
                        } else {
                            for (Vivienda vivienda : resultados) {
                                System.out.println("ID: " + vivienda.getId()
                                        + " | Localidad: " + vivienda.getLocalidad());
                            }
                        }
                        break;
                    }

                    case 12: {
                        System.out.print("Introduce el identificador de la vivienda: ");
                        Integer viviendaId = Integer.valueOf(teclado.nextLine());

                        List<Caracteristica> resultados = consultarCaracteristicasDeVivienda12(
                                emf, viviendaId);

                        if (resultados.isEmpty()) {
                            System.out.println("La vivienda no existe o no tiene características.");
                        } else {
                            for (Caracteristica caracteristica : resultados) {
                                System.out.println("ID: " + caracteristica.getId()
                                        + " | Nombre: " + caracteristica.getNombre());
                            }
                        }
                        break;
                    }

                    case 13: {
                        System.out.print("Introduce la característica: ");
                        String caracteristica = teclado.nextLine();

                        System.out.print("Introduce la localidad: ");
                        String localidad = teclado.nextLine();

                        List<Vivienda> resultados = consultarViviendasPorCaracteristicaYLocalidad13(
                                emf, caracteristica, localidad);

                        if (resultados.isEmpty()) {
                            System.out.println("No se han encontrado viviendas con esa característica y localidad.");
                        } else {
                            for (Vivienda vivienda : resultados) {
                                System.out.println("ID: " + vivienda.getId()
                                        + " | Localidad: " + vivienda.getLocalidad()
                                        + " | Precio: " + vivienda.getPrecio());
                            }
                        }
                        break;
                    }

                    case 14: {
                        List<Propietario> resultados = consultarPropietariosConViviendasConPiscina14(emf);

                        if (resultados.isEmpty()) {
                            System.out.println("No se han encontrado propietarios con viviendas que tengan piscina.");
                        } else {
                            for (Propietario propietario : resultados) {
                                System.out.println("ID: " + propietario.getId()
                                        + " | Nombre: " + propietario.getNombre()
                                        + " | NIF: " + propietario.getNif());
                            }
                        }
                        break;
                    }

                    case 15: {
                        List<RecuentoCaracteristicaDto> resultados = consultarNumeroViviendasPorCaracteristica15(emf);

                        if (resultados.isEmpty()) {
                            System.out.println("No se han encontrado características.");
                        } else {
                            for (RecuentoCaracteristicaDto resultado : resultados) {
                                System.out.println(resultado);
                            }
                        }
                        break;
                    }

                    case 16: {
                        List<Vivienda> resultados = consultarViviendasConGarajeOTerraza16(emf);

                        if (resultados.isEmpty()) {
                            System.out.println("No se han encontrado viviendas con garaje o terraza.");
                        } else {
                            for (Vivienda vivienda : resultados) {
                                System.out.println("ID: " + vivienda.getId()
                                        + " | Localidad: " + vivienda.getLocalidad());
                            }
                        }
                        break;
                    }

                    case 0: {
                        System.out.println("Saliendo del programa...");
                        break;
                    }

                    default: {
                        System.out.println("Opción no válida.");
                        break;
                    }
                }

            } while (opcion != 0);

        } catch (Exception e) {
            e.printStackTrace();
        }

        teclado.close();
    }

    public static List<Propietario> consultarPropietariosPorNombre1(
            EntityManagerFactory emf, String texto) {

        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                    "SELECT p FROM Propietario p "
                            + "WHERE LOWER(p.nombre) LIKE :texto "
                            + "ORDER BY p.nombre ASC, p.id ASC",
                    Propietario.class)
                    .setParameter("texto", "%" + texto.toLowerCase() + "%")
                    .getResultList();
        }
    }

    public static List<Vivienda> consultarViviendasDisponibles2(
            EntityManagerFactory emf,
            BigDecimal precioMaximo,
            BigDecimal superficieMinima) {

        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                    "SELECT v FROM Vivienda v "
                            + "WHERE v.disponible = TRUE "
                            + "AND v.precio IS NOT NULL "
                            + "AND v.precio <= :precioMaximo "
                            + "AND v.superficie >= :superficieMinima "
                            + "ORDER BY v.precio ASC, v.id ASC",
                    Vivienda.class)
                    .setParameter("precioMaximo", precioMaximo)
                    .setParameter("superficieMinima", superficieMinima)
                    .getResultList();
        }
    }

    public static List<Vivienda> consultarViviendasPorNifPropietario3(
            EntityManagerFactory emf, String nif) {

        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                    "SELECT v FROM Vivienda v "
                            + "JOIN v.propietario p "
                            + "WHERE p.nif = :nif "
                            + "ORDER BY v.localidad ASC, v.id ASC",
                    Vivienda.class)
                    .setParameter("nif", nif)
                    .getResultList();
        }
    }

    public static List<Vivienda> consultarViviendasSinFichaCatastral4(
            EntityManagerFactory emf) {

        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                    "SELECT v FROM Vivienda v "
                            + "WHERE v.fichasCatastrales IS EMPTY "
                            + "ORDER BY v.localidad ASC, v.id ASC",
                    Vivienda.class)
                    .getResultList();
        }
    }

    public static List<Propietario> consultarPropietariosSinViviendas5(
            EntityManagerFactory emf) {

        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                    "SELECT p FROM Propietario p "
                            + "WHERE p.viviendas IS EMPTY "
                            + "ORDER BY p.nombre ASC, p.id ASC",
                    Propietario.class)
                    .getResultList();
        }
    }

    public static List<ComparacionViviendaDto> consultarViviendasConPrecioSuperiorAlValorCatastral6(
            EntityManagerFactory emf) {

        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                    "SELECT NEW ut3.ejercicios.ejercicio2.dtos.ComparacionViviendaDto("
                            + "v.id, v.localidad, v.precio, f.valorCatastral) "
                            + "FROM Vivienda v "
                            + "JOIN v.fichasCatastrales f "
                            + "WHERE v.precio IS NOT NULL "
                            + "AND v.precio > f.valorCatastral "
                            + "ORDER BY v.precio DESC, v.id ASC",
                    ComparacionViviendaDto.class)
                    .getResultList();
        }
    }

    public static List<Vivienda> consultarTop5ViviendasMasBaratasPorMetroCuadrado7(
            EntityManagerFactory emf, String localidad) {

        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                    "SELECT v FROM Vivienda v "
                            + "WHERE LOWER(v.localidad) = :localidad "
                            + "AND v.disponible = TRUE "
                            + "AND v.precio IS NOT NULL "
                            + "ORDER BY (v.precio / v.superficie) ASC, v.id ASC",
                    Vivienda.class)
                    .setParameter("localidad", localidad.toLowerCase())
                    .setMaxResults(5)
                    .getResultList();
        }
    }

    public static List<PrecioMedioLocalidadDto> consultarPrecioMedioPorLocalidad8(
            EntityManagerFactory emf) {

        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                    "SELECT NEW ut3.ejercicios.ejercicio2.dtos.PrecioMedioLocalidadDto("
                            + "v.localidad, AVG(v.precio)) "
                            + "FROM Vivienda v "
                            + "WHERE v.disponible = TRUE "
                            + "GROUP BY v.localidad "
                            + "ORDER BY v.localidad ASC",
                    PrecioMedioLocalidadDto.class)
                    .getResultList();
        }
    }

    public static List<RecuentoLocalidadDto> consultarLocalidadesConMinimoViviendasDisponibles9(
            EntityManagerFactory emf, long minimo) {

        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                    "SELECT NEW ut3.ejercicios.ejercicio2.dtos.RecuentoLocalidadDto("
                            + "v.localidad, COUNT(v)) "
                            + "FROM Vivienda v "
                            + "WHERE v.disponible = TRUE "
                            + "GROUP BY v.localidad "
                            + "HAVING COUNT(v) >= :minimo "
                            + "ORDER BY COUNT(v) DESC, v.localidad ASC",
                    RecuentoLocalidadDto.class)
                    .setParameter("minimo", minimo)
                    .getResultList();
        }
    }

    public static List<ResumenPropietarioDto> consultarResumenViviendasPorPropietario10(
            EntityManagerFactory emf) {

        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                    "SELECT NEW ut3.ejercicios.ejercicio2.dtos.ResumenPropietarioDto("
                            + "p.id, p.nombre, COUNT(v), COALESCE(SUM(v.superficie), :cero)) "
                            + "FROM Propietario p "
                            + "LEFT JOIN p.viviendas v "
                            + "GROUP BY p.id, p.nombre "
                            + "ORDER BY p.nombre ASC, p.id ASC",
                    ResumenPropietarioDto.class)
                    .setParameter("cero", BigDecimal.ZERO)
                    .getResultList();
        }
    }

    public static List<Vivienda> consultarViviendasSinCaracteristicas11(
            EntityManagerFactory emf) {

        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                    "SELECT v FROM Vivienda v "
                            + "WHERE v.caracteristicas IS EMPTY "
                            + "ORDER BY v.localidad ASC, v.id ASC",
                    Vivienda.class)
                    .getResultList();
        }
    }

    public static List<Caracteristica> consultarCaracteristicasDeVivienda12(
            EntityManagerFactory emf, Integer viviendaId) {

        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                    "SELECT c FROM Vivienda v "
                            + "JOIN v.caracteristicas c "
                            + "WHERE v.id = :viviendaId "
                            + "ORDER BY c.nombre ASC",
                    Caracteristica.class)
                    .setParameter("viviendaId", viviendaId)
                    .getResultList();
        }
    }

    public static List<Vivienda> consultarViviendasPorCaracteristicaYLocalidad13(
            EntityManagerFactory emf, String caracteristica, String localidad) {

        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                    "SELECT v FROM Vivienda v "
                            + "JOIN v.caracteristicas c "
                            + "WHERE v.disponible = TRUE "
                            + "AND LOWER(v.localidad) = :localidad "
                            + "AND LOWER(c.nombre) = :caracteristica "
                            + "ORDER BY CASE WHEN v.precio IS NULL THEN 1 ELSE 0 END ASC, "
                            + "v.precio ASC, v.id ASC",
                    Vivienda.class)
                    .setParameter("localidad", localidad.toLowerCase())
                    .setParameter("caracteristica", caracteristica.toLowerCase())
                    .getResultList();
        }
    }

    public static List<Propietario> consultarPropietariosConViviendasConPiscina14(
            EntityManagerFactory emf) {

        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                    "SELECT DISTINCT p FROM Propietario p "
                            + "JOIN p.viviendas v "
                            + "JOIN v.caracteristicas c "
                            + "WHERE LOWER(c.nombre) = 'piscina' "
                            + "ORDER BY p.nombre ASC, p.id ASC",
                    Propietario.class)
                    .getResultList();
        }
    }

    public static List<RecuentoCaracteristicaDto> consultarNumeroViviendasPorCaracteristica15(
            EntityManagerFactory emf) {

        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                    "SELECT NEW ut3.ejercicios.ejercicio2.dtos.RecuentoCaracteristicaDto("
                            + "c.nombre, COUNT(v)) "
                            + "FROM Caracteristica c "
                            + "LEFT JOIN c.viviendas v "
                            + "GROUP BY c.id, c.nombre "
                            + "ORDER BY COUNT(v) DESC, c.nombre ASC",
                    RecuentoCaracteristicaDto.class)
                    .getResultList();
        }
    }

    public static List<Vivienda> consultarViviendasConGarajeOTerraza16(
            EntityManagerFactory emf) {

        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                    "SELECT DISTINCT v FROM Vivienda v "
                            + "JOIN v.caracteristicas c "
                            + "WHERE LOWER(c.nombre) IN ('garaje', 'terraza') "
                            + "ORDER BY v.localidad ASC, v.id ASC",
                    Vivienda.class)
                    .getResultList();
        }
    }
}
