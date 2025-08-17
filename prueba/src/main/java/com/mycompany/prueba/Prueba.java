

package com.mycompany.prueba;

import java.util.List;
import java.util.Scanner;



/**
 *
 * @author Samara Cruz
 */
public class Prueba {
    
    private static UsuarioDAO usuarioDAO = new UsuarioDAO();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("    SISTEMA DE GESTIÓN DE USUARIOS");
        System.out.println("    Evidencia: GA7-220501096-AA2-EV01");
        System.out.println("=".repeat(60));
        
        // Probar conexión primero
        if (probarConexion()) {
            mostrarMenu();
        } else {
            System.out.println("No se pudo establecer conexión con la base de datos.");
            System.out.println("Verifique que MySQL esté ejecutándose y que la base de datos 'evidencia' exista.");
        }
        
        scanner.close();
    }
    
    private static boolean probarConexion() {
        System.out.println("Probando conexión a la base de datos...");
        try {
            TestConexion.main(new String[]{});
            return true;
        } catch (Exception e) {
            System.err.println("Error de conexión: " + e.getMessage());
            return false;
        }
    }
    
    private static void mostrarMenu() {
        int opcion = 0;
        
        do {
            System.out.println("\n" + "=".repeat(40));
            System.out.println("           MENÚ PRINCIPAL");
            System.out.println("=".repeat(40));
            System.out.println("1. Insertar nuevo usuario");
            System.out.println("2. Mostrar todos los usuarios");
            System.out.println("3. Buscar usuario por ID");
            System.out.println("4. Buscar usuarios por nombre");
            System.out.println("5. Actualizar usuario");
            System.out.println("6. Eliminar usuario");
            System.out.println("7. Crear tabla usuarios (si no existe)");
            System.out.println("0. Salir");
            System.out.println("=".repeat(40));
            System.out.print("Seleccione una opción: ");
            
            try {
                opcion = Integer.parseInt(scanner.nextLine());
                
                switch (opcion) {
                    case 1:
                        insertarUsuario();
                        break;
                    case 2:
                        mostrarTodosLosUsuarios();
                        break;
                    case 3:
                        buscarUsuarioPorId();
                        break;
                    case 4:
                        buscarUsuariosPorNombre();
                        break;
                    case 5:
                        actualizarUsuario();
                        break;
                    case 6:
                        eliminarUsuario();
                        break;
                    case 7:
                        crearTablaUsuarios();
                        break;
                    case 0:
                        System.out.println("¡Gracias por usar el sistema!");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente nuevamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un número válido.");
            }
            
        } while (opcion != 0);
    }
    
    private static void insertarUsuario() {
        System.out.println("\n--- INSERTAR NUEVO USUARIO ---");
        
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Celular: ");
        String celular = scanner.nextLine();
        
        System.out.print("Correo: ");
        String correo = scanner.nextLine();
        
        Usuario usuario = new Usuario(nombre, celular, correo);
        
        if (usuarioDAO.insertarUsuario(usuario)) {
            System.out.println("✓ Usuario insertado exitosamente.");
        } else {
            System.out.println("✗ Error al insertar el usuario.");
        }
    }
    
    private static void mostrarTodosLosUsuarios() {
        System.out.println("\n--- LISTA DE USUARIOS ---");
        
        List<Usuario> usuarios = usuarioDAO.obtenerTodosLosUsuarios();
        
        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados.");
        } else {
            System.out.printf("%-5s %-20s %-15s %-30s%n", "ID", "NOMBRE", "CELULAR", "CORREO");
            System.out.println("-".repeat(75));
            
            for (Usuario usuario : usuarios) {
                System.out.printf("%-5d %-20s %-15s %-30s%n",
                    usuario.getId(),
                    usuario.getNombre(),
                    usuario.getCelular(),
                    usuario.getCorreo()
                );
            }
        }
    }
    
    private static void buscarUsuarioPorId() {
        System.out.println("\n--- BUSCAR USUARIO POR ID ---");
        
        System.out.print("Ingrese el ID del usuario: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            Usuario usuario = usuarioDAO.obtenerUsuarioPorId(id);
            
            if (usuario != null) {
                System.out.println("Usuario encontrado:");
                System.out.println("ID: " + usuario.getId());
                System.out.println("Nombre: " + usuario.getNombre());
                System.out.println("Celular: " + usuario.getCelular());
                System.out.println("Correo: " + usuario.getCorreo());
            } else {
                System.out.println("No se encontró un usuario con el ID " + id);
            }
        } catch (NumberFormatException e) {
            System.out.println("ID debe ser un número válido.");
        }
    }
    
    private static void buscarUsuariosPorNombre() {
        System.out.println("\n--- BUSCAR USUARIOS POR NOMBRE ---");
        
        System.out.print("Ingrese el nombre a buscar: ");
        String nombre = scanner.nextLine();
        
        List<Usuario> usuarios = usuarioDAO.buscarUsuariosPorNombre(nombre);
        
        if (usuarios.isEmpty()) {
            System.out.println("No se encontraron usuarios con ese nombre.");
        } else {
            System.out.printf("%-5s %-20s %-15s %-30s%n", "ID", "NOMBRE", "CELULAR", "CORREO");
            System.out.println("-".repeat(75));
            
            for (Usuario usuario : usuarios) {
                System.out.printf("%-5d %-20s %-15s %-30s%n",
                    usuario.getId(),
                    usuario.getNombre(),
                    usuario.getCelular(),
                    usuario.getCorreo()
                );
            }
        }
    }
    
    private static void actualizarUsuario() {
        System.out.println("\n--- ACTUALIZAR USUARIO ---");
        
        System.out.print("Ingrese el ID del usuario a actualizar: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            Usuario usuario = usuarioDAO.obtenerUsuarioPorId(id);
            
            if (usuario != null) {
                System.out.println("Usuario actual: " + usuario);
                
                System.out.print("Nuevo nombre (actual: " + usuario.getNombre() + "): ");
                String nombre = scanner.nextLine();
                if (!nombre.trim().isEmpty()) {
                    usuario.setNombre(nombre);
                }
                
                System.out.print("Nuevo celular (actual: " + usuario.getCelular() + "): ");
                String celular = scanner.nextLine();
                if (!celular.trim().isEmpty()) {
                    usuario.setCelular(celular);
                }
                
                System.out.print("Nuevo correo (actual: " + usuario.getCorreo() + "): ");
                String correo = scanner.nextLine();
                if (!correo.trim().isEmpty()) {
                    usuario.setCorreo(correo);
                }
                
                if (usuarioDAO.actualizarUsuario(usuario)) {
                    System.out.println("✓ Usuario actualizado exitosamente.");
                } else {
                    System.out.println("✗ Error al actualizar el usuario.");
                }
            } else {
                System.out.println("No se encontró un usuario con el ID " + id);
            }
        } catch (NumberFormatException e) {
            System.out.println("ID debe ser un número válido.");
        }
    }
    
    private static void eliminarUsuario() {
        System.out.println("\n--- ELIMINAR USUARIO ---");
        
        System.out.print("Ingrese el ID del usuario a eliminar: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            Usuario usuario = usuarioDAO.obtenerUsuarioPorId(id);
            
            if (usuario != null) {
                System.out.println("Usuario a eliminar: " + usuario);
                System.out.print("¿Está seguro? (s/N): ");
                String confirmacion = scanner.nextLine();
                
                if (confirmacion.toLowerCase().startsWith("s")) {
                    if (usuarioDAO.eliminarUsuario(id)) {
                        System.out.println("✓ Usuario eliminado exitosamente.");
                    } else {
                        System.out.println("✗ Error al eliminar el usuario.");
                    }
                } else {
                    System.out.println("Operación cancelada.");
                }
            } else {
                System.out.println("No se encontró un usuario con el ID " + id);
            }
        } catch (NumberFormatException e) {
            System.out.println("ID debe ser un número válido.");
        }
    }
    
    private static void crearTablaUsuarios() {
        System.out.println("\n--- CREAR TABLA USUARIOS ---");
        
        String sql = """
            CREATE TABLE IF NOT EXISTS usuarios (
                id INT AUTO_INCREMENT PRIMARY KEY,
                nombre VARCHAR(100) NOT NULL,
                celular VARCHAR(20),
                correo VARCHAR(100)
            )
        """;
        
        try (var con = Database.getConnection();
             var st = con.createStatement()) {
            
            st.executeUpdate(sql);
            System.out.println("✓ Tabla 'usuarios' creada o ya existe.");
            
        } catch (Exception e) {
            System.err.println("✗ Error al crear la tabla: " + e.getMessage());
        }
    }

}
