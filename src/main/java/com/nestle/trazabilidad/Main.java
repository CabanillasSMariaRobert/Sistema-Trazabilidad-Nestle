package com.nestle.trazabilidad;

import com.nestle.trazabilidad.controller.ControladorLogin;
import com.nestle.trazabilidad.view.LoginView;
import com.nestle.trazabilidad.view.estilo.EstiloUI;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        EstiloUI.aplicarTema();
        SwingUtilities.invokeLater(Main::mostrarLogin);
    }

    /** Abre la pantalla de inicio de sesión. También se usa al cerrar sesión. */
    public static void mostrarLogin() {
        LoginView login = new LoginView();
        new ControladorLogin(login);
        login.setVisible(true);
    }
}
