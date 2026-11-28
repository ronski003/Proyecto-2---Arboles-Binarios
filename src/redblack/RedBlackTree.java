package redblack;

/**
 * Representa un árbol binario de búsqueda
 * autoequilibrado mediante las propiedades
 * Red-Black.
 *
 * Utiliza un nodo centinela NIL para
 * representar los hijos inexistentes.
 */
public class RedBlackTree {

    private RedBlackNode raiz;
    private final RedBlackNode NIL;

    public RedBlackTree() {

        NIL = new RedBlackNode(0, NodeColor.BLACK);

        NIL.izquierdo = NIL;
        NIL.derecho = NIL;
        NIL.padre = NIL;

        raiz = NIL;
    }

    /**
     * Comprueba si el árbol está vacío.
     *
     * @return true si no contiene nodos reales;
     *         false en caso contrario
     */
    public boolean isEmpty() {
        return raiz == NIL;
    }


    /**
     * Inserta una clave en el árbol Red-Black.
     *
     * @param clave valor que se desea insertar
     * @return true si se insertó correctamente;
     *         false si la clave ya existe
     */
    public boolean insert(int clave) {

        RedBlackNode padre = NIL;
        RedBlackNode actual = raiz;

        while (actual != NIL) {

            padre = actual;

            if (clave == actual.clave) {
                return false;
            }

            if (clave < actual.clave) {
                actual = actual.izquierdo;
            } else {
                actual = actual.derecho;
            }
        }

        
    RedBlackNode nuevo = new RedBlackNode(clave, NodeColor.RED);

    nuevo.izquierdo = NIL;
    nuevo.derecho = NIL;
    nuevo.padre = padre;

    if (padre == NIL) {
        raiz = nuevo;
    } else if (clave < padre.clave) {
        padre.izquierdo = nuevo;
    } else {
        padre.derecho = nuevo;
    }

    
    fixInsert(nuevo);

    return true;

    }

    /**
     * Realiza una rotación hacia la izquierda
     * sobre el nodo indicado.
     *
     * Reorganiza las referencias entre nodos
     * conservando el orden del árbol binario
     * de búsqueda.
     *
     * @param x nodo sobre el que se realiza
     *          la rotación
     * @throws IllegalStateException si el nodo
     *         es NIL o no tiene hijo derecho real
     */
    private void rotateLeft(RedBlackNode x) {

        if (x == NIL || x.derecho == NIL) {
            throw new IllegalStateException(
                "No es posible realizar la rotación izquierda."
            );
        }

        RedBlackNode y = x.derecho;

        x.derecho = y.izquierdo;

        if (y.izquierdo != NIL) {
            y.izquierdo.padre = x;
        }

        y.padre = x.padre;

        if (x.padre == NIL) {
            raiz = y;
        } else if (x == x.padre.izquierdo) {
            x.padre.izquierdo = y;
        } else {
            x.padre.derecho = y;
        }

        y.izquierdo = x;
        x.padre = y;
    }


    /**
     * Realiza una rotación hacia la derecha
     * sobre el nodo indicado.
     *
     * Reorganiza las referencias entre nodos
     * conservando el orden del árbol binario
     * de búsqueda.
     *
     * @param x nodo sobre el que se realiza
     *          la rotación
     * @throws IllegalStateException si el nodo
     *         es NIL o no tiene hijo izquierdo real
     */
    private void rotateRight(RedBlackNode x) {

        if (x == NIL || x.izquierdo == NIL) {
            throw new IllegalStateException(
                "No es posible realizar la rotación derecha."
            );
        }

        RedBlackNode y = x.izquierdo;

        x.izquierdo = y.derecho;

        if (y.derecho != NIL) {
            y.derecho.padre = x;
        }

        y.padre = x.padre;

        if (x.padre == NIL) {
            raiz = y;
        } else if (x == x.padre.derecho) {
            x.padre.derecho = y;
        } else {
            x.padre.izquierdo = y;
        }

        y.derecho = x;
        x.padre = y;
    }

    
    /**
     * Restaura las propiedades Red-Black después
     * de insertar un nodo.
     *
     * @param nuevo nodo desde el que comienza
     *              el proceso de reparación
     */
    private void fixInsert(RedBlackNode nuevo) {

        while (nuevo.padre.color == NodeColor.RED) {

            RedBlackNode padre = nuevo.padre;
            RedBlackNode abuelo = padre.padre;

            if (padre == abuelo.izquierdo) {

                // El padre está a la izquierda.
                RedBlackNode tio = abuelo.derecho;

                if (tio.color == NodeColor.RED) {

                    // Tío rojo: recolorear.
                    padre.color = NodeColor.BLACK;
                    tio.color = NodeColor.BLACK;
                    abuelo.color = NodeColor.RED;

                    nuevo = abuelo;

                } else {

                    // Tío negro: rotaciones.
                    if (nuevo == padre.derecho) {
                        nuevo = padre;
                        rotateLeft(nuevo);
                    }

                    nuevo.padre.color = NodeColor.BLACK;
                    nuevo.padre.padre.color = NodeColor.RED;

                    rotateRight(nuevo.padre.padre);
                }

            } else {

                // El padre está a la derecha.
                RedBlackNode tio = abuelo.izquierdo;

                if (tio.color == NodeColor.RED) {

                    // Tío rojo: recolorear.
                    padre.color = NodeColor.BLACK;
                    tio.color = NodeColor.BLACK;
                    abuelo.color = NodeColor.RED;

                    nuevo = abuelo;

                } else {

                    // Tío negro: rotaciones.
                    if (nuevo == padre.izquierdo) {
                        nuevo = padre;
                        rotateRight(nuevo);
                    }

                    nuevo.padre.color = NodeColor.BLACK;
                    nuevo.padre.padre.color = NodeColor.RED;

                    rotateLeft(nuevo.padre.padre);
                }
            }
        }

        raiz.color = NodeColor.BLACK;
    }
     
    /**
     * Permite a los componentes internos del paquete
     * consultar la raíz para representar el árbol.
     *
     * @return referencia al nodo raíz
     */
    RedBlackNode getRootForView() {
        return raiz;
    }

    /**
     * Determina si una referencia corresponde
     * al centinela del árbol.
     *
     * @param nodo referencia que se comprobará
     * @return true si es el nodo NIL
     */
    boolean isNilForView(RedBlackNode nodo) {
        return nodo == NIL;
    }


}
