package main;

import dao.UsuarioDao;
import java.util.Scanner;
import modelo.Usuario;

public class Main {

    public static void main(String[] args) {
        System.setProperty("file.encoding", "UTF-8");
        Scanner sc = new Scanner(System.in);
        UsuarioDao dao = new UsuarioDao();

        int opcion;

        do {

            System.out.println("\n=================================================");
            System.out.println("        🔐 SISTEMA DE GESTIÓN DE USUARIOS");
            System.out.println("=================================================");
            System.out.println("  1️⃣  Iniciar sesión");
            System.out.println("  2️⃣  Salir");
            System.out.println("=================================================");
            System.out.print("👉 Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                // =====================================
                // LOGIN
                // =====================================
                case 1:

                    Usuario login = new Usuario();

                    System.out.println("\n===== INICIO DE SESIÓN =====");

                    System.out.print("📧 Correo: ");
                    String correo = sc.nextLine();

                    System.out.print("🔑 Clave: ");
                    String clave = sc.nextLine();

                    Usuario user = dao.login(correo, clave);

                    // LOGIN CORRECTO
                    if (user != null) {

                        System.out.println("\n=================================");
                        System.out.println("✅ LOGIN EXITOSO");
                        System.out.println("=================================");
                        System.out.println("👤 Usuario : " + user.getNombre());
                        System.out.println("🛡️ Rol     : " + user.getRol());
                        System.out.println("=================================");

                        // =====================================
                        // PANEL ADMIN
                        // =====================================
                        if (user.getRol().equalsIgnoreCase("admin")) {

                            int adminOp;

                            do {

                                System.out.println("\n====================================");
                                System.out.println("🛡️ PANEL ADMINISTRADOR");
                                System.out.println("====================================");
                                System.out.println("1️⃣ Registrar usuario");
                                System.out.println("2️⃣ Listar usuarios");
                                System.out.println("3️⃣ Buscar usuario");
                                System.out.println("4️⃣ Actualizar usuario");
                                System.out.println("5️⃣ Eliminar usuario");
                                System.out.println("6️⃣ Cerrar sesión");
                                System.out.println("====================================");
                                System.out.print("👉 Opción: ");

                                adminOp = sc.nextInt();
                                sc.nextLine();

                                switch (adminOp) {

                                    // REGISTRAR
                                    case 1:

                                        Usuario nuevo = new Usuario();

                                        System.out.print("👤 Nombre: ");
                                        nuevo.setNombre(sc.nextLine());

                                        System.out.print("📧 Correo: ");
                                        nuevo.setCorreo(sc.nextLine());

                                        System.out.print("🔑 Clave: ");
                                        nuevo.setClave(sc.nextLine());

                                        System.out.print("🛡️ Rol (admin/user): ");
                                        nuevo.setRol(sc.nextLine());

                                        dao.registrar(nuevo);

                                        break;

                                    // LISTAR
                                    case 2:

                                        dao.listar();

                                        break;

                                    // BUSCAR
                                    case 3:

                                        System.out.print("🆔 ID: ");
                                        int idBuscar = sc.nextInt();
                                        sc.nextLine();

                                        Usuario encontrado = dao.buscarPorId(idBuscar);

                                        if (encontrado != null) {

                                            System.out.println("\n========== USUARIO ==========");
                                            System.out.println("🆔 ID      : " + encontrado.getId());
                                            System.out.println("👤 Nombre  : " + encontrado.getNombre());
                                            System.out.println("📧 Correo  : " + encontrado.getCorreo());
                                            System.out.println("🛡️ Rol     : " + encontrado.getRol());
                                            System.out.println("=============================");
                                        }

                                        break;

                                    // ACTUALIZAR
                                    case 4:

                                        Usuario actualizar = new Usuario();

                                        System.out.print("🆔 ID: ");
                                        actualizar.setId(sc.nextInt());
                                        sc.nextLine();

                                        System.out.print("👤 Nombre: ");
                                        actualizar.setNombre(sc.nextLine());

                                        System.out.print("📧 Correo: ");
                                        actualizar.setCorreo(sc.nextLine());

                                        System.out.print("🔑 Clave: ");
                                        actualizar.setClave(sc.nextLine());

                                        System.out.print("🛡️ Rol: ");
                                        actualizar.setRol(sc.nextLine());

                                        dao.actualizar(actualizar);

                                        break;

                                    // ELIMINAR
                                    case 5:

                                        System.out.print("🆔 ID a eliminar: ");
                                        int idEliminar = sc.nextInt();
                                        sc.nextLine();

                                        System.out.print("⚠️ ¿Seguro? (s/n): ");
                                        String confirmar = sc.nextLine();

                                        if (confirmar.equalsIgnoreCase("s")) {

                                            dao.eliminar(idEliminar);

                                        } else {

                                            System.out.println("❌ Eliminación cancelada");
                                        }

                                        break;

                                    // CERRAR SESIÓN
                                    case 6:

                                        System.out.println("👋 Cerrando sesión...");
                                        break;

                                    default:

                                        System.out.println("❌ Opción inválida");
                                }

                            } while (adminOp != 6);

                        } // =====================================
                        // PANEL USER
                        // =====================================
                        else {

                            int userOp;

                            do {

                                System.out.println("\n====================================");
                                System.out.println("👤 PANEL DE USUARIO");
                                System.out.println("====================================");
                                System.out.println("1️⃣ Ver mi información");
                                System.out.println("2️⃣ Actualizar mis datos");
                                System.out.println("3️⃣ Cerrar sesión");
                                System.out.println("====================================");
                                System.out.print("👉 Opción: ");

                                userOp = sc.nextInt();
                                sc.nextLine();

                                switch (userOp) {

                                    // VER INFORMACIÓN
                                    case 1:

                                        System.out.println("\n========== MI PERFIL ==========");
                                        System.out.println("🆔 ID      : " + user.getId());
                                        System.out.println("👤 Nombre  : " + user.getNombre());
                                        System.out.println("📧 Correo  : " + user.getCorreo());
                                        System.out.println("🛡️ Rol     : " + user.getRol());
                                        System.out.println("================================");

                                        break;

                                    // ACTUALIZAR DATOS
                                    case 2:

                                        Usuario actualizar = new Usuario();

                                        actualizar.setId(user.getId());

                                        System.out.print("👤 Nuevo nombre: ");
                                        actualizar.setNombre(sc.nextLine());

                                        System.out.print("📧 Nuevo correo: ");
                                        actualizar.setCorreo(sc.nextLine());

                                        System.out.print("🔑 Nueva clave: ");
                                        actualizar.setClave(sc.nextLine());

                                        actualizar.setRol(user.getRol());

                                        dao.actualizar(actualizar);

                                        break;

                                    // CERRAR SESIÓN
                                    case 3:

                                        System.out.println("👋 Cerrando sesión...");
                                        break;

                                    default:

                                        System.out.println("❌ Opción inválida");
                                }

                            } while (userOp != 3);
                        }

                    } else {

                        System.out.println("❌ Credenciales incorrectas");
                    }

                    break;

                // =====================================
                // SALIR
                // =====================================
                case 2:

                    System.out.println("\n=================================");
                    System.out.println("👋 Cerrando sistema...");
                    System.out.println("✅ Gracias por usar el sistema");
                    System.out.println("=================================");

                    break;

                default:

                    System.out.println("❌ Opción inválida");
            }

        } while (opcion != 2);

        sc.close();
    }
}
