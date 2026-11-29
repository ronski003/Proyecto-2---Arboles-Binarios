package redblack;

import java.awt.*;
import java.util.IdentityHashMap;
import java.util.Map;
import javax.swing.*;

/**
 * Ventana gráfica para visualizar un árbol Red-Black.
 *
 * Utiliza Swing y Java2D para representar los nodos,
 * colores y conexiones sin modificar la estructura.
 */
public class RedBlackVisualizer extends JFrame {

    private final TreePanel panel;
    private final JLabel estado;

    /**
     * Construye una ventana asociada a un árbol.
     *
     * @param arbol árbol que se desea visualizar
     */
    public RedBlackVisualizer(RedBlackTree arbol) {
        super("Red-Black Tree Visualizer");

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);

        Color fondo = new Color(22, 28, 41);

        JPanel cabecera = new JPanel(new BorderLayout());
        cabecera.setBackground(fondo);
        cabecera.setBorder(
            BorderFactory.createEmptyBorder(18, 24, 18, 24)
        );

        JLabel titulo = new JLabel("RED-BLACK TREE VISUALIZER");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 18));

        estado = new JLabel("Árbol inicializado");
        estado.setForeground(new Color(148, 163, 184));

        cabecera.add(titulo, BorderLayout.WEST);
        cabecera.add(estado, BorderLayout.EAST);

        panel = new TreePanel(arbol);

        JScrollPane scroll = new JScrollPane(panel);
        scroll.getViewport().setBackground(fondo);
        scroll.setBorder(null);

        JLabel leyenda = new JLabel(
            "   ● RED      ● BLACK       |       Visualización en vivo"
        );
        leyenda.setForeground(new Color(180, 190, 205));
        leyenda.setBackground(fondo);
        leyenda.setOpaque(true);
        leyenda.setBorder(
            BorderFactory.createEmptyBorder(12, 20, 12, 20)
        );

        add(cabecera, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(leyenda, BorderLayout.SOUTH);
    }

    /**
     * Solicita actualizar el dibujo del árbol.
     *
     * @param operacion descripción de la operación realizada
     */
    public void refresh(String operacion) {
        estado.setText(operacion);
        panel.revalidate();
        panel.repaint();
    }

    /**
     * Superficie responsable de dibujar el árbol.
     */
    private static class TreePanel extends JPanel {

        private final RedBlackTree arbol;

        private static final int GAP_X = 90;
        private static final int GAP_Y = 90;
        private static final int RADIO = 23;

        TreePanel(RedBlackTree arbol) {
            this.arbol = arbol;
            setBackground(new Color(28, 37, 53));
        }

        /**
         * Calcula cuántos nodos reales contiene
         * un subárbol.
         */
        private int contar(RedBlackNode nodo) {
            if (arbol.isNilForView(nodo)) {
                return 0;
            }

            return 1 + contar(nodo.izquierdo)
                     + contar(nodo.derecho);
        }

        /**
         * Calcula la altura del subárbol.
         */
        private int altura(RedBlackNode nodo) {
            if (arbol.isNilForView(nodo)) {
                return 0;
            }

            return 1 + Math.max(
                altura(nodo.izquierdo),
                altura(nodo.derecho)
            );
        }

        /**
         * Determina las dimensiones necesarias
         * para representar el árbol completo.
         */
        @Override
        public Dimension getPreferredSize() {
            RedBlackNode raiz = arbol.getRootForView();

            int cantidad = contar(raiz);
            int niveles = altura(raiz);

            return new Dimension(
                Math.max(950, (cantidad + 1) * GAP_X),
                Math.max(470, 160 + niveles * GAP_Y)
            );
        }

        /**
         * Asigna coordenadas mediante un recorrido
         * inorden: izquierda, nodo, derecha.
         */
        private void posicionar(
                RedBlackNode nodo,
                int profundidad,
                int[] indice,
                int inicioX,
                Map<RedBlackNode, Point> posiciones) {

            if (arbol.isNilForView(nodo)) {
                return;
            }

            posicionar(
                nodo.izquierdo, profundidad + 1,
                indice, inicioX, posiciones
            );

            int x = inicioX + indice[0] * GAP_X;
            int y = 85 + profundidad * GAP_Y;

            posiciones.put(nodo, new Point(x, y));
            indice[0]++;

            posicionar(
                nodo.derecho, profundidad + 1,
                indice, inicioX, posiciones
            );
        }

        /**
         * Dibuja las conexiones y los nodos
         * del árbol mediante Java2D.
         */
        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);

            Graphics2D g = (Graphics2D) graphics.create();

            try {
                g.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
                );

                RedBlackNode raiz = arbol.getRootForView();

                if (arbol.isNilForView(raiz)) {
                    g.setColor(new Color(148, 163, 184));
                    g.setFont(new Font("SansSerif", Font.PLAIN, 18));
                    g.drawString("El árbol está vacío", 40, 85);
                    return;
                }

                Map<RedBlackNode, Point> posiciones =
                    new IdentityHashMap<>();

                int cantidad = contar(raiz);
                int inicioX = (
                    getWidth() - (cantidad - 1) * GAP_X
                ) / 2;

                posicionar(
                    raiz, 0, new int[]{0},
                    inicioX, posiciones
                );

                // Dibujar primero las conexiones.
                g.setStroke(new BasicStroke(2f));
                g.setColor(new Color(100, 116, 139));

                for (RedBlackNode nodo : posiciones.keySet()) {
                    Point origen = posiciones.get(nodo);

                    if (!arbol.isNilForView(nodo.izquierdo)) {
                        Point destino =
                            posiciones.get(nodo.izquierdo);

                        g.drawLine(origen.x, origen.y,
                                   destino.x, destino.y);
                    }

                    if (!arbol.isNilForView(nodo.derecho)) {
                        Point destino =
                            posiciones.get(nodo.derecho);

                        g.drawLine(origen.x, origen.y,
                                   destino.x, destino.y);
                    }
                }

                // Dibujar los nodos sobre las conexiones.
                for (RedBlackNode nodo : posiciones.keySet()) {
                    Point p = posiciones.get(nodo);

                    boolean rojo =
                        nodo.color == NodeColor.RED;

                    Color relleno = rojo
                        ? new Color(188, 71, 78)
                        : new Color(12, 17, 27);

                    Color borde = rojo
                        ? new Color(255, 142, 147)
                        : new Color(170, 182, 199);

                    g.setColor(relleno);
                    g.fillOval(
                        p.x - RADIO, p.y - RADIO,
                        RADIO * 2, RADIO * 2
                    );

                    g.setColor(borde);
                    g.setStroke(new BasicStroke(2f));
                    g.drawOval(
                        p.x - RADIO, p.y - RADIO,
                        RADIO * 2, RADIO * 2
                    );

                    String texto = String.valueOf(nodo.clave);

                    g.setFont(
                        new Font("SansSerif", Font.BOLD, 14)
                    );
                    g.setColor(Color.WHITE);

                    FontMetrics fm = g.getFontMetrics();

                    g.drawString(
                        texto,
                        p.x - fm.stringWidth(texto) / 2,
                        p.y + (fm.getAscent() - fm.getDescent()) / 2
                    );
                }
            } finally {
                g.dispose();
            }
        }
    }
}
