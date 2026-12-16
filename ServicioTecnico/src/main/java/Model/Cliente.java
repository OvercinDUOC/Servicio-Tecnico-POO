/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import static Controller.Conexion.conectar;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;


/**
 *
 * @author yutug
 */
public class Cliente {
    
    public static void select() {
        String sql = "SELECT id_cliente, rut, nombre, apellido, telefono, correo, direccion FROM cliente";
        try (Connection con = conectar(); Statement stmt = con.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("--- TODOS LOS REGISTROS ---");
            while (rs.next()) {
                int id = rs.getInt("id_cliente");
                String rut = rs.getString("rut");
                String nombre = rs.getString("nombre");
                String apellido = rs.getString("apellido");
                String telefono = rs.getString("telefono");
                String correo = rs.getString("correo");
                String direccion = rs.getString("direccion");
                System.out.println("ID: " + id + " | Rut: " + rut + " | Nombre: " + nombre
                        + " | Apellido: " + apellido + " | Telefono: " + telefono + " | Correo: " + correo + " | Direccion: " + direccion);
            }
        } catch (SQLException e) {
            System.err.println("Error en select: " + e.getMessage());
        }
    }

    public static String selectId(int idBuscado) {
        String sql = "SELECT id_cliente, rut, nombre, apellido, telefono, correo, direccion FROM cliente WHERE id_cliente = ?";
        try (Connection con = conectar(); PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, idBuscado);
            try (ResultSet rs = pstmt.executeQuery()) {
                System.out.println("--- RESULTADO DE BÚSQUEDA (ID: " + idBuscado + ") ---");
                if (rs.next()) {
                    int id = rs.getInt("id_cliente");
                    String rut = rs.getString("rut");
                    String nombre = rs.getString("nombre");
                    String apellido = rs.getString("apellido");
                    String telefono = rs.getString("telefono");
                    String correo = rs.getString("correo");
                    String direccion = rs.getString("direccion");
                    System.out.println("ID: " + id + " | Rut: " + rut + " | Nombre: " + nombre
                            + " | Apellido: " + apellido + " | Telefono: " + telefono + " | Correo: " + correo + " | Direccion: " + direccion);
                    return "ID: " + id + " | Rut: " + rut + " | Nombre: " + nombre
                            + " | Apellido: " + apellido + " | Telefono: " + telefono + " | Correo: " + correo + " | Direccion: " + direccion;
                } else {
                    System.out.println("No se encontró ningún registro con el ID " + idBuscado);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en selectId: " + e.getMessage());
        }
        return "No se han encontrado registro con ese ID";
    }

    public static String insertCliente(String rut, String nombre, String apellido, String telefono, String correo, String direccion) {
        String sql = "INSERT INTO cliente (rut, nombre, apellido, telefono, correo, direccion) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = conectar(); PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, rut);
            pstmt.setString(2, nombre);
            pstmt.setString(3, apellido);
            pstmt.setString(4, telefono);
            pstmt.setString(5, correo);
            pstmt.setString(6, direccion);
            int filasAfectadas = pstmt.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Registro insertado correctamente: " + nombre);
                return "Cliente registrado con éxito: " + nombre;
            }
        } catch (SQLException e) {
            System.err.println("Error en insert: " + e.getMessage());
            return "Error al registrar Cliente: " + e.getMessage();
        }
        return "No se pudo insertar el registro";
    }

    public static String borraPorId(int idBuscado) {
        String sql = "DELETE FROM cliente WHERE id_cliente = ?";
        try (Connection con = conectar(); PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, idBuscado);
            int filasAfectadas = pstmt.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Registro con ID " + idBuscado + " eliminado.");
                return "Registro Eliminado";
            } else {
                System.out.println("No se encontró ningún registro con el ID " + idBuscado);
            }
        } catch (SQLException e) {
            System.err.println("Error en borraPorId: " + e.getMessage());
            return "Error al eliminar el registro: " + e.getMessage();
        }
        return "No se han encontrado registros con ese ID";
    }

    public static boolean actualizarCliente(int id, String rut, String nombre, String apellido,
            String telefono, String correo, String direccion) {
        String sql = "UPDATE cliente SET rut = ?, nombre = ?, apellido = ?, telefono = ?, correo = ?, direccion = ? WHERE id_cliente = ?";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, rut);
            pstmt.setString(2, nombre);
            pstmt.setString(3, apellido);
            pstmt.setString(4, telefono);
            pstmt.setString(5, correo);
            pstmt.setString(6, direccion);
            pstmt.setInt(7, id);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar cliente: " + e.getMessage());
            return false;
        }
    }

    public static void listarCliente( JTable tabla ) {
        // 1. Obtenemos el modelo de la JTable y limpiamos las filas anteriores
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        // 2. Consulta SQL sin WHERE para traer todos los registros
        String sql = "SELECT id_cliente, rut, nombre, apellido, telefono, correo, direccion FROM cliente";
        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            // 3. Recorremos cada fila devuelta por la base de datos
            while (rs.next()) {
                Object[] fila = new Object[7];
                fila[0] = rs.getInt("id_cliente");
                fila[1] = rs.getString("rut");
                fila[2] = rs.getString("nombre");
                fila[3] = rs.getString("apellido");
                fila[4] = rs.getString("telefono");
                fila[5] = rs.getString("correo");
                fila[6] = rs.getString("direccion");

                // Agregamos la fila completa a la tabla visual
                modelo.addRow(fila);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar clientes: " + e.getMessage());
        }
    }
}

