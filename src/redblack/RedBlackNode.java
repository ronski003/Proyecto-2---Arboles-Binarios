package redblack;

/**
 * Representa un nodo de un árbol Red-Black.
 *
 * Cada nodo contiene una clave, un color
 * y referencias a sus nodos relacionados.
 */
final class RedBlackNode {

    int clave;
    NodeColor color;

    RedBlackNode izquierdo;
    RedBlackNode derecho;
    RedBlackNode padre;

    /**
     * Construye un nodo con una clave y
     * un color inicial.
     *
     * @param clave valor almacenado en el nodo
     * @param color color inicial del nodo
     */
    RedBlackNode(int clave, NodeColor color) {
        this.clave = clave;
        this.color = color;
    }
}
