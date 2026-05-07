package dao;

import conexion.Conexion;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import modelo.Usuario;
import util.Validaciones;

public class UsuarioDao {

    // =========================
    // VALIDAR ADMIN
    // =========================
    public boolean esAdmin(Usuario u) {

        return u.getRol().equalsIgnoreCase("admin");
    }

    // =========================
    // REGISTRAR
    // =========================
    public void registrar(Usuario u) {

        // VALIDAR CAMPOS
        if (Validaciones.esVacio(u.getNombre())
                || Validaciones.esVacio(u.getCorreo())
                || Validaciones.esVacio(u.getClave())
                || Validaciones.esVacio(u.getRol())) {

            System.out.println("❌ Todos los campos son obligatorios");
            return;
        }

        // VALIDAR CORREO
        if (!Validaciones.correoValido(u.getCorreo())) {

            System.out.println("❌ Correo inválido");
            return;
        }

        // VALIDAR CLAVE
        if (!Validaciones.claveSegura(u.getClave())) {

            System.out.println("❌ La clave debe tener mínimo 4 caracteres");
            return;
        }

        // VALIDAR ROL
        if (!Validaciones.rolValido(u.getRol())) {

            System.out.println("❌ Solo se permite admin o user");
            return;
        }

        String verificar = "SELECT * FROM usuarios WHERE correo=?";

        try (
                PreparedStatement ps1 = Conexion.getConectar().prepareStatement(verificar)) {

            ps1.setString(1, u.getCorreo());

            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {

                System.out.println("❌ El correo ya está registrado");
                return;
            }

            String sql = "INSERT INTO usuarios(nombre, correo, clave, rol) VALUES (?, ?, ?, ?)";

            try (
                    PreparedStatement ps = Conexion.getConectar().prepareStatement(sql)) {

                ps.setString(1, u.getNombre());
                ps.setString(2, u.getCorreo());
                ps.setString(3, u.getClave());
                ps.setString(4, u.getRol());

                ps.executeUpdate();

                System.out.println("✔ Usuario registrado correctamente");
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    // =========================
    // LISTAR
    // =========================
    public void listar() {

        String sql = "SELECT * FROM usuarios";

        try (
                PreparedStatement ps = Conexion.getConectar().prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            System.out.println("\n==========================================================");
            System.out.printf("%-5s %-20s %-30s %-10s%n",
                    "ID", "NOMBRE", "CORREO", "ROL");
            System.out.println("==========================================================");

            while (rs.next()) {

                System.out.printf("%-5d %-20s %-30s %-10s%n",
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("rol"));
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    // =========================
    // ACTUALIZAR
    // =========================
    public void actualizar(Usuario u) {

        // VALIDAR ID
        if (!Validaciones.idValido(u.getId())) {

            System.out.println("❌ ID inválido");
            return;
        }

        // VALIDAR CAMPOS
        if (Validaciones.esVacio(u.getNombre())
                || Validaciones.esVacio(u.getCorreo())
                || Validaciones.esVacio(u.getClave())
                || Validaciones.esVacio(u.getRol())) {

            System.out.println("❌ Todos los campos son obligatorios");
            return;
        }

        // VALIDAR CORREO
        if (!Validaciones.correoValido(u.getCorreo())) {

            System.out.println("❌ Correo inválido");
            return;
        }

        // VALIDAR CLAVE
        if (!Validaciones.claveSegura(u.getClave())) {

            System.out.println("❌ La clave debe tener mínimo 4 caracteres");
            return;
        }

        // VALIDAR ROL
        if (!Validaciones.rolValido(u.getRol())) {

            System.out.println("❌ Rol inválido");
            return;
        }

        String sql = "UPDATE usuarios SET nombre=?, correo=?, clave=?, rol=? WHERE id=?";

        try (
                PreparedStatement ps = Conexion.getConectar().prepareStatement(sql)) {

            ps.setString(1, u.getNombre());
            ps.setString(2, u.getCorreo());
            ps.setString(3, u.getClave());
            ps.setString(4, u.getRol());
            ps.setInt(5, u.getId());

            int filas = ps.executeUpdate();

            if (filas > 0) {

                System.out.println("✔ Usuario actualizado correctamente");

            } else {

                System.out.println("❌ No existe usuario con ese ID");
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    // =========================
    // ELIMINAR
    // =========================
    public void eliminar(int id) {

        // VALIDAR ID
        if (!Validaciones.idValido(id)) {

            System.out.println("❌ ID inválido");
            return;
        }

        String sql = "DELETE FROM usuarios WHERE id=?";

        try (
                PreparedStatement ps = Conexion.getConectar().prepareStatement(sql)) {

            ps.setInt(1, id);

            int filas = ps.executeUpdate();

            if (filas > 0) {

                System.out.println("✔ Usuario eliminado");

            } else {

                System.out.println("❌ Usuario no encontrado");
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    // =========================
    // BUSCAR POR ID
    // =========================
    public Usuario buscarPorId(int id) {

        // VALIDAR ID
        if (!Validaciones.idValido(id)) {

            System.out.println("❌ ID inválido");
            return null;
        }

        Usuario u = null;

        String sql = "SELECT * FROM usuarios WHERE id=?";

        try (
                PreparedStatement ps = Conexion.getConectar().prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                u = new Usuario();

                u.setId(rs.getInt("id"));
                u.setNombre(rs.getString("nombre"));
                u.setCorreo(rs.getString("correo"));
                u.setRol(rs.getString("rol"));

            } else {

                System.out.println("❌ Usuario no encontrado");
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }

        return u;
    }

    // =========================
    // LOGIN
    // =========================
    public Usuario login(String correo, String clave) {

        // VALIDAR CAMPOS
        if (Validaciones.esVacio(correo)
                && Validaciones.esVacio(clave)) {

            System.out.println("❌ Ingrese correo y clave");
            return null;
        }

        if (Validaciones.esVacio(correo)) {

            System.out.println("❌ Ingrese correo");
            return null;
        }

        if (Validaciones.esVacio(clave)) {

            System.out.println("❌ Ingrese clave");
            return null;
        }

        // VALIDAR CORREO
        if (!Validaciones.correoValido(correo)) {

            System.out.println("❌ Correo inválido");
            return null;
        }

        Usuario u = null;

        String sql = "SELECT * FROM usuarios WHERE correo=? AND clave=?";

        try (
                PreparedStatement ps = Conexion.getConectar().prepareStatement(sql)) {

            ps.setString(1, correo);
            ps.setString(2, clave);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                u = new Usuario();

                u.setId(rs.getInt("id"));
                u.setNombre(rs.getString("nombre"));
                u.setCorreo(rs.getString("correo"));
                u.setRol(rs.getString("rol"));

            } else {

                System.out.println("❌ Credenciales incorrectas");
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }

        return u;
    }
}