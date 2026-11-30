package AVL;

import java.util.LinkedList;
import java.util.Queue;

public class ArbolAVL {

    public NodoAVL raiz;

    /**
     * Este es el constructor
     */
    public ArbolAVL() {
        raiz = null;
    }

    /**
     * Este metodo es el que se llama para realizar la insercion y el balanceo del arbol con sus metodos correspondientes
     * @param valor es el valor a insertar
     */
    public void insertar(int valor) {
        raiz = insertarRec(raiz, valor);
        altura(raiz);

        NodoAVL desbalanceado = buscarDesbalanceado(raiz);
        Balancear(desbalanceado);
        
    }
    
    /**
     * Este metodo es el que se encarga de insertar un nodo en el arbol, sin importarle si esta balanceado o no
     * @param nodo es el nodo padre al que se va a insertar el nuevo
     * @param valor es el valor del nuevo nodo
     * @return
     */
    private NodoAVL insertarRec(NodoAVL nodo, int valor) {
        if (nodo == null) {
            return new NodoAVL(valor, 0);
        }

        if (valor < nodo.valor) {
            nodo.Izquierdo = insertarRec(nodo.Izquierdo, valor);
        } else if (valor > nodo.valor) {
            nodo.Derecho = insertarRec(nodo.Derecho, valor);
        }

        return nodo;
    }

    /**
     * Le asigna a cada nodo su factor de equilibrio
     * @param nodo el nodo en el que se va a empezar la revision, siempre es la raiz
     * @return regresa el nodo mas profundo que este desbalanceado
     */
    private int altura(NodoAVL nodo) {
        if (nodo == null) {
            return 0;
        }

        if (nodo.Izquierdo == null && nodo.Derecho == null) {
            nodo.profundidad = 0;
            return 1;
        } else {
            int der = altura(nodo.Derecho);
            int izq = altura(nodo.Izquierdo);

            nodo.profundidad = der - izq;

            if (der > izq) {
                return 1 + der;
            } else {
                return 1 + izq;
            }
        }

    }

    /**
     * Es el metodo simplificado que se usa para buscar un dato
     * @param valor es el dato que se busca
     * @return regresa el nodo en el que se encuentra ese valor
     */
    public NodoAVL buscar(int valor) {
        return buscarRec(raiz, valor);
    }

    /**
     * Este metodo se encarga realmente de buscar algun dato
     * @param nodo es el nodo en el que se revisa si es el que se busca
     * @param valor es el valor que se busca
     * @return regresa el nodo que se busca
     */
    private NodoAVL buscarRec(NodoAVL nodo, int valor) {
        if (nodo == null || nodo.valor == valor) {
            return nodo;
        }

        if (valor < nodo.valor) {
            return buscarRec(nodo.Izquierdo, valor);
        } else {
            return buscarRec(nodo.Derecho, valor);
        }
    }

    /**
     * Se encarga de buscar cual es el nodo desbalanceado gracias a los factores de equilibrio, devuelve el ultimo desbalanceado.
     * @param nodo es el nodo en el que se empieza la busqueda del desbalanceado, siempre es la raiz
     * @return regresa el nodo que este desbalanceado
     */
    private NodoAVL buscarDesbalanceado(NodoAVL nodo) {
        NodoAVL desbalanceado = null;
        if (nodo == null) {
            desbalanceado = null;
            return desbalanceado;
        }
        if (nodo.profundidad == 2 | nodo.profundidad == -2) {
            desbalanceado = nodo;
        }

        NodoAVL aux;
        aux = buscarDesbalanceado(nodo.Derecho);
        if (aux != null) {
            desbalanceado = aux;
        }
        aux = buscarDesbalanceado(nodo.Izquierdo);
        if (aux != null) {
            desbalanceado = aux;
        }
        return desbalanceado;

    }

    /**
     * Busca al nodo padre del nodo desbalanceado para actualizar las referencias a la hora de balancearlo
     * @param nodo es el nodo del que se comprueba que sus hijos no sean los desvalanceados
     * @param valor es el valor que tiene el nodo desbalanceado
     * @return
     */
    private NodoAVL buscarPadreDesbalanceado(NodoAVL nodo, int valor) {
        if (nodo == null) {
            return null;
        }
        if ((nodo.Derecho != null && nodo.Derecho.valor == valor) || (nodo.Izquierdo != null && nodo.Izquierdo.valor == valor)) {
            return nodo;
        }

        if (valor < nodo.valor) {
            return buscarPadreDesbalanceado(nodo.Izquierdo, valor);
        } else {
            return buscarPadreDesbalanceado(nodo.Derecho, valor);
        }
    }

    /**
     * Metodo simplificado que se usa para eliminar algun valor
     * @param valor es el valorque se busca eliminar
     */
    public void eliminar(int valor) {
        raiz = eliminarRec(raiz, valor);
        altura(raiz);
        NodoAVL desbalanceado = buscarDesbalanceado(raiz);
       Balancear(desbalanceado);
    }

    /**
     * Es el encargado de las operaciones para eliminar algun valor
     * @param nodo es el nodo en el que se comprueba sea ese el que se busca eliminar
     * @param valor es el valor del nodo a eliminar
     * @return
     */
    private NodoAVL eliminarRec(NodoAVL nodo, int valor) {
        if (nodo == null) {
            return null;
        }

        if (valor < nodo.valor) {
            nodo.Izquierdo = eliminarRec(nodo.Izquierdo, valor);
        } else if (valor > nodo.valor) {
            nodo.Derecho = eliminarRec(nodo.Derecho, valor);
        } else {
            if (nodo.Izquierdo == null) {
                return nodo.Derecho;
            } else if (nodo.Derecho == null) {
                return nodo.Izquierdo;
            }

            nodo.valor = valorMinimo(nodo.Derecho);
            nodo.Derecho = eliminarRec(nodo.Derecho, nodo.valor);
        }
        return nodo;
    }

    /**
     * Hace la rotacion a la izquierda simple con el nodo que reciba como parametro
     * @param nodo es el nodo desbalanceado del que va a partir la rotacion
     * @return
     */
    private NodoAVL RotacionIzq(NodoAVL nodo) {
        NodoAVL aux = null;
        aux = nodo;
        nodo = nodo.Derecho;
        aux.Derecho = nodo.Izquierdo;
        nodo.Izquierdo = aux;
        return nodo;
    }

    /**
     * Hace la rotacion a la derecha simple con el nodo que reciba como parametro
     * @param nodo es el nodo desbalanceado del que va a partir la rotacion
     * @return
     */
    private NodoAVL RotacionDer(NodoAVL nodo) {
        NodoAVL aux = null;
        aux = nodo;
        nodo = nodo.Izquierdo;
        aux.Izquierdo = nodo.Derecho;
        nodo.Derecho = aux;
        return nodo;
    }
    /**
     * Busca el valor mas pequeño del arbol
     * @param nodo nodo que tiene el valor mas pequeño
     * @return
     */
    private int valorMinimo(NodoAVL nodo) {
        while (nodo.Izquierdo != null) {
            nodo = nodo.Izquierdo;
        }
        return nodo.valor;
    }

    /**
     * Se encarga de balancear el arbol haciendo las rotaciones correspondientes, aun si los nodos desbalanceados son la raiz o nodos intermedios
     * @param desbalanceado es el nodo desbalanceado a partir del cual se hacen las rotaciones
     */
    private  void Balancear(NodoAVL desbalanceado){
        while (desbalanceado != null) {
            if (raiz == desbalanceado) {
                if (desbalanceado.profundidad == 2 && desbalanceado.Derecho.profundidad >= 0) {
                    raiz = RotacionIzq(desbalanceado);
                } else if (desbalanceado.profundidad == -2 && desbalanceado.Izquierdo.profundidad <= 0) {
                    raiz = RotacionDer(desbalanceado);
                } else if (desbalanceado.profundidad == -2 && desbalanceado.Izquierdo.profundidad == 1) {
                    desbalanceado.Izquierdo = RotacionIzq(desbalanceado.Izquierdo);
                    raiz = RotacionDer(desbalanceado);
                } else if (desbalanceado.profundidad == 2 && desbalanceado.Derecho.profundidad == -1) {
                    desbalanceado.Derecho = RotacionDer(desbalanceado.Derecho);
                    raiz = RotacionIzq(desbalanceado);
                }
                altura(raiz);
                desbalanceado = buscarDesbalanceado(raiz);
            } else {
                NodoAVL aux = desbalanceado;
                NodoAVL padre = buscarPadreDesbalanceado(raiz, aux.valor);
                if (desbalanceado.profundidad == 2 && desbalanceado.Derecho.profundidad >= 0) {
                    aux = RotacionIzq(desbalanceado);
                } else if (desbalanceado.profundidad == -2 && desbalanceado.Izquierdo.profundidad <= 0) {
                    aux = RotacionDer(desbalanceado);
                } else if (desbalanceado.profundidad == -2 && desbalanceado.Izquierdo.profundidad == 1) {
                    desbalanceado.Izquierdo = RotacionIzq(desbalanceado.Izquierdo);
                    aux = RotacionDer(desbalanceado);
                } else if (desbalanceado.profundidad == 2 && desbalanceado.Derecho.profundidad == -1) {
                    desbalanceado.Derecho = RotacionDer(desbalanceado.Derecho);
                    aux = RotacionIzq(desbalanceado);
                }
                if (padre.Derecho == desbalanceado) {
                    padre.Derecho = aux;
                } else {
                    padre.Izquierdo = aux;
                }
                altura(raiz);
                desbalanceado = buscarDesbalanceado(raiz);
            }
        }    
    }

    /**
     * Imprime el arbol correspondiente
     */
    public void imprimirArbol() {
        if (raiz == null) {
            System.out.println("El arbol esta vacio.");
            return;
        }

        Queue<NodoAVL> queue = new LinkedList<>();
        queue.add(raiz);
        int nivel = 0;

        while (!queue.isEmpty()) {
            int nivelTamaño = queue.size();
            System.out.println("Nivel " + nivel + ":");

            while (nivelTamaño > 0) {
                NodoAVL actual = queue.poll();
                System.out.print("[" + actual.valor + "] ");

                if (actual.Izquierdo != null) {
                    queue.add(actual.Izquierdo);
                    System.out.print("(Izq: " + actual.Izquierdo.valor + ") ");
                }
                if (actual.Derecho != null) {
                    queue.add(actual.Derecho);
                    System.out.print("(Der: " + actual.Derecho.valor + ") ");
                }

                System.out.print(" | ");
                nivelTamaño--;
            }

            System.out.println("\n");
            nivel++;
        }
    }

}
