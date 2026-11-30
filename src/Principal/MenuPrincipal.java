package Principal;

import AVL.ArbolAVL;
import AVL.NodoAVL;
import arithmeticexpression.AritmeticTree;
import java.util.Scanner;
import redblack.RedBlackConsoleDemo;
import redblack.RedBlackTree;

public class MenuPrincipal {

    /**
     * Este es el menu principal de el código, en este se cambia entre los menus de los arboles AVL, expresion aritmetica y Red-Black
     * @param args
     */
    public static void main(String[] args) {
        boolean exit = false;
        int opcion;
        Scanner lector = new Scanner(System.in);

        System.out.println("Bienvenido.");
        do {
            System.out.println("Ingrese que arbol crear");
            System.out.println("1) Arbol de expresión aritmetico");
            System.out.println("2) Arbol AVL");
            System.out.println("3) Arbol Red Black");
            System.out.println("4)Salir");
            opcion = lector.nextInt();
            lector.nextLine();
            switch (opcion) {
                case 1 -> {
                    menuExpresionAritmetica(lector);
                }
                case 2 -> {
                    menuAVL(lector);
                }
                case 3 -> {
                    try {
                        RedBlackTree arbolRB = new RedBlackTree();
                        RedBlackConsoleDemo.run(lector, arbolRB);
                    } catch (Exception e) {
                        System.out.println("Se ha detectado un error");
                    }

                }
                case 4 -> {
                    System.out.println("----Hasta la proxima----");
                    exit = true;
                }
            }
        } while (!exit);

    }

    /**
     * Este es el menu principal para el árbol de expresion aritmetica
     * @param lector Es el lector que se ocupa en la clase main para que no haya fallos.
     */
    public static void menuExpresionAritmetica(Scanner lector) {
        boolean exit = false;
        System.out.println("Ingrese la expresion para crear el arbol:");
        String operacion = lector.nextLine();
        AritmeticTree arbolEA = new AritmeticTree(operacion);
        arbolEA.generarArbolCompleto();
        do {
            System.out.println("Ingrese que desea hacer:");
            System.out.println("1) Resolver expresion");
            System.out.println("2) Imprimir");
            System.out.println("3)Salir");
            int opcion = lector.nextInt();
            lector.nextLine();
            switch (opcion) {
                case 1 -> {
                    System.out.println("Resultado: "+arbolEA.resolverEcuacion());
                }
                case 2 -> {
                    arbolEA.imprimirArbol();
                }
                case 3 -> {
                    System.out.println("----Volviendo al menu----");
                    exit = true;
                }
            }
        } while (!exit);
    }

    /**
     * Este es el menu principal para el árbol AVL
     * @param lector Es el lector que se ocupa en la clase main para que no haya fallos.
     */
    public static void menuAVL(Scanner lector) {
        boolean exit = false;
        ArbolAVL arbolAVL = new ArbolAVL();
        do {
            System.out.println("Ingrese que desea hacer:");
            System.out.println("1) Ingresar dato");
            System.out.println("2) Buscar dato");
            System.out.println("3) Eliminar dato");
            System.out.println("4) Imprimir arbol");
            System.out.println("5)Salir");
            int opcion = lector.nextInt();
            int num;
            lector.nextLine();
            switch (opcion) {
                case 1 -> {
                    System.out.println("Escriba el dato a ingresar");
                    num = lector.nextInt();
                    lector.nextLine();
                    arbolAVL.insertar(num);
                }
                case 2 -> {
                    System.out.println("Ingrese el dato a buscar");
                    num = lector.nextInt();
                    lector.nextLine();
                    NodoAVL nodo=arbolAVL.buscar(num);
                    if(nodo!=null){
                        System.out.println("El dato se encuentra en el arbol");
                    }
                    else{
                        System.out.println("El nodo no se encuentra en el arbol");
                    }
                }
                case 3 -> {
                    System.out.println("Ingrese el dato a eliminar");
                    num = lector.nextInt();
                    lector.nextLine();
                    arbolAVL.eliminar(num);
                }
                case 4 -> {
                    arbolAVL.imprimirArbol();
                }
                case 5 -> {
                    System.out.println("----Volviendo al menu principal----");
                    exit = true;
                }
            }
        } while (!exit);
    }

}
