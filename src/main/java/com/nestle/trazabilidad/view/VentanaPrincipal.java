package com.nestle.trazabilidad.view;

import com.nestle.trazabilidad.controller.ControladorAlertas;
import com.nestle.trazabilidad.controller.ControladorBitacoras;
import com.nestle.trazabilidad.controller.ControladorControlesCalidad;
import com.nestle.trazabilidad.controller.ControladorDesviaciones;
import com.nestle.trazabilidad.controller.ControladorDistribuciones;
import com.nestle.trazabilidad.controller.ControladorLotes;
import com.nestle.trazabilidad.controller.ControladorPrincipal;
import com.nestle.trazabilidad.controller.ControladorProductos;
import com.nestle.trazabilidad.controller.ControladorReclamos;
import com.nestle.trazabilidad.controller.ControladorRetiros;
import com.nestle.trazabilidad.controller.ControladorTrazabilidad;
import com.nestle.trazabilidad.controller.ControladorUsuarios;
import com.nestle.trazabilidad.security.SesionActual;
import com.nestle.trazabilidad.view.estilo.BotonColor;
import com.nestle.trazabilidad.view.estilo.BotonNav;
import com.nestle.trazabilidad.view.estilo.EstiloUI;
import com.nestle.trazabilidad.view.paneles.PanelAlertas;
import com.nestle.trazabilidad.view.paneles.PanelBitacoras;
import com.nestle.trazabilidad.view.paneles.PanelControlesCalidad;
import com.nestle.trazabilidad.view.paneles.PanelDesviaciones;
import com.nestle.trazabilidad.view.paneles.PanelDistribuciones;
import com.nestle.trazabilidad.view.paneles.PanelLotes;
import com.nestle.trazabilidad.view.paneles.PanelProductos;
import com.nestle.trazabilidad.view.paneles.PanelReclamos;
import com.nestle.trazabilidad.view.paneles.PanelRetiros;
import com.nestle.trazabilidad.view.paneles.PanelTrazabilidad;
import com.nestle.trazabilidad.view.paneles.PanelUsuarios;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Ventana principal: navegación lateral y los 12 paneles de vista. */
public class VentanaPrincipal extends JFrame {

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contenedor = new JPanel(cardLayout);
    private final Map<String, BotonNav> botones = new LinkedHashMap<>();
    private final List<GrupoNav> grupos = new ArrayList<>();

    private final BotonNav btnAlertas = new BotonNav("Alertas sanitarias");
    private final BotonNav btnLotes = new BotonNav("Lotes");
    private final BotonNav btnTrazabilidad = new BotonNav("Trazabilidad");
    private final BotonNav btnProductos = new BotonNav("Productos");
    private final BotonNav btnControles = new BotonNav("Control de calidad");
    private final BotonNav btnDesviaciones = new BotonNav("Desviaciones");
    private final BotonNav btnDistribuciones = new BotonNav("Distribuciones");
    private final BotonNav btnRetiros = new BotonNav("Retiros");
    private final BotonNav btnReclamos = new BotonNav("Reclamos");
    private final BotonNav btnUsuarios = new BotonNav("Usuarios y roles");
    private final BotonNav btnBitacoras = new BotonNav("Bitácora");

    private final JLabel lblUsuario = new JLabel(" ");
    private final JLabel lblRol = new JLabel(" ");
    private final JLabel lblFecha = new JLabel();

    private final JButton btnCerrarSesion = new BotonColor(
            "Cerrar sesión", new Color(0x8E, 0x00, 0x12), Color.WHITE, 9);

    private final ControladorAlertas controladorAlertas;
    private final ControladorLotes controladorLotes;
    private final ControladorTrazabilidad controladorTrazabilidad;
    private final ControladorProductos controladorProductos;
    private final ControladorControlesCalidad controladorControles;
    private final ControladorDesviaciones controladorDesviaciones;
    private final ControladorDistribuciones controladorDistribuciones;
    private final ControladorRetiros controladorRetiros;
    private final ControladorReclamos controladorReclamos;
    private final ControladorUsuarios controladorUsuarios;
    private final ControladorBitacoras controladorBitacoras;

    public VentanaPrincipal() {
        setTitle("Sistema de Trazabilidad · Nestlé");
        setSize(1400, 840);
        setMinimumSize(new Dimension(1160, 700));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setIconImage(EstiloUI.iconoAplicacion(64));

        // ---- Paneles y controllers ----
        PanelAlertas panelAlertas = new PanelAlertas();
        PanelLotes panelLotes = new PanelLotes();
        PanelTrazabilidad panelTrazabilidad = new PanelTrazabilidad();
        PanelProductos panelProductos = new PanelProductos();
        PanelControlesCalidad panelControles = new PanelControlesCalidad();
        PanelDesviaciones panelDesviaciones = new PanelDesviaciones();
        PanelDistribuciones panelDistribuciones = new PanelDistribuciones();
        PanelRetiros panelRetiros = new PanelRetiros();
        PanelReclamos panelReclamos = new PanelReclamos();
        PanelUsuarios panelUsuarios = new PanelUsuarios();
        PanelBitacoras panelBitacoras = new PanelBitacoras();

        controladorAlertas = new ControladorAlertas(panelAlertas);
        controladorLotes = new ControladorLotes(panelLotes);
        controladorTrazabilidad = new ControladorTrazabilidad(panelTrazabilidad);
        controladorProductos = new ControladorProductos(panelProductos);
        controladorControles = new ControladorControlesCalidad(panelControles);
        controladorDesviaciones = new ControladorDesviaciones(panelDesviaciones);
        controladorDistribuciones = new ControladorDistribuciones(panelDistribuciones);
        controladorRetiros = new ControladorRetiros(panelRetiros);
        controladorReclamos = new ControladorReclamos(panelReclamos);
        controladorUsuarios = new ControladorUsuarios(panelUsuarios);
        controladorBitacoras = new ControladorBitacoras(panelBitacoras);

        contenedor.setBackground(EstiloUI.FONDO);
        agregarPanel(panelAlertas, ControladorPrincipal.PANEL_ALERTAS);
        agregarPanel(panelLotes, ControladorPrincipal.PANEL_LOTES);
        agregarPanel(panelTrazabilidad, ControladorPrincipal.PANEL_TRAZABILIDAD);
        agregarPanel(panelProductos, ControladorPrincipal.PANEL_PRODUCTOS);
        agregarPanel(panelControles, ControladorPrincipal.PANEL_CONTROLES);
        agregarPanel(panelDesviaciones, ControladorPrincipal.PANEL_DESVIACIONES);
        agregarPanel(panelDistribuciones, ControladorPrincipal.PANEL_DISTRIBUCIONES);
        agregarPanel(panelRetiros, ControladorPrincipal.PANEL_RETIROS);
        agregarPanel(panelReclamos, ControladorPrincipal.PANEL_RECLAMOS);
        agregarPanel(panelUsuarios, ControladorPrincipal.PANEL_USUARIOS);
        agregarPanel(panelBitacoras, ControladorPrincipal.PANEL_BITACORAS);

        // ---- Estructura visual ----
        setLayout(new BorderLayout());
        add(crearHeader(), BorderLayout.NORTH);
        add(crearSidebar(), BorderLayout.WEST);
        add(crearContenido(), BorderLayout.CENTER);
        add(crearStatusBar(), BorderLayout.SOUTH);

        registrarBotones();
        actualizarSesion();
    }

    private void agregarPanel(JPanel panel, String nombre) {
        EstiloUI.estilizarArbol(panel);
        contenedor.add(panel, nombre);
    }

    private JPanel crearHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(EstiloUI.ROJO);
        header.setBorder(new EmptyBorder(12, 22, 12, 22));

        JPanel marca = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        marca.setOpaque(false);

        JLabel logo = new JLabel("Nestlé");
        logo.setFont(new Font(EstiloUI.FAMILIA, Font.BOLD, 28));
        logo.setForeground(Color.WHITE);

        JPanel separador = new JPanel();
        separador.setBackground(new Color(255, 255, 255, 90));
        separador.setPreferredSize(new Dimension(1, 26));

        JLabel subtitulo = new JLabel("Sistema de Trazabilidad");
        subtitulo.setFont(new Font(EstiloUI.FAMILIA, Font.PLAIN, 14));
        subtitulo.setForeground(new Color(255, 220, 224));

        marca.add(logo);
        marca.add(separador);
        marca.add(subtitulo);
        header.add(marca, BorderLayout.WEST);

        JPanel sesion = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        sesion.setOpaque(false);

        JPanel datos = new JPanel();
        datos.setOpaque(false);
        datos.setLayout(new BoxLayout(datos, BoxLayout.Y_AXIS));
        lblUsuario.setFont(new Font(EstiloUI.FAMILIA, Font.BOLD, 13));
        lblUsuario.setForeground(Color.WHITE);
        lblRol.setFont(EstiloUI.PEQUENA);
        lblRol.setForeground(new Color(255, 220, 224));
        datos.add(Box.createVerticalGlue());
        datos.add(lblUsuario);
        datos.add(lblRol);
        datos.add(Box.createVerticalGlue());

        sesion.add(datos);
        sesion.add(btnCerrarSesion);
        header.add(sesion, BorderLayout.EAST);
        return header;
    }

    private JPanel crearSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(EstiloUI.GRIS_SIDEBAR);
        sidebar.setBorder(new EmptyBorder(10, 10, 16, 10));
        sidebar.setPreferredSize(new Dimension(238, 0));

        agregarGrupo(sidebar, "OPERACIÓN",
                btnAlertas, btnLotes, btnTrazabilidad, btnProductos);
        agregarGrupo(sidebar, "CALIDAD",
                btnControles, btnDesviaciones);
        agregarGrupo(sidebar, "LOGÍSTICA",
                btnDistribuciones, btnRetiros);
        agregarGrupo(sidebar, "ATENCIÓN AL CONSUMIDOR",
                btnReclamos);
        agregarGrupo(sidebar, "ADMINISTRACIÓN",
                btnUsuarios, btnBitacoras);

        sidebar.add(Box.createVerticalGlue());

        JLabel version = new JLabel("  Versión 1.0 · 2026");
        version.setFont(EstiloUI.PEQUENA);
        version.setForeground(new Color(0x7A, 0x86, 0x99));
        version.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(version);
        return sidebar;
    }

    private void agregarGrupo(JPanel sidebar, String titulo, JComponent... componentes) {
        JLabel etiqueta = new JLabel(titulo);
        etiqueta.setFont(new Font(EstiloUI.FAMILIA, Font.BOLD, 10));
        etiqueta.setForeground(new Color(0x8B, 0x95, 0xA6));
        etiqueta.setBorder(new EmptyBorder(14, 12, 6, 0));
        etiqueta.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(etiqueta);
        grupos.add(new GrupoNav(etiqueta, componentes));

        for (JComponent componente : componentes) {
            componente.setAlignmentX(Component.LEFT_ALIGNMENT);
            sidebar.add(componente);
            sidebar.add(Box.createVerticalStrut(2));
        }
    }

    private JPanel crearContenido() {
        JPanel contenido = new JPanel(new BorderLayout());
        contenido.setBackground(EstiloUI.FONDO);
        contenido.setBorder(new EmptyBorder(18, 18, 18, 18));
        contenido.add(contenedor, BorderLayout.CENTER);
        return contenido;
    }

    private JPanel crearStatusBar() {
        JPanel status = new JPanel(new BorderLayout());
        status.setBackground(Color.WHITE);
        status.setBorder(new MatteBorder(1, 0, 0, 0, EstiloUI.BORDE));
        status.setPreferredSize(new Dimension(0, 30));

        JPanel izquierda = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        izquierda.setOpaque(false);
        JLabel punto = new JLabel("●");
        punto.setForeground(EstiloUI.VERDE);
        JLabel texto = new JLabel("Sesión segura · Base de datos MySQL");
        texto.setFont(EstiloUI.PEQUENA);
        texto.setForeground(EstiloUI.GRIS_MEDIO);
        izquierda.add(punto);
        izquierda.add(texto);
        status.add(izquierda, BorderLayout.WEST);

        lblFecha.setFont(EstiloUI.PEQUENA);
        lblFecha.setForeground(EstiloUI.GRIS_MEDIO);
        lblFecha.setBorder(new EmptyBorder(0, 0, 0, 18));
        lblFecha.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        status.add(lblFecha, BorderLayout.EAST);
        return status;
    }

    private void registrarBotones() {
        botones.put(ControladorPrincipal.PANEL_ALERTAS, btnAlertas);
        botones.put(ControladorPrincipal.PANEL_LOTES, btnLotes);
        botones.put(ControladorPrincipal.PANEL_TRAZABILIDAD, btnTrazabilidad);
        botones.put(ControladorPrincipal.PANEL_PRODUCTOS, btnProductos);
        botones.put(ControladorPrincipal.PANEL_CONTROLES, btnControles);
        botones.put(ControladorPrincipal.PANEL_DESVIACIONES, btnDesviaciones);
        botones.put(ControladorPrincipal.PANEL_DISTRIBUCIONES, btnDistribuciones);
        botones.put(ControladorPrincipal.PANEL_RETIROS, btnRetiros);
        botones.put(ControladorPrincipal.PANEL_RECLAMOS, btnReclamos);
        botones.put(ControladorPrincipal.PANEL_USUARIOS, btnUsuarios);
        botones.put(ControladorPrincipal.PANEL_BITACORAS, btnBitacoras);
    }

    /** Refresca los datos del usuario autenticado en la barra superior. */
    public void actualizarSesion() {
        String nombre = SesionActual.getNombreCompleto();
        lblUsuario.setText(nombre.isBlank() ? "Invitado" : nombre);
        lblRol.setText(SesionActual.getRolLegible());
    }

    public void mostrarPanel(String nombre) {
        cardLayout.show(contenedor, nombre);
        marcarActivo(nombre);
    }

    public void marcarActivo(String nombre) {
        for (Map.Entry<String, BotonNav> entrada : botones.entrySet()) {
            entrada.getValue().setActivo(entrada.getKey().equals(nombre));
        }
    }

    /** Oculta los títulos de sección que quedaron sin botones visibles. */
    public void ocultarGruposVacios() {
        for (GrupoNav grupo : grupos) {
            boolean visible = false;
            for (JComponent componente : grupo.componentes()) {
                if (componente.isVisible()) {
                    visible = true;
                    break;
                }
            }
            grupo.etiqueta().setVisible(visible);
        }
    }

    private record GrupoNav(JLabel etiqueta, JComponent[] componentes) {
    }

    public JButton getBtnAlertas() { return btnAlertas; }
    public JButton getBtnLotes() { return btnLotes; }
    public JButton getBtnTrazabilidad() { return btnTrazabilidad; }
    public JButton getBtnProductos() { return btnProductos; }
    public JButton getBtnControles() { return btnControles; }
    public JButton getBtnDesviaciones() { return btnDesviaciones; }
    public JButton getBtnDistribuciones() { return btnDistribuciones; }
    public JButton getBtnRetiros() { return btnRetiros; }
    public JButton getBtnReclamos() { return btnReclamos; }
    public JButton getBtnUsuarios() { return btnUsuarios; }
    public JButton getBtnBitacoras() { return btnBitacoras; }
    public JButton getBtnCerrarSesion() { return btnCerrarSesion; }

    public ControladorAlertas getControladorAlertas() { return controladorAlertas; }
    public ControladorLotes getControladorLotes() { return controladorLotes; }
    public ControladorTrazabilidad getControladorTrazabilidad() { return controladorTrazabilidad; }
    public ControladorProductos getControladorProductos() { return controladorProductos; }
    public ControladorControlesCalidad getControladorControles() { return controladorControles; }
    public ControladorDesviaciones getControladorDesviaciones() { return controladorDesviaciones; }
    public ControladorDistribuciones getControladorDistribuciones() { return controladorDistribuciones; }
    public ControladorRetiros getControladorRetiros() { return controladorRetiros; }
    public ControladorReclamos getControladorReclamos() { return controladorReclamos; }
    public ControladorUsuarios getControladorUsuarios() { return controladorUsuarios; }
    public ControladorBitacoras getControladorBitacoras() { return controladorBitacoras; }
}
