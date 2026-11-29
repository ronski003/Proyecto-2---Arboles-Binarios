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
    Deque <NodoArit> pilaParaPolaca=new ArrayDeque<>();
    public AritmeticTree(String valor) {
        this.raiz = null;
        this.expresion=valor;
    }

    /**
     * Metodo para crear el arbol de expresion aritmetica
     */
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
            else if(Character.isDigit(cadena.charAt(i))){//isdigit verifica si el valor de el caracter es un valor e+numerico entero
                int inicio = i; // Guarda donde empieza 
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

            else if(preferencia(cadena.charAt(i))<0){
                break;
            }

        }

        while (!pilaOperadores.isEmpty() && pilaOperadores.peek()!='(') {
            crearSubarbol(pilaEnteros, pilaOperadores);
        }
        
        if (!pilaEnteros.isEmpty()) {
            this.raiz = pilaEnteros.pop();
        }
    }

    /**
     * Metodo auxiliar para crear cada seeccion del arbol
     * @param pilaEnteros recibe la pila con los nodos con valor entero
     * @param pilaOperadores recibe la pila con los operadores como Caracteres
     */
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

    /**
     * Metodo para saber la preferencia (jerarquia) de los operadores
     * @param valor recibe el valor de tipo caracter que va a evaluar su jerarquia
     * @return retorna unnumero que indica la preferencia de la operacion
     */
    private int preferencia(char valor){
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

    /**
     * inserta un nodo al arbol
     * @param padre recibe como parametro el padre al que le colocara un hijo o en caso de que sea null creara ese padre
     * @param valor recibe el valor del hijo para crear su nodo
     * @param esIzquierdo recibe si el hijo sera hijo izquierdo o derecho
     */
    private void insertar(NodoArit padre, String valor, boolean esIzquierdo) {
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

    /**
     * imprime el arbol para poder mostrar como se armo
     */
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

    /**
     * Metodo para resolver la ecuacion ingresada
     * @return retorna el resultado de la ecuacion ingresada
     */
    public double resolverEcuacion(){
        if (this.raiz == null) { 
            System.out.println("El árbol está vacío."); 
            return 0; 
        }
        pilaParaPolaca.clear();
        resolver(this.raiz);
        Deque <Double> pilaCalculo = new ArrayDeque<>();
        while(!pilaParaPolaca.isEmpty()){

            String elemento = pilaParaPolaca.pollFirst().getValor();
            if (esOperador(elemento)) {
                if (pilaCalculo.size() < 2) {
                    System.out.println("Expresion invalida");
                    return 0;
                }
                double derecha = pilaCalculo.pop();
                double izquierda = pilaCalculo.pop();
                double resultado = operar(izquierda, derecha, elemento);
                if(resultado==-99999){
                    System.out.println("no se puede continuar");
                    return 0;
                }
                pilaCalculo.push(resultado);
            }
            else {
                pilaCalculo.push(Double.parseDouble(elemento));

            }
        }
        if (pilaCalculo.isEmpty()) {
            return 0;
        }
        return pilaCalculo.pop();
    }

    /**
     * Metodo para verificar si el elemento que entro como parametro es operador
     * @param elemento recibe como parametro el elemento a verificar si es operador
     * @return retorna un valor booleano para saber si es operador
     */
    private static boolean esOperador(String elemento) {
        return elemento.equals("+") || elemento.equals("-") || 
               elemento.equals("*") || elemento.equals("/") || elemento.equals("^");
    }

    /**
     * Metodo que opera segun el operador que entro como paramtetro
     * @param izquierdo recibe el valor izquuierdo del arbol
     * @param derecho recbe el valor derecho del arbol
     * @param operador recibe el operador que es pader de los dos anterores
     * @return retorna el resultado de la operaccion
     */
    private static double operar(double izquierdo, double derecho, String operador) {
        switch (operador) {
            case "+": 
                return izquierdo + derecho;
            case "-": 
                return izquierdo - derecho;
            case "*": 
                return izquierdo * derecho;
            case "/": 
                if (derecho == 0){
                    System.out.println("Division entre cero");
                    return -99999;
                }
                return izquierdo / derecho;
            case "^":
                return Math.pow(izquierdo, derecho);
        }
        return 0;
    }

    /**
     * Metodo que explora el arbol en posorden y lo agrega en una pila
     * @param raiz recibe como parametro la raiz desde donde explorara el arbol
     */
    private void resolver(NodoArit raiz) {
        if (raiz == null) {
            return;
        }
        resolver(raiz.getHijoizq());
        resolver(raiz.getHijoder());
        pilaParaPolaca.add(raiz);
    }


    //Preorden inorden y posorden
    /**
     * metodo para explorar el arbol en preorden
     * @param NodoArit recibe el nodo desde donde explorara el arbol
     */
    public void preorden(NodoArit NodoArit) {
        if (NodoArit == null) {
            return;
        }
        System.out.print(NodoArit.getValor() + " ");
        preorden(NodoArit.getHijoizq());
        preorden(NodoArit.getHijoder());
    }

    /**
     * metodo para eplorar el arbol en inorden
     * @param NodoArit recibe el nodo desde dond eexplorara el arbol
     */
    public void inorden(NodoArit NodoArit) {
        if (NodoArit == null) {
            return;
        }
        inorden(NodoArit.getHijoizq());
        System.out.print(NodoArit.getValor() + " ");
        inorden(NodoArit.getHijoder());
    }

    /**
     * metodo para explorar el arbol en posorden
     * @param NodoArit recibe como paramtero el nodo desde donde comenzara a explorar
     */
    public void posorden(NodoArit NodoArit) {
        if (NodoArit == null) {
            return;
        }
        posorden(NodoArit.getHijoizq());
        posorden(NodoArit.getHijoder());
        System.out.print(NodoArit.getValor() + " ");
    }
}
