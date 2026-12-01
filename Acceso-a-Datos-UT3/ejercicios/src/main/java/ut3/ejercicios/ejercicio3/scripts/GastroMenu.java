package ut3.ejercicios.ejercicio3.scripts;

import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import ut3.ejercicios.ejercicio3.dtos.ResumenRestauranteDto;
import ut3.ejercicios.ejercicio3.entidades.Restaurante;
import ut3.ejercicios.ejercicio3.entidades.Plato;
import ut3.ejercicios.ejercicio3.entidades.Ingrediente;
import ut3.ejercicios.ejercicio3.entidades.PasoReceta;

public class GastroMenu {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        EntityManagerFactory emf = null;

        try {
            emf = Persistence.createEntityManagerFactory("ejercicio3");
            String opcion;

            do {
                System.out.println("\nGASTRO MENÚ");
                System.out.println("1. Crear receta desde un CSV");
                System.out.println("2. Actualizar un plato");
                System.out.println("3. Consultar resumen de platos disponibles por restaurante");
                System.out.println("4. Borrar un paso y renumerar la receta");
                System.out.println("0. Salir");
                System.out.print("Opción: ");

                opcion = teclado.nextLine().trim();

                if (opcion.equals("0")) {
                    break;
                }

                EntityManager em = emf.createEntityManager();

                try {
                    switch (opcion) {
                        case "1":
                            crearReceta1(em, teclado);
                            break;
                        case "2":
                            actualizarPlato2(em, teclado);
                            break;
                        case "3":
                            consultarResumenPlatosDisponiblesPorRestaurante3(em, teclado);
                            break;
                        case "4":
                            borrarPasoYRenumerarReceta4(em, teclado);
                            break;
                        default:
                            System.out.println("Opción no válida.");
                    }
                } catch (RuntimeException e) {
                    System.out.println("No se pudo completar la operación: " + e.getMessage());
                }

                em.close();

            } while (!opcion.equals("0"));

        } catch (RuntimeException e) {
            System.out.println("No se pudo iniciar el gestor: " + e.getMessage());
        }

        if (emf != null && emf.isOpen()) {
            emf.close();
        }

        teclado.close();
    }

    public static void crearReceta1(EntityManager em, Scanner teclado) {

        System.out.print("Nombre del nuevo plato: ");
        String nombrePlato = teclado.nextLine().trim();

        System.out.print("Ruta del fichero CSV: ");
        String ruta = teclado.nextLine().trim();

        List<Restaurante> restaurantes = em.createQuery(
                "SELECT r FROM Restaurante r ORDER BY r.nombre ASC",
                Restaurante.class
        ).getResultList();

        if (restaurantes.isEmpty()) {
            System.out.println("No existen restaurantes registrados.");
            return;
        }

        System.out.println("\nRESTAURANTES DISPONIBLES");

        for (Restaurante r : restaurantes) {
            System.out.println(
                    "ID: " + r.getId()
                    + " | Nombre: " + r.getNombre()
                    + " | Localidad: " + r.getLocalidad()
            );
        }

        System.out.print("\nIntroduce el ID del restaurante: ");
        Integer idRestaurante = Integer.parseInt(teclado.nextLine().trim());

        Restaurante restaurante = em.find(Restaurante.class, idRestaurante);

        if (restaurante == null) {
            System.out.println("No existe ningún restaurante con ese identificador.");
            return;
        }

        em.getTransaction().begin();

        try {

            Plato plato = new Plato(
                    nombrePlato,
                    null,
                    null,
                    false,
                    restaurante
            );

            restaurante.getPlatos().add(plato);

            em.persist(plato);

            try (BufferedReader br = Files.newBufferedReader(
                    Path.of(ruta), StandardCharsets.UTF_8)) {

                String linea = br.readLine();

                while ((linea = br.readLine()) != null) {

                    String[] datos = linea.split(";", -1);

                    Integer numPaso = Integer.parseInt(datos[0].trim());

                    String nombreIngrediente = datos[1].trim();

                    Integer tiempoMinutos = datos[2].trim().isEmpty()
                            ? null
                            : Integer.parseInt(datos[2].trim());

                    String descripcion = datos[3].trim();

                    Ingrediente ingrediente = null;

                    if (!nombreIngrediente.isEmpty()) {
                        ingrediente = em.find(
                                Ingrediente.class,
                                nombreIngrediente
                        );
                    }

                    PasoReceta paso = new PasoReceta(
                            descripcion,
                            tiempoMinutos,
                            numPaso,
                            plato,
                            ingrediente
                    );

                    plato.getPasos().add(paso);

                    if (ingrediente != null) {
                        ingrediente.getPasos().add(paso);
                    }

                    em.persist(paso);
                }

            } catch (IOException e) {
                throw new RuntimeException("Error al leer el fichero CSV: " + e.getMessage(), e);
            }

            em.getTransaction().commit();

            System.out.println("Plato y receta creados correctamente.");

        } catch (RuntimeException e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;
        }
    }

    public static void actualizarPlato2(EntityManager em, Scanner teclado) {

        System.out.print("Introduce el ID del plato: ");
        Integer idPlato = Integer.parseInt(teclado.nextLine().trim());

        Plato plato = em.find(Plato.class, idPlato);

        if (plato == null) {
            System.out.println("No existe ningún plato con ese identificador.");
            return;
        }

        System.out.println("\nDATOS ACTUALES DEL PLATO");
        System.out.println("ID: " + plato.getId());
        System.out.println("Nombre: " + plato.getNombre());
        System.out.println("Precio: " + plato.getPrecio());
        System.out.println("Disponible: " + plato.getDisponible());
        System.out.println("Calorías: " + plato.getCalorias());

        System.out.print("\nNuevo nombre (Enter para conservar): ");
        String nombre = teclado.nextLine().trim();

        System.out.print("Nuevo precio (Enter para conservar): ");
        String precioTexto = teclado.nextLine().trim();

        System.out.print("Nueva disponibilidad (true/false, Enter para conservar): ");
        String disponibleTexto = teclado.nextLine().trim();

        System.out.print("Nuevas calorías (Enter para conservar): ");
        String caloriasTexto = teclado.nextLine().trim();

        em.getTransaction().begin();

        try {

            if (!nombre.isEmpty()) {
                plato.setNombre(nombre);
            }

            if (!precioTexto.isEmpty()) {
                plato.setPrecio(new BigDecimal(precioTexto));
            }

            if (!disponibleTexto.isEmpty()) {
                plato.setDisponible(Boolean.parseBoolean(disponibleTexto));
            }

            if (!caloriasTexto.isEmpty()) {
                plato.setCalorias(Integer.parseInt(caloriasTexto));
            }

            em.getTransaction().commit();

            System.out.println("Plato actualizado correctamente.");

        } catch (RuntimeException e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;
        }
    }

    public static void consultarResumenPlatosDisponiblesPorRestaurante3(
            EntityManager em, Scanner teclado) {

        List<ResumenRestauranteDto> resultados = em.createQuery(
                "SELECT new ut3.ejercicios.ejercicio3.dtos.ResumenRestauranteDto("
                + "r.id, "
                + "r.nombre, "
                + "COUNT(p), "
                + "AVG(p.precio)) "
                + "FROM Restaurante r "
                + "JOIN r.platos p "
                + "WHERE p.disponible = true "
                + "GROUP BY r.id, r.nombre "
                + "ORDER BY COUNT(p) DESC, r.nombre ASC",
                ResumenRestauranteDto.class
        ).getResultList();

        if (resultados.isEmpty()) {
            System.out.println("No hay restaurantes con platos disponibles.");
            return;
        }

        System.out.println("\nRESUMEN DE PLATOS DISPONIBLES");

        for (ResumenRestauranteDto dto : resultados) {

            System.out.println("----------------------------------");
            System.out.println("ID restaurante: " + dto.getId());
            System.out.println("Nombre: " + dto.getNombre());
            System.out.println("Cantidad de platos: " + dto.getCantidadPlatos());
            System.out.println("Precio medio: " + dto.getPrecioMedio());
        }

        System.out.println("----------------------------------");
    }

    public static void borrarPasoYRenumerarReceta4(EntityManager em, Scanner teclado) {

        System.out.print("Introduce el ID del plato: ");
        Integer idPlato = Integer.parseInt(teclado.nextLine().trim());

        Plato plato = em.find(Plato.class, idPlato);

        if (plato == null) {
            System.out.println("No existe ningún plato con ese identificador.");
            return;
        }

        List<PasoReceta> pasos = em.createQuery(
                "SELECT p FROM PasoReceta p "
                + "WHERE p.plato.id = :idPlato "
                + "ORDER BY p.numPaso ASC",
                PasoReceta.class
        ).setParameter("idPlato", idPlato).getResultList();

        if (pasos.isEmpty()) {
            System.out.println("Este plato no tiene pasos de receta.");
            return;
        }

        System.out.println("\nPASOS DE LA RECETA");

        for (PasoReceta paso : pasos) {
            System.out.println(
                    "Paso " + paso.getNumPaso()
                    + ": " + paso.getDescripcion()
            );
        }

        System.out.print("\nIntroduce el número del paso que deseas borrar: ");
        Integer numeroPaso = Integer.parseInt(teclado.nextLine().trim());

        PasoReceta pasoEliminar = null;

        for (PasoReceta paso : pasos) {
            if (paso.getNumPaso().equals(numeroPaso)) {
                pasoEliminar = paso;
                break;
            }
        }

        if (pasoEliminar == null) {
            System.out.println("No existe ese número de paso.");
            return;
        }

        em.getTransaction().begin();

        try {

            if (pasoEliminar.getIngrediente() != null) {
                pasoEliminar.getIngrediente().getPasos().remove(pasoEliminar);
            }

            plato.getPasos().remove(pasoEliminar);

            em.remove(pasoEliminar);

            em.flush();

            int numero = 1;

            for (PasoReceta paso : pasos) {

                if (paso != pasoEliminar) {
                    paso.setNumPaso(-numero);
                    numero++;
                }
            }

            em.flush();

            numero = 1;

            for (PasoReceta paso : pasos) {

                if (paso != pasoEliminar) {
                    paso.setNumPaso(numero);
                    numero++;
                }
            }

            em.getTransaction().commit();

            System.out.println("Paso eliminado y receta renumerada correctamente.");

        } catch (RuntimeException e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;
        }
    }
}