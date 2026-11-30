package redblack;

import java.util.Scanner;
import javax.swing.SwingUtilities;

/**
 * Permite operar un árbol Red-Black desde la consola y visualizar sus cambios
 * mediante una ventana Swing.
 */
public class RedBlackConsoleDemo {

    /**
     * Ejecuta el módulo de forma independiente.
     *
     * @param args argumentos de línea de comandos
     * @throws Exception si falla una operación de Swing
     */
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        RedBlackTree arbol = new RedBlackTree();

        run(scanner, arbol);
    }

    /**
     * Ejecuta el módulo Red-Black utilizando el Scanner y el árbol
     * proporcionados por el programa principal.
     *
     * El método no cierra el Scanner recibido.
     *
     * @param scanner entrada compartida con el menú principal
     * @param arbol árbol Red-Black que se utilizará
     * @throws Exception si falla una operación de Swing
     */
    public static void run(
            Scanner scanner,
            RedBlackTree arbol) throws Exception {

        RedBlackVisualizer[] ventana
                = new RedBlackVisualizer[1];

        SwingUtilities.invokeAndWait(() -> {
            ventana[0] = new RedBlackVisualizer(arbol);
            ventana[0].setVisible(true);
        });

        System.out.println("\n=== ÁRBOL RED-BLACK ===");
        System.out.println("Comandos disponibles:");
        System.out.println("  insert N  - Insertar clave");
        System.out.println("  delete N  - Eliminar clave");
        System.out.println("  volver    - Regresar al menú");

        try {
            while (true) {

                // Si la ventana fue cerrada, termina el módulo.
                if (!ventana[0].isDisplayable()) {
                    break;
                }

                System.out.print("\nRed-Black> ");

                if (!scanner.hasNextLine()) {
                    break;
                }

                String entrada = scanner.nextLine().trim();

                if (entrada.equalsIgnoreCase("volver")
                        || entrada.equalsIgnoreCase("salir")) {
                    break;
                }

                // La ventana pudo cerrarse mientras se
                // esperaba una entrada de la consola.
                if (!ventana[0].isDisplayable()) {
                    break;
                }

                String[] partes = entrada.split("\\s+");

                if (partes.length != 2) {
                    System.out.println("Comando inválido.");
                    continue;
                }

                String comando = partes[0];

                if (!comando.equalsIgnoreCase("insert")
                        && !comando.equalsIgnoreCase("delete")) {

                    System.out.println("Comando inválido.");
                    continue;
                }

                int clave;

                try {
                    clave = Integer.parseInt(partes[1]);

                } catch (NumberFormatException e) {
                    System.out.println(
                            "Introduce un número entero válido."
                    );
                    continue;
                }

                boolean eliminar
                        = comando.equalsIgnoreCase("delete");

                SwingUtilities.invokeAndWait(() -> {

                    boolean resultado;

                    if (eliminar) {
                        resultado = arbol.delete(clave);
                    } else {
                        resultado = arbol.insert(clave);
                    }

                    String mensaje;

                    if (eliminar) {
                        mensaje = resultado
                                ? "Eliminado: " + clave
                                : "No existe la clave: " + clave;
                    } else {
                        mensaje = resultado
                                ? "Insertado: " + clave
                                : "Clave duplicada: " + clave;
                    }

                    ventana[0].refresh(mensaje);
                    System.out.println(mensaje);
                });
            }

        } finally {
            // Cierra únicamente la ventana de este módulo.
            SwingUtilities.invokeAndWait(() -> {
                ventana[0].dispose();
            });
        }

        // Regresa al método que llamó a run().
    }
}
