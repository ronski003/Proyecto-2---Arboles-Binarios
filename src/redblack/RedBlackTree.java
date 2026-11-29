package redblack;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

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

    /**
     * Inicializa un árbol Red-Black vacío.
     *
     * Crea el centinela NIL de color negro,
     * establece sus referencias internas y
     * lo utiliza como raíz inicial.
     */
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



    /**
     * Verifica las propiedades fundamentales
     * y la integridad estructural del árbol.
     *
     * @throws IllegalStateException si se detecta
     *         alguna violación de sus invariantes
     */
    void validateInvariants() {

        if (NIL.color != NodeColor.BLACK) {
            throw new IllegalStateException(
                "El centinela NIL debe ser negro."
            );
        }

        if (raiz == NIL) {
            return;
        }

        if (raiz.padre != NIL) {
            throw new IllegalStateException(
                "La raíz no debe tener un padre real."
            );
        }

        if (raiz.color != NodeColor.BLACK) {
            throw new IllegalStateException(
                "La raíz debe ser negra."
            );
        }

        Set<RedBlackNode> visitados = Collections.newSetFromMap(new IdentityHashMap<RedBlackNode, Boolean>());

        validateNode(raiz, NIL,Long.MIN_VALUE, Long.MAX_VALUE,visitados);
    }

    /**
     * Verifica recursivamente un subárbol y
     * devuelve su altura negra.
     *
     * @param nodo nodo que se examinará
     * @param padreEsperado referencia al padre correcto
     * @param minimo límite inferior exclusivo
     * @param maximo límite superior exclusivo
     * @param visitados nodos previamente examinados
     * @return altura negra del subárbol
     */
    private int validateNode(
            RedBlackNode nodo,
            RedBlackNode padreEsperado,
            long minimo,
            long maximo,
            Set<RedBlackNode> visitados) 
    {

        if (nodo == NIL) {
            return 1;
        }

        if (nodo == null) {
            throw new IllegalStateException(
                "Se encontró una referencia null."
            );
        }

        if (!visitados.add(nodo)) {
            throw new IllegalStateException(
                "Se detectó un ciclo o nodo compartido."
            );
        }

        if (nodo.padre != padreEsperado) {
            throw new IllegalStateException(
                "Referencia al padre incorrecta."
            );
        }

        if (nodo.clave <= minimo || nodo.clave >= maximo) {
            throw new IllegalStateException(
                "Orden binario incorrecto en " + nodo.clave
            );
        }

        if (nodo.color == null ||
            nodo.izquierdo == null ||
            nodo.derecho == null) {

            throw new IllegalStateException(
                "Nodo con atributos sin inicializar."
            );
        }

        if (nodo.color == NodeColor.RED &&
            (nodo.izquierdo.color == NodeColor.RED ||
            nodo.derecho.color == NodeColor.RED)) {

            throw new IllegalStateException(
                "Dos nodos rojos consecutivos en "
                + nodo.clave
            );
        }

        int izquierda = validateNode(
            nodo.izquierdo, nodo,
            minimo, nodo.clave, visitados
        );

        int derecha = validateNode(
            nodo.derecho, nodo,
            nodo.clave, maximo, visitados
        );

        if (izquierda != derecha) {
            throw new IllegalStateException(
                "Altura negra desigual en " + nodo.clave
            );
        }

        return izquierda +
            (nodo.color == NodeColor.BLACK ? 1 : 0);
    }



    /**
     * Busca un nodo mediante su clave.
     *
     * @param clave valor que se desea localizar
     * @return nodo encontrado o NIL si no existe
     */
    private RedBlackNode findNode(int clave) {

        RedBlackNode actual = raiz;

        while (actual != NIL) {

            if (clave == actual.clave) {
                return actual;
            }

            if (clave < actual.clave) {
                actual = actual.izquierdo;
            } else {
                actual = actual.derecho;
            }
        }

        return NIL;
    }


    /**
     * Localiza el nodo con la menor clave
     * dentro de un subárbol no vacío.
     *
     * @param nodo raíz del subárbol
     * @return nodo con la menor clave
     * @throws IllegalArgumentException si el
     *         subárbol está vacío
     */
    private RedBlackNode minimum(RedBlackNode nodo) {

        if (nodo == NIL) {
            throw new IllegalArgumentException(
                "No existe mínimo en un subárbol vacío."
            );
        }

        while (nodo.izquierdo != NIL) {
            nodo = nodo.izquierdo;
        }

        return nodo;
    }


    /**
     * Sustituye el subárbol cuya raíz es origen
     * por el subárbol cuya raíz es reemplazo.
     *
     * Actualiza las referencias al padre, pero
     * no reorganiza los hijos de reemplazo.
     *
     * @param origen nodo que será sustituido
     * @param reemplazo nodo que ocupará su posición
     */
    private void transplant(RedBlackNode origen,RedBlackNode reemplazo) {

        if (origen.padre == NIL) {
            raiz = reemplazo;

        } else if (origen == origen.padre.izquierdo) {
            origen.padre.izquierdo = reemplazo;

        } else {
            origen.padre.derecho = reemplazo;
        }

        reemplazo.padre = origen.padre;
    }


    /**
     * Elimina una clave del árbol Red-Black.
     *
     * Conserva la propiedad de búsqueda binaria
     * y restaura las propiedades Red-Black cuando
     * se retira un nodo negro de su posición.
     *
     * @param clave valor que se desea eliminar
     * @return true si la clave fue eliminada;
     *         false si no existe en el árbol
     */
    public boolean delete(int clave) {

        // Localizar el nodo que se desea eliminar.
        RedBlackNode objetivo = findNode(clave);

        if (objetivo == NIL) {
            return false;
        }

        RedBlackNode extraido = objetivo;
        NodeColor colorOriginal = extraido.color;
        RedBlackNode reemplazo;

        // Caso 1: no existe hijo izquierdo real.
        if (objetivo.izquierdo == NIL) {

            reemplazo = objetivo.derecho;
            transplant(objetivo, reemplazo);

        // Caso 2: no existe hijo derecho real.
        } else if (objetivo.derecho == NIL) {

            reemplazo = objetivo.izquierdo;
            transplant(objetivo, reemplazo);

        // Caso 3: existen ambos hijos.
        } else {

            // Localizar el sucesor inorden.
            extraido = minimum(objetivo.derecho);

            colorOriginal = extraido.color;
            reemplazo = extraido.derecho;

            if (extraido.padre == objetivo) {

                // El sucesor es hijo directo del objetivo.
                reemplazo.padre = extraido;

            } else {

                // Retirar el sucesor de su posición original.
                transplant(extraido, reemplazo);

                // Transferir el subárbol derecho del objetivo.
                extraido.derecho = objetivo.derecho;
                extraido.derecho.padre = extraido;
            }

            // Colocar el sucesor en lugar del objetivo.
            transplant(objetivo, extraido);

            // Transferir el subárbol izquierdo.
            extraido.izquierdo = objetivo.izquierdo;
            extraido.izquierdo.padre = extraido;

            // Conservar el color de la posición sustituida.
            extraido.color = objetivo.color;
        }

        // Reparar el déficit negro cuando corresponda.
        if (colorOriginal == NodeColor.BLACK) {
            fixDelete(reemplazo);
        }

        return true;
    }
    

    /**
     * Restaura las propiedades Red-Black después
     * de eliminar un nodo negro.
     *
     * Resuelve el déficit de altura negra mediante
     * recoloreos y rotaciones.
     *
     * @param nodo reemplazo desde el cual comienza
     *             la reparación; puede ser NIL
     */
    private void fixDelete(RedBlackNode nodo) {

        while (nodo != raiz &&
            nodo.color == NodeColor.BLACK) {

            if (nodo == nodo.padre.izquierdo) {

                // El nodo afectado está a la izquierda.
                RedBlackNode hermano = nodo.padre.derecho;

                if (hermano == NIL) {
                    throw new IllegalStateException(
                        "Estructura inválida: hermano NIL."
                    );
                }

                // Caso 1: hermano rojo.
                if (hermano.color == NodeColor.RED) {

                    hermano.color = NodeColor.BLACK;
                    nodo.padre.color = NodeColor.RED;

                    rotateLeft(nodo.padre);

                    hermano = nodo.padre.derecho;
                }

                // Caso 2: ambos hijos del hermano negros.
                if (hermano.izquierdo.color == NodeColor.BLACK &&
                    hermano.derecho.color == NodeColor.BLACK) {

                    hermano.color = NodeColor.RED;
                    nodo = nodo.padre;

                } else {

                    // Caso 3: hijo lejano negro.
                    if (hermano.derecho.color == NodeColor.BLACK) {

                        hermano.izquierdo.color = NodeColor.BLACK;
                        hermano.color = NodeColor.RED;

                        rotateRight(hermano);

                        hermano = nodo.padre.derecho;
                    }

                    // Caso 4: hijo lejano rojo.
                    hermano.color = nodo.padre.color;
                    nodo.padre.color = NodeColor.BLACK;
                    hermano.derecho.color = NodeColor.BLACK;

                    rotateLeft(nodo.padre);

                    nodo = raiz;
                }

            } else {

                // El nodo afectado está a la derecha.
                RedBlackNode hermano = nodo.padre.izquierdo;

                if (hermano == NIL) {
                    throw new IllegalStateException(
                        "Estructura inválida: hermano NIL."
                    );
                }

                // Caso 1: hermano rojo.
                if (hermano.color == NodeColor.RED) {

                    hermano.color = NodeColor.BLACK;
                    nodo.padre.color = NodeColor.RED;

                    rotateRight(nodo.padre);

                    hermano = nodo.padre.izquierdo;
                }

                // Caso 2: ambos hijos del hermano negros.
                if (hermano.izquierdo.color == NodeColor.BLACK &&
                    hermano.derecho.color == NodeColor.BLACK) {

                    hermano.color = NodeColor.RED;
                    nodo = nodo.padre;

                } else {

                    // Caso 3: hijo lejano negro.
                    if (hermano.izquierdo.color == NodeColor.BLACK) {

                        hermano.derecho.color = NodeColor.BLACK;
                        hermano.color = NodeColor.RED;

                        rotateLeft(hermano);

                        hermano = nodo.padre.izquierdo;
                    }

                    // Caso 4: hijo lejano rojo.
                    hermano.color = nodo.padre.color;
                    nodo.padre.color = NodeColor.BLACK;
                    hermano.izquierdo.color = NodeColor.BLACK;

                    rotateRight(nodo.padre);

                    nodo = raiz;
                }
            }
        }

        nodo.color = NodeColor.BLACK;
    }



    /**
     * Comprueba si una clave existe en el árbol.
     *
     * @param clave valor que se desea buscar
     * @return true si existe; false en caso contrario
     */
    public boolean contains(int clave) {
        return findNode(clave) != NIL;
    }



}
