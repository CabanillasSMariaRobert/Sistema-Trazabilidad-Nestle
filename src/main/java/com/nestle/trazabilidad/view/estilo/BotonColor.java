package com.nestle.trazabilidad.view.estilo;

import javax.swing.*;
import java.awt.*;

/**
 * Botón con fondo redondeado y color personalizado. Se usa en el login y en la
 * barra superior para lograr un aspecto uniforme en todos los sistemas.
 */
public class BotonColor extends JButton {

    private final Color fondo;
    private final Color fondoHover;
    private final int radio;

    public BotonColor(String texto, Color fondo, Color textoColor) {
        this(texto, fondo, textoColor, 10);
    }

    public BotonColor(String texto, Color fondo, Color textoColor, int radio) {
        super(texto);
        this.fondo = fondo;
        this.fondoHover = aclarar(fondo, 0.12f);
        this.radio = radio;
        setForeground(textoColor);
        setFont(new Font(EstiloUI.FAMILIA, Font.BOLD, 13));
        setOpaque(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setBorder(BorderFactory.createEmptyBorder(9, 18, 9, 18));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Color color = fondo;
        if (!isEnabled()) {
            color = new Color(0xC9, 0xCF, 0xD8);
        } else if (getModel().isPressed()) {
            color = fondo.darker();
        } else if (getModel().isRollover()) {
            color = fondoHover;
        }

        g2.setColor(color);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radio, radio);
        g2.dispose();

        super.paintComponent(g);
    }

    private static Color aclarar(Color color, float factor) {
        int r = Math.min(255, (int) (color.getRed() + (255 - color.getRed()) * factor));
        int g = Math.min(255, (int) (color.getGreen() + (255 - color.getGreen()) * factor));
        int b = Math.min(255, (int) (color.getBlue() + (255 - color.getBlue()) * factor));
        return new Color(r, g, b);
    }
}
