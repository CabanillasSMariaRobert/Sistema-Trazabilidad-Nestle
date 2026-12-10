package com.nestle.trazabilidad.view.estilo;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Botón plano para el menú lateral. Pinta un fondo suave al pasar el mouse y
 * una barra roja cuando la sección está activa.
 */
public class BotonNav extends JButton {

    private boolean activo;

    public BotonNav(String texto) {
        super(texto);
        setHorizontalAlignment(SwingConstants.LEFT);
        setFont(new Font(EstiloUI.FAMILIA, Font.PLAIN, 13));
        setForeground(new Color(0xE3, 0xE7, 0xEE));
        setOpaque(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setBorder(new EmptyBorder(10, 18, 10, 12));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
        setFont(new Font(EstiloUI.FAMILIA, activo ? Font.BOLD : Font.PLAIN, 13));
        setForeground(activo ? Color.WHITE : new Color(0xE3, 0xE7, 0xEE));
        repaint();
    }

    public boolean isActivo() {
        return activo;
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (getModel().isRollover() || activo) {
            g2.setColor(new Color(255, 255, 255, activo ? 28 : 14));
            g2.fillRoundRect(8, 4, getWidth() - 16, getHeight() - 8, 10, 10);
        }
        if (activo) {
            g2.setColor(EstiloUI.ROJO);
            g2.fillRoundRect(0, 7, 4, getHeight() - 14, 4, 4);
        }

        g2.dispose();
        super.paintComponent(g);
    }
}
