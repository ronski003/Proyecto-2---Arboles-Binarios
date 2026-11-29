package AVL;

public class Nodo {
    public int valor;
    public Nodo Izquierdo;
    public Nodo Derecho;
    public int profundidad;


    public Nodo(int valor, int profundidad) {
        this.valor = valor;
        Izquierdo = null;
        Derecho = null;
    }



}
