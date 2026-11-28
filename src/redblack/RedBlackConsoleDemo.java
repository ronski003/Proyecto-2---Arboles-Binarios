
package redblack;

import java.util.Scanner;
import javax.swing.SwingUtilities;

/**
 * Demostración interactiva de un árbol Red-Black.
 *
 * Permite insertar claves desde la consola y
 * observar su representación gráfica mediante Swing.
 */
public class RedBlackConsoleDemo {

    /**
     * Inicia la demostración interactiva.
     *
     * @param args argumentos de línea de comandos
     * @throws Exception si falla la inicialización
     *         o actualización de la interfaz
     */
    public static void main(String[] args) throws Exception {

        RedBlackTree arbol = new RedBlackTree();

        RedBlackVisualizer[] ventana =
                new RedBlackVisualizer[1];

        // Crear la ventana en el hilo de Swing.
        SwingUtilities.invokeAndWait(() -> {

            ventana[0] = new RedBlackVisualizer(arbol);
            ventana[0].setVisible(true);

        });

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.print(
                "\nComando (insert N / salir): "
            );

            if (!scanner.hasNextLine()) {
                break;
            }

            String entrada = scanner.nextLine().trim();

            if (entrada.equalsIgnoreCase("salir")) {
                break;
            }

            String[] partes = entrada.split("\\s+");

            if (partes.length != 2 ||
                !partes[0].equalsIgnoreCase("insert")) {

                System.out.println("Comando inválido.");
                continue;
            }

            try {

                int clave = Integer.parseInt(partes[1]);

                SwingUtilities.invokeAndWait(() -> {

                    boolean insertado = arbol.insert(clave);

                    String mensaje = insertado
                        ? "Insertado: " + clave
                        : "Clave duplicada: " + clave;

                    ventana[0].refresh(mensaje);

                    System.out.println(mensaje);

                });

            } catch (NumberFormatException e) {

                System.out.println(
                    "Introduce un número entero válido."
                );
            }
        }

        scanner.close();

        SwingUtilities.invokeLater(() -> {
            ventana[0].dispose();
        });
    }
}
