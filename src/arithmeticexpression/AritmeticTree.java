package arithmeticexpression;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
/**
 * @author Montiel Montejano Francisco Javier, Ochoa Ventura Luis Roberto y Gutierrez Contreras Angel Uriel
 * AritmeticTree
 */
public class AritmeticTree {
    public NodoArit raiz;
    String expresion;
    public AritmeticTree(String valor) {
        this.raiz = null;
        this.expresion=valor;
    }

    public void generarArbolCompleto(){
        String cadena="("+this.expresion+")";
        boolean lologro=true;
        Deque<NodoArit> pilaEnteros = new ArrayDeque<>();
        Deque<Character> pilaOperadores = new ArrayDeque<>();
        NodoArit aux;
        for(int i=0; i<cadena.length(); i++){
            if(cadena.charAt(i)=='('){
                pilaOperadores.push(cadena.charAt(i));
            }
            else if(Character.isDigit(cadena.charAt(i))){//isdigit verifica si el valor de +l caracter es un valor e+numerico entero
                int inicio = i; // Guarda dónde empieza el número
                while (i < cadena.length() && Character.isDigit(cadena.charAt(i))) {
                    i++;
                }

                String paranodo = cadena.substring(inicio, i);
    
                i--; // compensar el i++ del for
                aux=new NodoArit();
                aux.setValor(paranodo);
                pilaEnteros.push(aux);
            }
            else if(cadena.charAt(i)==')'){
                 while (!pilaOperadores.isEmpty()&& pilaOperadores.peek()!='(') {
                     crearSubarbol(pilaEnteros, pilaOperadores);                
                }
                if (!pilaOperadores.isEmpty()) {
                    pilaOperadores.pop(); 
                }
            }

            else if(preferencia(cadena.charAt(i))>0){
                while (!pilaOperadores.isEmpty()&& (preferencia(pilaOperadores.peek())>=preferencia(cadena.charAt(i)))) {                    
                    if (cadena.charAt(i) == '^' && pilaOperadores.peek() == '^') {
                        break;
                    }
                    crearSubarbol(pilaEnteros, pilaOperadores);
                }
                pilaOperadores.push(cadena.charAt(i));
            }

        }

        while (!pilaOperadores.isEmpty() && pilaOperadores.peek()!='(') {
            crearSubarbol(pilaEnteros, pilaOperadores);
        }
        
        if (!pilaEnteros.isEmpty()) {
            this.raiz = pilaEnteros.pop();
        }
    }

    private void crearSubarbol(Deque<NodoArit> pilaEnteros, Deque<Character> pilaOperadores) {
        NodoArit padreOperador= new NodoArit();
        NodoArit derecho = pilaEnteros.pop();
        NodoArit izquierdo =pilaEnteros.pop();

        padreOperador.setValor(Character.toString(pilaOperadores.pop()));

        if (izquierdo.getHijoizq() == null && izquierdo.getHijoder() == null) {
            insertar(padreOperador, izquierdo.getValor(), true);
        } else {
            padreOperador.setHijoizq(izquierdo);
        }

        if (derecho.getHijoizq() == null && derecho.getHijoder() == null) {
            insertar(padreOperador, derecho.getValor(), false);
        } else {
            padreOperador.setHijoder(derecho);
        }

        pilaEnteros.push(padreOperador);
    }

    public int preferencia(char valor){
        switch(valor){
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
            case '(':
            case ')':
                return 0;
            default:
                return -1;
        }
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


    public void imprimirArbol() {
        if (this.raiz == null) {
            System.out.println("El árbol está vacío.");
            return;
     }

        Queue<NodoArit> queue = new LinkedList<>();
        queue.add(raiz);
        int nivel = 0;

        while (!queue.isEmpty()) {
            int nivelTamaño = queue.size();
      

            while (nivelTamaño > 0) {
                NodoArit actual = queue.poll();
                System.out.print("[" + actual.getValor() + "] ");

                if (actual.getHijoizq() != null) {
                    queue.add(actual.getHijoizq());
                    System.out.print("(Izq: " + actual.getHijoizq().getValor() + ") ");
                }
                if (actual.getHijoder() != null) {
                    queue.add(actual.getHijoder());
                    System.out.print("(Der: " + actual.getHijoder().getValor() + ") ");
                }

                System.out.print(" | ");
                nivelTamaño--;
            }

            System.out.println("\n");
            nivel++;
        }
    }

    public double resolver(NodoArit raiz){
        if (raiz == null) {
            return 0;
        }
        if (raiz.getHijoizq() == null && raiz.getHijoder() == null) {
            return Double.parseDouble(raiz.getValor());
        }
        // Lado izquierdo
        double izq = resolver((raiz.getHijoizq()));
        // Lado derecho
        double der = resolver(raiz.getHijoder());

        switch (raiz.getValor()) {
            case "+":
                return izq + der;
            case "-":
                return izq - der;
            case "*":
                return izq * der;
            case "/":
                if(der==0){
                    System.out.println("division entre 0");
                    return -1;
                }
                return izq / der;

            case "^":
                return Math.pow(izq, der);
            default:
                return 0;
        }

    }


    //Preorden inorden y posorden
    public void preorden(NodoArit NodoArit) {
        if (NodoArit == null) {
            return;
        }
        System.out.print(NodoArit.getValor() + " ");
        preorden(NodoArit.getHijoizq());
        preorden(NodoArit.getHijoder());
    }
    public void inorden(NodoArit NodoArit) {
        if (NodoArit == null) {
            return;
        }
        inorden(NodoArit.getHijoizq());
        System.out.print(NodoArit.getValor() + " ");
        inorden(NodoArit.getHijoder());
    }
    public void posorden(NodoArit NodoArit) {
        if (NodoArit == null) {
            return;
        }
        posorden(NodoArit.getHijoizq());
        posorden(NodoArit.getHijoder());
        System.out.print(NodoArit.getValor() + " ");
    }
}
