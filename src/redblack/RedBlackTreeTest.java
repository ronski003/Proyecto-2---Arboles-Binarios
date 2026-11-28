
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


        probarInserciones("LL", 30, 20, 10);
        probarInserciones("LR", 30, 10, 20);
        probarInserciones("RR", 10, 20, 30);
        probarInserciones("RL", 10, 30, 20);

        probarInserciones("Tío rojo", 20, 10, 30, 5);

        probarInserciones("Secuencia mixta",40, 20, 60, 10, 30, 50, 70, 5, 15);

        RedBlackTree arbolPrueba = new RedBlackTree();

        arbolPrueba.insert(20);
        arbolPrueba.insert(10);
        arbolPrueba.insert(30);

        arbolPrueba.validateInvariants();

        if (!arbolPrueba.delete(10)) {
            throw new AssertionError("No se eliminó la clave 10");
        }

        arbolPrueba.validateInvariants();

        if (arbolPrueba.delete(10)) {
            throw new AssertionError(
                "Se permitió eliminar una clave inexistente"
            );
        }

        System.out.println("Eliminación básica superada");


        probarEliminaciones(
            "Eliminar único nodo",
            new int[]{10},
            10
        );

        probarEliminaciones(
            "Eliminar hoja roja",
            new int[]{20, 10, 30},
            10
        );

        probarEliminaciones(
            "Eliminar hoja negra",
            new int[]{10, 5, 15, 1},
            15
        );

        probarEliminaciones(
            "Eliminar con un hijo",
            new int[]{20, 10, 30, 5},
            10
        );

        probarEliminaciones(
            "Eliminar con dos hijos",
            new int[]{20, 10, 30, 5, 15, 25, 40},
            20
        );

        probarEliminaciones(
            "Eliminar la raíz",
            new int[]{10, 20, 30},
            20
        );

        probarEliminaciones(
            "Eliminar todos los nodos",
            new int[]{
                40, 20, 60, 10, 30, 50, 70,
                5, 15, 25, 35, 45, 55, 65, 75
            },
            5, 15, 20, 40, 60, 25, 10, 75,
            30, 65, 45, 70, 50, 35, 55
        );

    }

    /**
     * Comprueba que una secuencia de claves
     * puede insertarse sin rechazos inesperados.
     *
     * @param caso identificador del escenario
     * @param claves secuencia de inserción
     */
    private static void probarInserciones(String caso, int... claves) {

        RedBlackTree arbol = new RedBlackTree();

        for (int clave : claves) {
            if (!arbol.insert(clave)) {
                throw new AssertionError(
                    "Falló " + caso + " con clave " + clave
                );
            }
            arbol.validateInvariants();
        }

        if (arbol.isEmpty()) {
            throw new AssertionError(
                "El árbol quedó vacío: " + caso
            );
        }

        System.out.println(caso + ": ejecutado");
    }


    /**
     * Ejecuta una secuencia de eliminaciones y
     * verifica las propiedades Red-Black después
     * de cada operación.
     *
     * @param caso identificador de la prueba
     * @param inserciones claves iniciales
     * @param eliminaciones claves a eliminar
     */
    private static void probarEliminaciones(String caso,int[] inserciones,int... eliminaciones) {

        RedBlackTree arbol = new RedBlackTree();

        for (int clave : inserciones) {

            if (!arbol.insert(clave)) {
                throw new AssertionError(
                    "Falló inserción en " + caso
                );
            }

            arbol.validateInvariants();
        }

        for (int clave : eliminaciones) {

            if (!arbol.delete(clave)) {
                throw new AssertionError(
                    "Falló eliminación de " + clave
                );
            }

            arbol.validateInvariants();
        }

        System.out.println(caso + ": SUPERADO");
    }


}

    
    
    
    

