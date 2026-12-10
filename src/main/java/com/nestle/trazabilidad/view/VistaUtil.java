package com.nestle.trazabilidad.view;

import com.nestle.trazabilidad.security.SesionActual;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/** Utilidades para construir formularios y tablas de los paneles. */
public final class VistaUtil {

    private VistaUtil() {}

    /**
     * Coloca el identificador del usuario autenticado en un campo de formulario
     * y lo bloquea para evitar que se registren operaciones a nombre de otra
     * persona.
     */
    public static void precargarUsuario(JTextField campo) {
        if (campo == null) {
            return;
        }
        Integer id = SesionActual.getIdUsuario();
        if (id != null) {
            campo.setText(String.valueOf(id));
            campo.setEditable(false);
            campo.setToolTipText("Usuario autenticado en la sesión actual");
            campo.setBackground(new Color(0xF3, 0xF4, 0xF6));
        }
    }

    public static void agregarCampo(JPanel panel, GridBagConstraints gbc,
                                    int fila, int columna, String etiqueta, JComponent campo) {
        gbc.gridx = columna;
        gbc.gridy = fila;
        gbc.gridwidth = 1;
        panel.add(new JLabel(etiqueta), gbc);
        gbc.gridx = columna + 1;
        panel.add(campo, gbc);
    }

    public static DefaultTableModel modeloTabla(String[] columnas) {
        return new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    public static JPanel panelBotones(JButton... botones) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        for (JButton b : botones) panel.add(b);
        return panel;
    }

    /** Devuelve el id que va al inicio de un combo con formato "id - descripción". */
    public static Integer idDeCombo(Object valor) {
        if (valor == null) return null;
        String texto = valor.toString();
        int pos = texto.indexOf(" - ");
        if (pos <= 0) return null;
        try {
            return Integer.valueOf(texto.substring(0, pos).trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
