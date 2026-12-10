package com.nestle.trazabilidad.service;

import com.nestle.trazabilidad.dao.PermisoDAO;
import com.nestle.trazabilidad.dao.RolDAO;
import com.nestle.trazabilidad.dao.RolPermisoDAO;
import com.nestle.trazabilidad.dao.UsuarioDAO;
import com.nestle.trazabilidad.dao.implementaciones.PermisoDAOImpl;
import com.nestle.trazabilidad.dao.implementaciones.RolDAOImpl;
import com.nestle.trazabilidad.dao.implementaciones.RolPermisoDAOImpl;
import com.nestle.trazabilidad.dao.implementaciones.UsuarioDAOImpl;
import com.nestle.trazabilidad.entity.PermisoEntity;
import com.nestle.trazabilidad.entity.RolEntity;
import com.nestle.trazabilidad.entity.UsuarioEntity;
import com.nestle.trazabilidad.security.PasswordUtil;
import com.nestle.trazabilidad.security.SesionUsuario;

import java.sql.SQLException;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Servicio de autenticación. Valida las credenciales, comprueba el estado del
 * usuario y carga el rol y los permisos (CU-01 .. CU-12) asociados.
 */
public class AutenticacionService extends ServicioBase {

    private final UsuarioDAO usuarioDAO = new UsuarioDAOImpl();
    private final RolDAO rolDAO = new RolDAOImpl();
    private final RolPermisoDAO rolPermisoDAO = new RolPermisoDAOImpl();
    private final PermisoDAO permisoDAO = new PermisoDAOImpl();

    /**
     * Autentica a un usuario.
     *
     * @return la sesión con usuario, rol y permisos si las credenciales son
     *         válidas y el usuario está activo; {@link Optional#empty()} en caso
     *         contrario.
     */
    public Optional<SesionUsuario> autenticar(String userName, String password) throws SQLException {
        if (userName == null || userName.isBlank() || password == null || password.isEmpty()) {
            return Optional.empty();
        }

        return ejecutar(conexion -> {
            Optional<UsuarioEntity> encontrado = usuarioDAO.buscarPorUserName(conexion, userName.trim());
            if (encontrado.isEmpty()) {
                return Optional.empty();
            }

            UsuarioEntity usuario = encontrado.get();
            if (!usuario.isEstado() || !PasswordUtil.coinciden(password, usuario.getPasswordHash())) {
                return Optional.empty();
            }

            Integer idRol = usuario.getRol() != null ? usuario.getRol().getIdRol() : null;
            String nombreRol = "";
            Set<String> permisos = new LinkedHashSet<>();

            if (idRol != null) {
                nombreRol = rolDAO.buscarPorId(conexion, idRol)
                        .map(RolEntity::getNombre)
                        .orElse("");

                List<Integer> idsPermisos = rolPermisoDAO.listarIdsPermisosPorRol(conexion, idRol);
                Set<Integer> ids = new HashSet<>(idsPermisos);
                for (PermisoEntity permiso : permisoDAO.listarTodos(conexion)) {
                    if (permiso.getIdPermiso() != null
                            && ids.contains(permiso.getIdPermiso())
                            && permiso.getCodigo() != null) {
                        permisos.add(permiso.getCodigo());
                    }
                }
            }

            return Optional.of(new SesionUsuario(usuario, nombreRol, permisos));
        });
    }
}
