package com.nestle.trazabilidad.security;

import com.nestle.trazabilidad.entity.UsuarioEntity;

import java.util.Set;

/**
 * Resultado de una autenticación exitosa: el usuario, el nombre de su rol y los
 * códigos de permiso (CU-01 .. CU-12) que tiene asignados.
 */
public record SesionUsuario(UsuarioEntity usuario, String rol, Set<String> permisos) {

    public boolean tienePermiso(String codigo) {
        return permisos != null && codigo != null && permisos.contains(codigo);
    }
}
