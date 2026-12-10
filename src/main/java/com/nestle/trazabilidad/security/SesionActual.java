package com.nestle.trazabilidad.security;

import com.nestle.trazabilidad.entity.UsuarioEntity;

import java.util.Collections;
import java.util.Locale;
import java.util.Set;

/**
 * Sesión activa de la aplicación. Guarda el usuario autenticado, su rol y los
 * permisos cargados al iniciar sesión.
 */
public final class SesionActual {

    private static UsuarioEntity usuario;
    private static String rol = "";
    private static Set<String> permisos = Collections.emptySet();

    private SesionActual() {
    }

    public static void iniciar(SesionUsuario sesion) {
        if (sesion == null) {
            cerrar();
            return;
        }
        usuario = sesion.usuario();
        rol = sesion.rol() == null ? "" : sesion.rol();
        permisos = sesion.permisos() == null
                ? Collections.emptySet()
                : Set.copyOf(sesion.permisos());
    }

    public static void cerrar() {
        usuario = null;
        rol = "";
        permisos = Collections.emptySet();
    }

    public static boolean haySesion() {
        return usuario != null;
    }

    public static UsuarioEntity getUsuario() {
        return usuario;
    }

    public static Integer getIdUsuario() {
        return usuario == null ? null : usuario.getIdUsuario();
    }

    public static String getNombreCompleto() {
        if (usuario == null) {
            return "";
        }
        String nombres = usuario.getNombres() == null ? "" : usuario.getNombres().trim();
        String apellidos = usuario.getApellidos() == null ? "" : usuario.getApellidos().trim();
        return (nombres + " " + apellidos).trim();
    }

    public static String getRol() {
        return rol;
    }

    public static String getRolLegible() {
        if (rol == null || rol.isBlank()) {
            return "Sin rol";
        }
        String texto = rol.replace('_', ' ').toLowerCase(Locale.ROOT);
        return Character.toUpperCase(texto.charAt(0)) + texto.substring(1);
    }

    public static Set<String> getPermisos() {
        return permisos;
    }

    public static boolean tienePermiso(String... codigos) {
        if (codigos == null) {
            return false;
        }
        for (String codigo : codigos) {
            if (codigo != null && permisos.contains(codigo)) {
                return true;
            }
        }
        return false;
    }
}
