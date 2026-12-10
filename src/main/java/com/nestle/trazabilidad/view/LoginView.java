package com.nestle.trazabilidad.view;

import com.nestle.trazabilidad.security.SesionActual;
import com.nestle.trazabilidad.view.estilo.BotonColor;
import com.nestle.trazabilidad.view.estilo.EstiloUI;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

/**
 * Ventana de inicio de sesión. Presenta la identidad visual del sistema y
 * solicita usuario y contraseña.
 */
public class LoginView extends JDialog {

    private static final BufferedImage IMAGEN_FONDO = cargarImagenFondo();

    private final JTextField txtUsuario = new JTextField();
    private final JPasswordField txtPassword = new JPasswordField();
    private final JCheckBox chkMostrar = new JCheckBox("Mostrar contraseña");
    private final JButton btnIngresar = new BotonColor("Ingresar", EstiloUI.ROJO, Color.WHITE, 12);
    private final JButton btnSalir = new JButton("Salir del sistema");
    private final JLabel lblError = new JLabel(" ");

    public LoginView() {
        super((Frame) null, "Iniciar sesión · Sistema de Trazabilidad Nestlé", true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
        setSize(960, 580);
        setLocationRelativeTo(null);
        setIconImage(EstiloUI.iconoAplicacion(64));

        JPanel raiz = new JPanel(new GridLayout(1, 2));
        raiz.add(crearPanelMarca());
        raiz.add(crearPanelFormulario());
        setContentPane(raiz);

        getRootPane().setDefaultButton(btnIngresar);
        getRootPane().registerKeyboardAction(
                e -> salir(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW);

        chkMostrar.addActionListener(e ->
                txtPassword.setEchoChar(chkMostrar.isSelected() ? (char) 0 : '•'));

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                if (!SesionActual.haySesion()) {
                    System.exit(0);
                }
            }
        });
    }

    private JPanel crearPanelMarca() {
        JPanel panel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                        RenderingHints.VALUE_INTERPOLATION_BICUBIC);

                int ancho = getWidth();
                int alto = getHeight();

                if (IMAGEN_FONDO != null) {
                    // Escala la imagen para cubrir todo el panel sin deformarla.
                    double escala = Math.max(
                            (double) ancho / IMAGEN_FONDO.getWidth(),
                            (double) alto / IMAGEN_FONDO.getHeight());
                    int anchoImagen = (int) Math.ceil(IMAGEN_FONDO.getWidth() * escala);
                    int altoImagen = (int) Math.ceil(IMAGEN_FONDO.getHeight() * escala);
                    int x = (ancho - anchoImagen) / 2;
                    int y = (alto - altoImagen) / 2;
                    g2.drawImage(IMAGEN_FONDO, x, y, anchoImagen, altoImagen, this);

                    // Velo azul para mantener la legibilidad del texto blanco.
                    g2.setColor(new Color(0x08, 0x25, 0x4D, 165));
                    g2.fillRect(0, 0, ancho, alto);
                } else {
                    GradientPaint degradado = new GradientPaint(
                            0, 0, new Color(0x1E, 0x63, 0xC8),
                            ancho, alto, new Color(0x08, 0x1B, 0x36));
                    g2.setPaint(degradado);
                    g2.fillRect(0, 0, ancho, alto);
                }

                g2.setColor(new Color(255, 255, 255, 20));
                g2.fillOval(-100, alto - 240, 340, 340);
                g2.fillOval(ancho - 150, -90, 280, 280);
                g2.dispose();
            }
        };
        panel.setBorder(new EmptyBorder(46, 46, 34, 42));

        JPanel bloque = new JPanel();
        bloque.setOpaque(false);
        bloque.setLayout(new BoxLayout(bloque, BoxLayout.Y_AXIS));

        JLabel marca = new JLabel("Nestlé");
        marca.setFont(new Font(EstiloUI.FAMILIA, Font.BOLD, 46));
        marca.setForeground(Color.WHITE);
        marca.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel sistema = new JLabel("Sistema de Trazabilidad");
        sistema.setFont(new Font(EstiloUI.FAMILIA, Font.PLAIN, 20));
        sistema.setForeground(new Color(0xD4, 0xE4, 0xFF));
        sistema.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel linea = new JPanel();
        linea.setBackground(new Color(0x8A, 0xBC, 0xFF));
        linea.setMaximumSize(new Dimension(56, 3));
        linea.setPreferredSize(new Dimension(56, 3));
        linea.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel descripcion = new JLabel(
                "<html>Control de lotes, alertas sanitarias<br>y retiro de producto en tiempo real.</html>");
        descripcion.setFont(new Font(EstiloUI.FAMILIA, Font.PLAIN, 14));
        descripcion.setForeground(new Color(0xE1, 0xEC, 0xFF));
        descripcion.setAlignmentX(Component.LEFT_ALIGNMENT);

        bloque.add(marca);
        bloque.add(Box.createVerticalStrut(2));
        bloque.add(sistema);
        bloque.add(Box.createVerticalStrut(18));
        bloque.add(linea);
        bloque.add(Box.createVerticalStrut(18));
        bloque.add(descripcion);
        bloque.add(Box.createVerticalStrut(26));
        bloque.add(caracteristica("Trazabilidad por lote y punto de venta"));
        bloque.add(Box.createVerticalStrut(12));
        bloque.add(caracteristica("Alertas sanitarias y retiros preventivos"));
        bloque.add(Box.createVerticalStrut(12));
        bloque.add(caracteristica("Acceso por roles y bitácora de operaciones"));

        JPanel centro = new JPanel(new GridBagLayout());
        centro.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.weightx = 1;
        centro.add(bloque, gbc);

        panel.add(centro, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelFormulario() {
        JPanel derecho = new JPanel(new GridBagLayout());
        derecho.setBackground(Color.WHITE);
        derecho.setBorder(new EmptyBorder(40, 56, 40, 56));

        JPanel contenido = new JPanel();
        contenido.setOpaque(false);
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));
        contenido.setPreferredSize(new Dimension(340, 400));

        JLabel titulo = new JLabel("Bienvenido");
        titulo.setFont(new Font(EstiloUI.FAMILIA, Font.BOLD, 28));
        titulo.setForeground(EstiloUI.GRIS_OSCURO);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitulo = new JLabel("Ingrese sus credenciales para continuar");
        subtitulo.setFont(EstiloUI.SUBTITULO);
        subtitulo.setForeground(EstiloUI.GRIS_MEDIO);
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        contenido.add(titulo);
        contenido.add(Box.createVerticalStrut(6));
        contenido.add(subtitulo);
        contenido.add(Box.createVerticalStrut(28));

        contenido.add(etiqueta("Usuario"));
        contenido.add(Box.createVerticalStrut(6));
        estilizarCampo(txtUsuario);
        contenido.add(txtUsuario);
        contenido.add(Box.createVerticalStrut(16));

        contenido.add(etiqueta("Contraseña"));
        contenido.add(Box.createVerticalStrut(6));
        estilizarCampo(txtPassword);
        txtPassword.setEchoChar('•');
        contenido.add(txtPassword);
        contenido.add(Box.createVerticalStrut(8));

        chkMostrar.setOpaque(false);
        chkMostrar.setFont(EstiloUI.PEQUENA);
        chkMostrar.setForeground(EstiloUI.GRIS_MEDIO);
        chkMostrar.setAlignmentX(Component.LEFT_ALIGNMENT);
        chkMostrar.setFocusPainted(false);
        contenido.add(chkMostrar);
        contenido.add(Box.createVerticalStrut(4));

        lblError.setFont(EstiloUI.PEQUENA);
        lblError.setForeground(EstiloUI.ROJO);
        lblError.setAlignmentX(Component.LEFT_ALIGNMENT);
        contenido.add(lblError);
        contenido.add(Box.createVerticalStrut(16));

        btnIngresar.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnIngresar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        contenido.add(btnIngresar);
        contenido.add(Box.createVerticalStrut(10));

        btnSalir.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnSalir.setOpaque(false);
        btnSalir.setContentAreaFilled(false);
        btnSalir.setBorderPainted(false);
        btnSalir.setFocusPainted(false);
        btnSalir.setFont(EstiloUI.PEQUENA);
        btnSalir.setForeground(EstiloUI.GRIS_MEDIO);
        btnSalir.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnSalir.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        contenido.add(btnSalir);

        derecho.add(contenido, new GridBagConstraints());
        return derecho;
    }

    /** Fila de característica con una barra de acento vertical (sin íconos). */
    private JPanel caracteristica(String texto) {
        JPanel fila = new JPanel();
        fila.setOpaque(false);
        fila.setLayout(new BoxLayout(fila, BoxLayout.X_AXIS));
        fila.setAlignmentX(Component.LEFT_ALIGNMENT);
        fila.setMaximumSize(new Dimension(360, 20));

        JPanel barra = new JPanel();
        barra.setBackground(new Color(0x8A, 0xBC, 0xFF));
        barra.setPreferredSize(new Dimension(3, 14));
        barra.setMinimumSize(new Dimension(3, 14));
        barra.setMaximumSize(new Dimension(3, 14));

        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font(EstiloUI.FAMILIA, Font.PLAIN, 13));
        etiqueta.setForeground(new Color(0xE1, 0xEC, 0xFF));

        fila.add(barra);
        fila.add(Box.createHorizontalStrut(10));
        fila.add(etiqueta);
        fila.add(Box.createHorizontalGlue());
        return fila;
    }

    /** Carga la imagen de fondo del panel de marca desde los recursos. */
    private static BufferedImage cargarImagenFondo() {
        try (InputStream entrada = LoginView.class.getResourceAsStream("/imagenes/login-fondo.png")) {
            if (entrada != null) {
                return ImageIO.read(entrada);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    private JLabel etiqueta(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(EstiloUI.BASE_BOLD);
        etiqueta.setForeground(EstiloUI.GRIS_TEXTO);
        etiqueta.setAlignmentX(Component.LEFT_ALIGNMENT);
        return etiqueta;
    }

    private void estilizarCampo(JTextField campo) {
        campo.setFont(EstiloUI.BASE);
        campo.setForeground(EstiloUI.GRIS_TEXTO);
        campo.setBackground(Color.WHITE);
        campo.setAlignmentX(Component.LEFT_ALIGNMENT);
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        campo.setPreferredSize(new Dimension(340, 40));
        campo.setBorder(new CompoundBorder(
                new LineBorder(EstiloUI.BORDE, 1, true),
                new EmptyBorder(8, 10, 8, 10)));
    }

    public void mostrarError(String mensaje) {
        lblError.setText(mensaje == null ? " " : mensaje);
    }

    public void limpiarError() {
        lblError.setText(" ");
    }

    public void limpiarPassword() {
        txtPassword.setText("");
        txtPassword.requestFocusInWindow();
    }

    public void setCargando(boolean cargando) {
        btnIngresar.setEnabled(!cargando);
        btnIngresar.setText(cargando ? "Verificando..." : "Ingresar");
        txtUsuario.setEnabled(!cargando);
        txtPassword.setEnabled(!cargando);
        txtUsuario.setCursor(Cursor.getPredefinedCursor(
                cargando ? Cursor.WAIT_CURSOR : Cursor.TEXT_CURSOR));
    }

    private void salir() {
        SesionActual.cerrar();
        dispose();
        System.exit(0);
    }

    public JTextField getTxtUsuario() { return txtUsuario; }
    public JPasswordField getTxtPassword() { return txtPassword; }
    public JButton getBtnIngresar() { return btnIngresar; }
    public JButton getBtnSalir() { return btnSalir; }
}
