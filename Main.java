import java.util.ArrayList;
import java.util.Scanner;

/**
 * =============================================================================
 * TALLER POO - PLANTILLA BASE
 * Sistema de Biblioteca por Consola
 * =============================================================================
 *
 * CÓMO LEER OPCIONES POR NÚMERO:
 *   Scanner scanner = new Scanner(System.in);
 *   int opcion = scanner.nextInt();   // Lee el número que el usuario escribe
 *   scanner.nextLine();               // Limpia el Enter pendiente (importante!)
 *
 * CÓMO IMPRIMIR EN CONSOLA:
 *   System.out.println("Mensaje");           // Imprime y salta línea
 *   System.out.print("Sin salto");           // Imprime sin saltar
 *   System.out.printf("%d - %s%n", n, s);    // Formato (como en C)
 * =============================================================================
 */
public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static ArrayList<MaterialBibliografico> materiales = new ArrayList<>();

    public static void main(String[] args) {
        // Datos de prueba (opcional - pueden eliminarse para probar agregar desde cero)
        materiales.add(new Libro(1, "Cien años de soledad", 471, "Gabriel García Márquez"));
        materiales.add(new Revista(2, "National Geographic", "mensual", 145));
        materiales.add(new Pelicula(3, "El laberinto del fauno", 118, "Guillermo del Toro"));

        int opcion;
        do {
            mostrarMenu();
            opcion = leerOpcion();
            scanner.nextLine(); // Limpiar buffer después de nextInt()

            switch (opcion) {
                case 1:
                    agregarMaterial();
                    break;
                case 2:
                    listarMateriales();
                    break;
                case 3:
                    simularPrestamo();
                    break;
                case 4:
                    System.out.println("¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 4);

        scanner.close();
    }

    /**
     * Muestra el menú principal en consola.
     */
    private static void mostrarMenu() {
        System.out.println("\n=== BIBLIOTECA - MENÚ PRINCIPAL ===");
        System.out.println("1. Agregar material");
        System.out.println("2. Listar materiales");
        System.out.println("3. Simular préstamo (calcular multa por retraso)");
        System.out.println("4. Salir");
        System.out.print("\nSeleccione una opción (1-4): ");
    }

    /**
     * Lee un número ingresado por el usuario.
     */
    private static int leerOpcion() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            return -1;
        }
    }

    /**
     * Submenú para agregar Libro, Revista o Película.
     */
    private static void agregarMaterial() {
        System.out.println("\n--- Agregar material ---");
        System.out.println("1. Libro");
        System.out.println("2. Revista");
        System.out.println("3. Película");
        System.out.print("Tipo (1-3): ");
        int tipo = leerOpcion();
        scanner.nextLine();

        System.out.print("Código: ");
        int codigo = leerOpcion();
        scanner.nextLine();
        System.out.print("Título: ");
        String titulo = scanner.nextLine();

        try {
            if (tipo == 1) {
                System.out.print("Autor: ");
                String autor = scanner.nextLine();
                System.out.print("Número de páginas: ");
                int paginas = scanner.nextInt();
                scanner.nextLine();
                materiales.add(new Libro(codigo, titulo, paginas, autor));
                System.out.println("Libro agregado.");
            } else if (tipo == 2) {
                System.out.print("Periodicidad (ej: mensual): ");
                String periodicidad = scanner.nextLine();
                System.out.print("Número de edición: ");
                int edicion = scanner.nextInt();
                scanner.nextLine();
                materiales.add(new Revista(codigo, titulo, periodicidad, edicion));
                System.out.println("Revista agregada.");
            } else if (tipo == 3) {
                System.out.print("Director: ");
                String director = scanner.nextLine();
                System.out.print("Duración (minutos): ");
                int duracion = scanner.nextInt();
                scanner.nextLine();
                materiales.add(new Pelicula(codigo, titulo, duracion, director));
                System.out.println("Película agregada.");
            } else {
                System.out.println("Tipo inválido.");
            }
        } catch (Exception e) {
            System.out.println("Error al leer datos. Intente de nuevo.");
        }
    }

    /**
     * Recorre la lista e imprime cada material.
     * POLIMORFISMO: se llama mostrarInformacion() sin saber el tipo concreto.
     */
    private static void listarMateriales() {
        System.out.println("\n--- Materiales en biblioteca ---");
        if (materiales.isEmpty()) {
            System.out.println("No hay materiales registrados.");
            return;
        }
        int i = 1;
        for (MaterialBibliografico m : materiales) {
            System.out.println(i + ". " + m.mostrarInformacion());
            i++;
        }
    }

    /**
     * Permite elegir un material y simular días de retraso para calcular la multa.
     * POLIMORFISMO: calcularMulta() se comporta distinto según Libro, Revista o Película.
     */
    private static void simularPrestamo() {
        if (materiales.isEmpty()) {
            System.out.println("No hay materiales. Agregue primero.");
            return;
        }
        listarMateriales();
        System.out.print("Seleccione número de material: ");
        int idx = leerOpcion();
        scanner.nextLine();
        if (idx < 1 || idx > materiales.size()) {
            System.out.println("Número inválido.");
            return;
        }
        System.out.print("Días de retraso: ");
        int dias = leerOpcion();
        scanner.nextLine();
        if (dias < 0) {
            System.out.println("Días no pueden ser negativos.");
            return;
        }

        MaterialBibliografico m = materiales.get(idx - 1);
        double multa = m.calcularMulta(dias);
        System.out.printf("Multa por %d días de retraso: $%.0f pesos%n", dias, multa);
    }
}
