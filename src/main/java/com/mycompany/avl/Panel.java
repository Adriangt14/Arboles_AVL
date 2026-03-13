package com.mycompany.avl;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import javax.swing.JPanel;

public class Panel extends JPanel {

    private Arbol arbol;

    public Panel(Arbol arbol) {
        this.arbol = arbol;
        setBackground(new Color(240, 248, 255));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        dibujar(g, this.arbol.raiz, getWidth() / 2, 50, getWidth() / 4);
    }

    private void dibujar(Graphics g, Nodo nodo, int posX, int posY, int espacio) {
        if (nodo == null) return;

        if (nodo.hijoIzq != null) {
            g.setColor(new Color(34, 85, 150));
            g.drawLine(posX, posY, posX - espacio, posY + 70);
            dibujar(g, nodo.hijoIzq, posX - espacio, posY + 70, espacio / 2);
        }

        if (nodo.hijoDer != null) {
            g.setColor(new Color(34, 85, 150));
            g.drawLine(posX, posY, posX + espacio, posY + 70);
            dibujar(g, nodo.hijoDer, posX + espacio, posY + 70, espacio / 2);
        }

        g.setColor(new Color(34, 85, 150));
        g.fillOval(posX - 18, posY - 18, 36, 36);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 12));
        g.drawString(String.valueOf(nodo.dato), posX - 7, posY + 5);
    }
}
