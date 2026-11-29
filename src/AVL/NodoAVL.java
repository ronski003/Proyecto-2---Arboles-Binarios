package AVL;

public class NodoAVL {
    public int valor;
    public NodoAVL Izquierdo;
    public NodoAVL Derecho;
    public int profundidad;


    /**
     * Constructor de los nodos a utilizar en arbol AVL
     * @param valor valor del nodo que se quiere construir
     * @param profundidad factor de equilibrio de cada nodo
     */
    public NodoAVL(int valor, int profundidad) {
        this.valor = valor;
        Izquierdo = null;
        Derecho = null;
    }



}
