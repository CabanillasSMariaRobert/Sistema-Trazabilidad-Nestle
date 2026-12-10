package com.nestle.trazabilidad.view.estilo;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Enumeration;

/**
 * Tema visual central del sistema. Define la paleta Nestlé, la tipografía y los
 * estilos de tablas, formularios y tarjetas para que la interfaz se vea
 * coherente y moderna sin depender de librerías externas.
 */
public final class EstiloUI {

    // ---- Paleta ----
    public static final Color ROJO = new Color(0xD6, 0x00, 0x1C);
    public static final Color ROJO_OSCURO = new Color(0x9E, 0x00, 0x14);
    public static final Color ROSA = new Color(0xFF, 0xE3, 0xE7);
    public static final Color GRIS_OSCURO = new Color(0x1E, 0x29, 0x3B);
    public static final Color GRIS_SIDEBAR = new Color(0x23, 0x2F, 0x43);
    public static final Color GRIS_MEDIO = new Color(0x64, 0x74, 0x8B);
    public static final Color GRIS_TEXTO = new Color(0x33, 0x41, 0x55);
    public static final Color GRIS_CLARO = new Color(0x9A, 0xA5, 0xB4);
    public static final Color FONDO = new Color(0xF1, 0xF4, 0xF8);
    public static final Color TARJETA = Color.WHITE;
    public static final Color BORDE = new Color(0xDD, 0xE2, 0xEA);
    public static final Color FILA_ALTERNA = new Color(0xF7, 0xF9, 0xFC);
    public static final Color SELECCION = new Color(0xFF, 0xE1, 0xE6);
    public static final Color VERDE = new Color(0x15, 0x9B, 0x4B);
    public static final Color AMBAR = new Color(0xC2, 0x7A, 0x04);

    // ---- Tipografía ----
    public static final String FAMILIA = "Segoe UI";
    public static final Font BASE = new Font(FAMILIA, Font.PLAIN, 13);
    public static final Font BASE_BOLD = new Font(FAMILIA, Font.BOLD, 13);
    public static final Font TITULO = new Font(FAMILIA, Font.BOLD, 26);
    public static final Font SUBTITULO = new Font(FAMILIA, Font.PLAIN, 13);
    public static final Font SECCION = new Font(FAMILIA, Font.BOLD, 12);
    public static final Font PEQUENA = new Font(FAMILIA, Font.PLAIN, 11);

    private EstiloUI() {
    }

    /** Aplica el Look & Feel del sistema y unifica tipografías y medidas. */
    public static void aplicarTema() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Se mantiene el Look & Feel por defecto.
        }

        Enumeration<Object> claves = UIManager.getDefaults().keys();
        while (claves.hasMoreElements()) {
            Object clave = claves.nextElement();
            if (UIManager.get(clave) instanceof Font) {
                UIManager.put(clave, BASE);
            }
        }

        UIManager.put("Label.font", BASE);
        UIManager.put("Button.font", BASE_BOLD);
        UIManager.put("TextField.font", BASE);
        UIManager.put("PasswordField.font", BASE);
        UIManager.put("TextArea.font", BASE);
        UIManager.put("ComboBox.font", BASE);
        UIManager.put("CheckBox.font", BASE);
        UIManager.put("RadioButton.font", BASE);
        UIManager.put("Table.font", BASE);
        UIManager.put("TableHeader.font", BASE_BOLD);
        UIManager.put("TabbedPane.font", BASE_BOLD);
        UIManager.put("TitledBorder.font", SECCION);
        UIManager.put("Menu.font", BASE);
        UIManager.put("MenuItem.font", BASE);
        UIManager.put("OptionPane.messageFont", BASE);
        UIManager.put("OptionPane.buttonFont", BASE_BOLD);
        UIManager.put("ToolTip.font", PEQUENA);
        UIManager.put("Table.rowHeight", 28);
        UIManager.put("Table.showGrid", Boolean.FALSE);
        UIManager.put("Table.intercellSpacing", new Dimension(0, 1));
        UIManager.put("ScrollBar.width", 12);
    }

    /** Recorre un panel y aplica el estilo a sus tablas, campos y tarjetas. */
    public static void estilizarArbol(Component componente) {
        if (componente instanceof JTable tabla) {
            estilizarTabla(tabla);
        } else if (componente instanceof JTabbedPane pestanas) {
            estilizarPestanas(pestanas);
        } else if (componente instanceof JScrollPane scroll) {
            estilizarScroll(scroll);
        } else if (componente instanceof JTextField campo) {
            estilizarCampo(campo);
        } else if (componente instanceof JComboBox<?> combo) {
            estilizarCombo(combo);
        } else if (componente instanceof JButton boton
                && !(boton instanceof BotonNav)
                && !(boton instanceof BotonColor)) {
            estilizarBoton(boton);
        } else if (componente instanceof JPanel panel) {
            estilizarPanel(panel);
        }

        if (componente instanceof Container contenedor) {
            for (Component hijo : contenedor.getComponents()) {
                estilizarArbol(hijo);
            }
        }
    }

    private static void estilizarPanel(JPanel panel) {
        if (panel.getBorder() instanceof TitledBorder titulo) {
            panel.setOpaque(true);
            panel.setBackground(TARJETA);
            Border tarjeta = new LineBorder(BORDE, 1, true);
            Border rotulo = BorderFactory.createTitledBorder(
                    new EmptyBorder(0, 0, 0, 0),
                    titulo.getTitle(),
                    TitledBorder.LEFT,
                    TitledBorder.TOP,
                    SECCION,
                    GRIS_TEXTO);
            Border contenido = new EmptyBorder(2, 10, 10, 10);
            panel.setBorder(new CompoundBorder(tarjeta, new CompoundBorder(rotulo, contenido)));
        }
    }

    private static void estilizarTabla(JTable tabla) {
        tabla.setRowHeight(28);
        tabla.setFont(BASE);
        tabla.setForeground(GRIS_TEXTO);
        tabla.setShowHorizontalLines(true);
        tabla.setShowVerticalLines(false);
        tabla.setGridColor(new Color(0xEE, 0xF1, 0xF5));
        tabla.setIntercellSpacing(new Dimension(0, 1));
        tabla.setSelectionBackground(SELECCION);
        tabla.setSelectionForeground(GRIS_TEXTO);
        tabla.setFillsViewportHeight(true);

        JTableHeader encabezado = tabla.getTableHeader();
        if (encabezado != null) {
            encabezado.setReorderingAllowed(false);
            encabezado.setPreferredSize(new Dimension(0, 34));
            encabezado.setDefaultRenderer(new EncabezadoRenderer());
        }

        DefaultTableCellRenderer render = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object valor, boolean seleccionada,
                                                           boolean foco, int fila, int columna) {
                Component c = super.getTableCellRendererComponent(t, valor, seleccionada, foco, fila, columna);
                if (!seleccionada) {
                    c.setBackground(fila % 2 == 0 ? TARJETA : FILA_ALTERNA);
                    c.setForeground(GRIS_TEXTO);
                }
                setBorder(new EmptyBorder(0, 10, 0, 10));
                return c;
            }
        };
        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setCellRenderer(render);
        }
    }

    private static void estilizarCampo(JTextField campo) {
        campo.setFont(BASE);
        campo.setForeground(GRIS_TEXTO);
        campo.setBackground(Color.WHITE);
        campo.setCaretColor(GRIS_TEXTO);
        campo.setBorder(new CompoundBorder(
                new LineBorder(BORDE, 1, true),
                new EmptyBorder(5, 8, 5, 8)));
    }

    private static void estilizarCombo(JComboBox<?> combo) {
        combo.setFont(BASE);
        combo.setForeground(GRIS_TEXTO);
        combo.setBackground(Color.WHITE);
    }

    private static void estilizarBoton(JButton boton) {
        boton.setFont(BASE_BOLD);
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        boton.setFocusPainted(false);
        boton.setBackground(Color.WHITE);
        boton.setForeground(GRIS_TEXTO);
        boton.setBorder(new CompoundBorder(
                new LineBorder(BORDE, 1, true),
                new EmptyBorder(6, 14, 6, 14)));
    }

    private static void estilizarPestanas(JTabbedPane pestanas) {
        pestanas.setFont(BASE_BOLD);
        pestanas.setBackground(TARJETA);
        pestanas.setBorder(new EmptyBorder(4, 4, 4, 4));
    }

    private static void estilizarScroll(JScrollPane scroll) {
        scroll.setBorder(new LineBorder(BORDE, 1, true));
        scroll.getViewport().setBackground(TARJETA);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getHorizontalScrollBar().setUnitIncrement(16);
    }

    /** Genera el icono cuadrado de la aplicación (para la barra de tareas y barra superior). */
    public static BufferedImage iconoAplicacion(int tamano) {
        try (java.io.InputStream is = EstiloUI.class.getResourceAsStream("/imagenes/NESTLE.png")) {
            if (is != null) {
                BufferedImage original = javax.imageio.ImageIO.read(is);
                if (original != null) {
                    BufferedImage escalado = new BufferedImage(tamano, tamano, BufferedImage.TYPE_INT_ARGB);
                    Graphics2D g = escalado.createGraphics();
                    g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                    g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g.drawImage(original, 0, 0, tamano, tamano, null);
                    g.dispose();
                    return escalado;
                }
            }
        } catch (Exception ignored) {
            // Si falla la carga del recurso, se usa el icono generado por defecto.
        }
        BufferedImage imagen = new BufferedImage(tamano, tamano, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = imagen.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(ROJO);
        g.fillRoundRect(1, 1, tamano - 2, tamano - 2, tamano / 4, tamano / 4);
        g.setColor(Color.WHITE);
        g.setFont(new Font(FAMILIA, Font.BOLD, (int) (tamano * 0.55)));
        FontMetrics fm = g.getFontMetrics();
        String texto = "N";
        int x = (tamano - fm.stringWidth(texto)) / 2;
        int y = (tamano - fm.getHeight()) / 2 + fm.getAscent();
        g.drawString(texto, x, y);
        g.dispose();
        return imagen;
    }

    /** Genera un avatar circular con la inicial del usuario. */
    public static ImageIcon iconoAvatar(String inicial, int tamano) {
        BufferedImage imagen = new BufferedImage(tamano, tamano, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = imagen.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(new Color(255, 255, 255, 45));
        g.fillOval(0, 0, tamano - 1, tamano - 1);
        g.setColor(new Color(255, 255, 255, 220));
        g.setFont(new Font(FAMILIA, Font.BOLD, (int) (tamano * 0.42)));
        FontMetrics fm = g.getFontMetrics();
        String texto = inicial == null || inicial.isBlank() ? "?" : inicial.substring(0, 1).toUpperCase();
        int x = (tamano - fm.stringWidth(texto)) / 2;
        int y = (tamano - fm.getHeight()) / 2 + fm.getAscent();
        g.drawString(texto, x, y);
        g.dispose();
        return new ImageIcon(imagen);
    }

    /** Encabezado oscuro para las tablas. */
    private static final class EncabezadoRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable tabla, Object valor, boolean seleccionada,
                                                       boolean foco, int fila, int columna) {
            JLabel etiqueta = (JLabel) super.getTableCellRendererComponent(
                    tabla, valor, seleccionada, foco, fila, columna);
            etiqueta.setOpaque(true);
            etiqueta.setBackground(GRIS_OSCURO);
            etiqueta.setForeground(Color.WHITE);
            etiqueta.setFont(BASE_BOLD);
            etiqueta.setHorizontalAlignment(SwingConstants.LEFT);
            etiqueta.setBorder(new EmptyBorder(0, 10, 0, 10));
            return etiqueta;
        }
    }
}
