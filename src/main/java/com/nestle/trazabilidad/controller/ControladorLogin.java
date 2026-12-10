package com.nestle.trazabilidad.controller;

import com.nestle.trazabilidad.security.SesionActual;
import com.nestle.trazabilidad.security.SesionUsuario;
import com.nestle.trazabilidad.service.AutenticacionService;
import com.nestle.trazabilidad.service.ServiceFactory;
import com.nestle.trazabilidad.view.LoginView;
import com.nestle.trazabilidad.view.VentanaPrincipal;

import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Optional;

/** Controla el inicio y cierre de sesión y la apertura de la ventana principal. */
public class ControladorLogin {

    private final LoginView vista;
    private final AutenticacionService servicio = ServiceFactory.autenticacion();

    public ControladorLogin(LoginView vista) {
        this.vista = vista;

        vista.getBtnIngresar().addActionListener(e -> ingresar());
        vista.getBtnSalir().addActionListener(e -> salir());
        vista.getTxtPassword().addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    ingresar();
                }
            }
        });

        SwingUtilities.invokeLater(() -> vista.getTxtUsuario().requestFocusInWindow());
    }

    private void ingresar() {
        String usuario = vista.getTxtUsuario().getText().trim();
        String clave = new String(vista.getTxtPassword().getPassword());
        vista.limpiarError();

        if (usuario.isEmpty() || clave.isEmpty()) {
            vista.mostrarError("Ingrese usuario y contraseña.");
            return;
        }

        vista.setCargando(true);
        try {
            Optional<SesionUsuario> sesion = servicio.autenticar(usuario, clave);
            if (sesion.isEmpty()) {
                vista.setCargando(false);
                vista.mostrarError("Usuario o contraseña incorrectos, o usuario inactivo.");
                vista.limpiarPassword();
                return;
            }

            SesionActual.iniciar(sesion.get());
            vista.dispose();
            abrirVentanaPrincipal();
        } catch (Exception e) {
            vista.setCargando(false);
            e.printStackTrace();
            vista.mostrarError(mensajeAmigable(e));
        }
    }

    private void abrirVentanaPrincipal() {
        VentanaPrincipal ventana = new VentanaPrincipal();
        new ControladorPrincipal(ventana);
        ventana.setVisible(true);
    }

    private void salir() {
        SesionActual.cerrar();
        vista.dispose();
        System.exit(0);
    }

    private String mensajeAmigable(Exception e) {
        String mensaje = e.getMessage() == null ? "" : e.getMessage();
        if (mensaje.contains("Falta configurar")) {
            return "Falta configurar la conexión. Defina DB_URL, DB_USER y DB_PASSWORD.";
        }
        if (mensaje.contains("Access denied")) {
            return "Acceso denegado a MySQL. Revise el usuario y la contraseña de la base de datos.";
        }
        if (mensaje.contains("Communications link failure") || mensaje.contains("Connection refused")) {
            return "No se pudo conectar a MySQL. Verifique que el servidor esté encendido.";
        }
        return "No se pudo iniciar sesión. " + (mensaje.isBlank() ? "" : mensaje);
    }
}
