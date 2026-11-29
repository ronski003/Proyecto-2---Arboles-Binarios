package AVL;

import java.util.LinkedList;
import java.util.Queue;

public class ArbolAVL {

    public Nodo raiz;

    public ArbolAVL() {
        raiz = null;
    }

    public void insertar(int valor) {
        raiz = insertarRec(raiz, valor);
        altura(raiz);

        Nodo desbalanceado = buscarDesbalanceado(raiz);
        Balancear(desbalanceado);
        
    }
    

    private Nodo insertarRec(Nodo nodo, int valor) {
        if (nodo == null) {
            return new Nodo(valor, 0);
        }

        if (valor < nodo.valor) {
            nodo.Izquierdo = insertarRec(nodo.Izquierdo, valor);
        } else if (valor > nodo.valor) {
            nodo.Derecho = insertarRec(nodo.Derecho, valor);
        }

        return nodo;
    }

    public int altura(Nodo nodo) {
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

    public Nodo buscar(int valor) {
        return buscarRec(raiz, valor);
    }

    private Nodo buscarRec(Nodo nodo, int valor) {
        if (nodo == null || nodo.valor == valor) {
            return nodo;
        }

        if (valor < nodo.valor) {
            return buscarRec(nodo.Izquierdo, valor);
        } else {
            return buscarRec(nodo.Derecho, valor);
        }
    }

    private Nodo buscarDesbalanceado(Nodo nodo) {
        Nodo desbalanceado = null;
        if (nodo == null) {
            desbalanceado = null;
            return desbalanceado;
        }
        if (nodo.profundidad == 2 | nodo.profundidad == -2) {
            desbalanceado = nodo;
        }

        Nodo aux;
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

    private Nodo buscarPadreDesbalanceado(Nodo nodo, int valor) {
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

    public void eliminar(int valor) {
        raiz = eliminarRec(raiz, valor);
        altura(raiz);
        Nodo desbalanceado = buscarDesbalanceado(raiz);
       Balancear(desbalanceado);
    }

    private Nodo eliminarRec(Nodo nodo, int valor) {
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

    private Nodo RotacionIzq(Nodo nodo) {
        Nodo aux = null;
        aux = nodo;
        nodo = nodo.Derecho;
        aux.Derecho = nodo.Izquierdo;
        nodo.Izquierdo = aux;
        return nodo;
    }

    private Nodo RotacionDer(Nodo nodo) {
        Nodo aux = null;
        aux = nodo;
        nodo = nodo.Izquierdo;
        aux.Izquierdo = nodo.Derecho;
        nodo.Derecho = aux;
        return nodo;
    }

    private int valorMinimo(Nodo nodo) {
        while (nodo.Izquierdo != null) {
            nodo = nodo.Izquierdo;
        }
        return nodo.valor;
    }

    public void Balancear(Nodo desbalanceado){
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
                Nodo aux = desbalanceado;
                Nodo padre = buscarPadreDesbalanceado(raiz, aux.valor);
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

    public void imprimirArbol() {
        if (raiz == null) {
            System.out.println("El arbol esta vacio.");
            return;
        }

        Queue<Nodo> queue = new LinkedList<>();
        queue.add(raiz);
        int nivel = 0;

        while (!queue.isEmpty()) {
            int nivelTamaño = queue.size();
            System.out.println("Nivel " + nivel + ":");

            while (nivelTamaño > 0) {
                Nodo actual = queue.poll();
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
