package util;

public class Validaciones {

    public static boolean esVacio(String dato) {
        return dato == null || dato.trim().isEmpty();
    }

    public static boolean correoValido(String correo) {
        return correo != null
                && correo.contains("@")
                && correo.contains(".");
    }

    public static boolean claveSegura(String clave) {
        return clave != null && clave.length() >= 4;
    }

    public static boolean idValido(int id) {
        return id > 0;
    }

    public static boolean rolValido(String rol) {

        return rol != null
                && (rol.equalsIgnoreCase("admin")
                || rol.equalsIgnoreCase("user"));
    }
}