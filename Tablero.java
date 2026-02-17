package proyectoFinal;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;
import javax.swing.JPanel;
import piezas.Alfil;
import piezas.Caballo;
import piezas.Peon;
import piezas.Pieza;
import piezas.Reina;
import piezas.Rey;
import piezas.Torre;

public class Tablero extends JPanel {
    public int tamanoCasilla = 60; // Tamaño de cada casilla del tablero
    int columnas = 8;
    int filas = 8;

    Entrada entrada = new Entrada(this); // Manejo de eventos del ratón

    ArrayList<Pieza> listaPiezas = new ArrayList<>(); // Lista de piezas en el tablero

    public Tablero() {
        this.setPreferredSize(new Dimension(columnas * tamanoCasilla, filas * tamanoCasilla));
        this.addMouseListener(entrada);
        this.addMouseMotionListener(entrada);
        agregarPiezas(); // Inicializa las piezas en el tablero
    }

    public Pieza obtenerPieza(int columna, int fila) {
        for (Pieza pieza : listaPiezas) {
            if (pieza.fila == fila && pieza.columna == columna) {
                return pieza;
            }
        }
        return null;
    }

    public Pieza piezaSeleccionada;

    public void realizarMovimiento(Movimiento movimiento) {
        movimiento.pieza.columna = movimiento.columnaNueva;
        movimiento.pieza.fila = movimiento.filaNueva;
        movimiento.pieza.xpos = movimiento.columnaNueva * tamanoCasilla;
        movimiento.pieza.ypos = movimiento.filaNueva * tamanoCasilla;
        capturar(movimiento);
    }

    public void capturar(Movimiento movimiento) {
        listaPiezas.remove(movimiento.capturada);
    }

    public boolean validarMovimiento(Movimiento movimiento) {
        if (mismoColor(movimiento.pieza, movimiento.capturada)) {
            return false;
        }
        return true;
    }

    public boolean mismoColor(Pieza p1, Pieza p2) {
        if (p1 == null || p2 == null) {
            return false;
        }
        return p1.esBlanca == p2.esBlanca;
    }

    public void agregarPiezas() {
        // Piezas negras
        listaPiezas.add(new Caballo(this, 1, 0, false));
        listaPiezas.add(new Caballo(this, 6, 0, false));
        listaPiezas.add(new Torre(this, 0, 0, false));
        listaPiezas.add(new Torre(this, 7, 0, false));
        listaPiezas.add(new Alfil(this, 2, 0, false));
        listaPiezas.add(new Alfil(this, 5, 0, false));
        listaPiezas.add(new Reina(this, 3, 0, false));
        listaPiezas.add(new Rey(this, 4, 0, false));
        for (int i = 0; i < 8; i++) {
            listaPiezas.add(new Peon(this, i, 1, false));
        }

        // Piezas blancas
        listaPiezas.add(new Caballo(this, 1, 7, true));
        listaPiezas.add(new Caballo(this, 6, 7, true));
        listaPiezas.add(new Torre(this, 0, 7, true));
        listaPiezas.add(new Torre(this, 7, 7, true));
        listaPiezas.add(new Alfil(this, 2, 7, true));
        listaPiezas.add(new Alfil(this, 5, 7, true));
        listaPiezas.add(new Reina(this, 3, 7, true));
        listaPiezas.add(new Rey(this, 4, 7, true));
        for (int i = 0; i < 8; i++) {
            listaPiezas.add(new Peon(this, i, 6, true));
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        // Dibujar el tablero de ajedrez
        for (int fila = 0; fila < filas; fila++) {
            for (int columna = 0; columna < columnas; columna++) {
                g2d.setColor((columna + fila) % 2 == 0 ? new Color(227, 198, 181) : new Color(157, 105, 53));
                g2d.fillRect(columna * tamanoCasilla, fila * tamanoCasilla, tamanoCasilla, tamanoCasilla);
            }
        }

        // Dibujar las piezas
        for (Pieza pieza : listaPiezas) {
            pieza.dibujar(g2d);
        }
    }
}
