package com.nestle.trazabilidad.controller;

import com.nestle.trazabilidad.security.SesionActual;
import com.nestle.trazabilidad.view.LoginView;
import com.nestle.trazabilidad.view.VentanaPrincipal;

import javax.swing.*;
import java.util.List;

/** Controla la navegación, los permisos por rol y el cierre de sesión. */
public class ControladorPrincipal extends ControladorBase {

    public static final String PANEL_ALERTAS = "alertas";
    public static final String PANEL_LOTES = "lotes";
    public static final String PANEL_TRAZABILIDAD = "trazabilidad";
    public static final String PANEL_PRODUCTOS = "productos";
    public static final String PANEL_CONTROLES = "controles";
    public static final String PANEL_DESVIACIONES = "desviaciones";
    public static final String PANEL_DISTRIBUCIONES = "distribuciones";
    public static final String PANEL_RETIROS = "retiros";
    public static final String PANEL_RECLAMOS = "reclamos";
    public static final String PANEL_USUARIOS = "usuarios";
    public static final String PANEL_BITACORAS = "bitacoras";

    private final VentanaPrincipal vista;

    public ControladorPrincipal(VentanaPrincipal vista) {
        this.vista = vista;

        for (Navegacion navegacion : navegaciones()) {
            navegacion.boton().addActionListener(
                    e -> abrir(navegacion.panel(), navegacion.cargar()));
        }

        vista.getBtnCerrarSesion().addActionListener(e -> cerrarSesion());

        aplicarPermisos();
        SwingUtilities.invokeLater(this::mostrarInicial);
    }

    private List<Navegacion> navegaciones() {
        return List.of(
                new Navegacion(vista.getBtnAlertas(), PANEL_ALERTAS,
                        () -> vista.getControladorAlertas().cargarAlertas()),
                new Navegacion(vista.getBtnLotes(), PANEL_LOTES,
                        () -> vista.getControladorLotes().cargarLotes()),
                new Navegacion(vista.getBtnTrazabilidad(), PANEL_TRAZABILIDAD,
                        () -> vista.getControladorTrazabilidad().cargarLotes()),
                new Navegacion(vista.getBtnProductos(), PANEL_PRODUCTOS,
                        () -> vista.getControladorProductos().cargarProductos()),
                new Navegacion(vista.getBtnControles(), PANEL_CONTROLES,
                        () -> vista.getControladorControles().cargarControles()),
                new Navegacion(vista.getBtnDesviaciones(), PANEL_DESVIACIONES,
                        () -> vista.getControladorDesviaciones().cargarDesviaciones()),
                new Navegacion(vista.getBtnDistribuciones(), PANEL_DISTRIBUCIONES,
                        () -> vista.getControladorDistribuciones().cargarDistribuciones()),
                new Navegacion(vista.getBtnRetiros(), PANEL_RETIROS,
                        () -> vista.getControladorRetiros().cargarRetiros()),
                new Navegacion(vista.getBtnReclamos(), PANEL_RECLAMOS,
                        () -> vista.getControladorReclamos().cargarReclamos()),
                new Navegacion(vista.getBtnUsuarios(), PANEL_USUARIOS,
                        () -> vista.getControladorUsuarios().cargarDatos()),
                new Navegacion(vista.getBtnBitacoras(), PANEL_BITACORAS,
                        () -> vista.getControladorBitacoras().cargarBitacoras())
        );
    }

    /** Muestra u oculta cada módulo según los permisos del rol autenticado. */
    private void aplicarPermisos() {
        vista.getBtnAlertas().setVisible(autorizado("CU-06", "CU-07", "CU-11"));
        vista.getBtnLotes().setVisible(autorizado("CU-02"));
        vista.getBtnTrazabilidad().setVisible(autorizado("CU-03"));
        vista.getBtnProductos().setVisible(autorizado("CU-01"));
        vista.getBtnControles().setVisible(autorizado("CU-04"));
        vista.getBtnDesviaciones().setVisible(autorizado("CU-05"));
        vista.getBtnDistribuciones().setVisible(autorizado("CU-08"));
        vista.getBtnRetiros().setVisible(autorizado("CU-09"));
        vista.getBtnReclamos().setVisible(autorizado("CU-10", "CU-11"));
        vista.getBtnUsuarios().setVisible(autorizado("CU-12"));
        // La bitácora es de solo lectura y está disponible para todos los roles.
        vista.getBtnBitacoras().setVisible(true);

        vista.getControladorAlertas().aplicarPermisos();
        vista.ocultarGruposVacios();
    }

    private void mostrarInicial() {
        for (Navegacion navegacion : navegaciones()) {
            if (navegacion.boton().isVisible()) {
                abrir(navegacion.panel(), navegacion.cargar());
                return;
            }
        }
    }

    private void abrir(String panel, Runnable cargar) {
        vista.mostrarPanel(panel);
        cargar.run();
    }

    private void cerrarSesion() {
        int opcion = JOptionPane.showConfirmDialog(
                vista,
                "¿Desea cerrar la sesión actual?",
                "Cerrar sesión",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (opcion != JOptionPane.YES_OPTION) {
            return;
        }

        SesionActual.cerrar();
        vista.dispose();

        LoginView login = new LoginView();
        new ControladorLogin(login);
        login.setVisible(true);
    }

    private boolean autorizado(String... permisos) {
        return SesionActual.tienePermiso(permisos);
    }

    private record Navegacion(JButton boton, String panel, Runnable cargar) {
    }
}
