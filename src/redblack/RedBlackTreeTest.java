
package redblack;

public class RedBlackTreeTest {

    public static void main(String[] args) {

        RedBlackTree arbol = new RedBlackTree();

        if (!arbol.isEmpty()) {
            throw new AssertionError("El árbol debe iniciar vacío");
        }

        if (!arbol.insert(20)) {
            throw new AssertionError("No se insertó la primera clave");
        }

        if (arbol.isEmpty()) {
            throw new AssertionError("El árbol no debería estar vacío");
        }

        if (arbol.insert(20)) {
            throw new AssertionError("Se aceptó una clave duplicada");
        }

        System.out.println("Pruebas iniciales superadas");
    }

    /**
     * Comprueba que una secuencia de claves
     * puede insertarse sin rechazos inesperados.
     *
     * @param caso identificador del escenario
     * @param claves secuencia de inserción
     */
    private static void probarInserciones(
            String caso, int... claves) {

        RedBlackTree arbol = new RedBlackTree();

        for (int clave : claves) {
            if (!arbol.insert(clave)) {
                throw new AssertionError(
                    "Falló " + caso + " con clave " + clave
                );
            }
        }

        if (arbol.isEmpty()) {
            throw new AssertionError(
                "El árbol quedó vacío: " + caso
            );
        }

        System.out.println(caso + ": ejecutado");
    }
}

    
    
    
    

