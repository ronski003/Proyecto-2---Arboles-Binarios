package arithmeticexpression;

import java.util.ArrayDeque;
import java.util.Deque;

public class AritmeticTree {
    Deque<String> pilaaux = new ArrayDeque<>();
    public NodoArit raiz;
    String expresion;

    public AritmeticTree(String valor) {
        this.raiz = null;
        this.expresion=valor;
    }

    public void generarArbol(){
        String cadena;
        
    }
            
    public void insertar(NodoArit padre, String valor, boolean esIzquierdo) {
        NodoArit nuevoNodo = new NodoArit();
        nuevoNodo.setValor(valor);
        if (padre == null) {
            if (raiz == null) {
                raiz = nuevoNodo;
                System.out.println("Se estableció " + valor + " como raíz.");
            } else {
                System.out.println("Error: La raíz ya está establecida.");
            }
        } else {
            if (esIzquierdo) {
                if (padre.getHijoizq() == null) {
                    padre.setHijoizq(nuevoNodo);
                    System.out.println("Se insertó " + valor + " como hijo izquierdo de " + padre.getValor());
                } else {
                    System.out.println("Error: El nodo " + padre.getValor() + " ya tiene hijo izquierdo.");
                }
            } else {
                if (padre.getHijoder() == null) {
                    padre.setHijoder(nuevoNodo);
                    System.out.println("Se insertó " + valor + " como hijo derecho de " + padre.getValor());
                } else {
                    System.out.println("Error: El nodo " + padre.getValor() + " ya tiene hijo derecho.");
                }
            }
        }
    }
}
