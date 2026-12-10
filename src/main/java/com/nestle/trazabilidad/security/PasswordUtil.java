package com.nestle.trazabilidad.security;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

/**
 * Utilidades para el manejo de contraseñas.
 *
 * <p>El sistema almacena las contraseñas como hash SHA-256 en hexadecimal. Los
 * datos semilla ya usan ese formato (por ejemplo, "123456" corresponde a
 * {@code 8d969eef...}).</p>
 */
public final class PasswordUtil {

    private static final String PATRON_HASH = "^[a-fA-F0-9]{64}$";

    private PasswordUtil() {
    }

    /** Calcula el hash SHA-256 de un texto y lo devuelve en minúsculas hexadecimales. */
    public static String sha256(String texto) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = digest.digest(texto.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder(bytes.length * 2);
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("El algoritmo SHA-256 no está disponible", e);
        }
    }

    /** Indica si el valor recibido ya tiene forma de hash SHA-256 hexadecimal. */
    public static boolean esHashSha256(String valor) {
        return valor != null && valor.matches(PATRON_HASH);
    }

    /**
     * Devuelve el valor listo para almacenarse: si aún es texto plano, lo hashea;
     * si ya es un hash, lo normaliza a minúsculas.
     */
    public static String normalizar(String valor) {
        if (valor == null || valor.isBlank()) {
            return valor;
        }
        return esHashSha256(valor) ? valor.toLowerCase(Locale.ROOT) : sha256(valor);
    }

    /**
     * Comprueba una contraseña escrita por el usuario contra el valor almacenado.
     * Acepta tanto hashes SHA-256 como valores en texto plano (compatibilidad con
     * registros antiguos creados antes de aplicar el hash).
     */
    public static boolean coinciden(String textoPlano, String almacenado) {
        if (textoPlano == null || almacenado == null || almacenado.isBlank()) {
            return false;
        }
        if (esHashSha256(almacenado)) {
            return sha256(textoPlano).equalsIgnoreCase(almacenado);
        }
        return textoPlano.equals(almacenado);
    }
}
