/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import static Controller.Conexion.conectar;

/**
 *
 * @author yutug
 */
public class OrdenReparacion {
    
    public static String selectId(int idBuscado) {
        String sql = "SELECT id_orden, id_equipo, fecha_ingreso, fecha_entrega, falla_reportada, diagnostico, estado, costo FROM orden_reparacion WHERE id_orden = ?";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            // Reemplazamos el signo '?' por el parámetro recibido
            pstmt.setInt(1, idBuscado);

            try (ResultSet rs = pstmt.executeQuery()) {
                System.out.println("--- RESULTADO DE BÚSQUEDA (ID: " + idBuscado + ") ---");
                if (rs.next()) {
                    int id = rs.getInt("id_orden");
                    int idEquipo = rs.getInt("id_equipo");
                    String fechaIngreso = rs.getString("fecha_ingreso");
                    String fechaEntrega = rs.getString("fecha_entrega");
                    String falla = rs.getString("falla_reportada");
                    String diagnostico = rs.getString("diagnostico");
                    String estado = rs.getString("estado");
                    int costo = rs.getInt("costo");

                    String texto = "ID: " + id + " | Equipo: " + idEquipo + " | Ingreso: " + fechaIngreso
                            + " | Entrega: " + fechaEntrega + " | Falla: " + falla + " | Diagnóstico: " + diagnostico
                            + " | Estado: " + estado + " | Costo: " + costo;
                    System.out.println(texto);
                    return texto;
                } else {
                    System.out.println("No se encontró ningún registro con el ID " + idBuscado);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error en selectId: " + e.getMessage());
        }
        return "No se han encontrado registro con ese ID";
    }

    public static String insertOrden(int idEquipo, String fechaIngreso, String fechaEntrega,
            String falla, String diagnostico, String estado, int costo) {
        // id_orden es autoincremental en la base de datos
        String sql = "INSERT INTO orden_reparacion (id_equipo, fecha_ingreso, fecha_entrega, falla_reportada, diagnostico, estado, costo) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            // Asignamos los valores a cada signo '?' en orden
            pstmt.setInt(1, idEquipo);
            pstmt.setString(2, fechaIngreso);
            // Si no hay fecha de entrega se guarda NULL (la orden aún no se entrega)
            pstmt.setString(3, fechaEntrega.isEmpty() ? null : fechaEntrega);
            pstmt.setString(4, falla);
            pstmt.setString(5, diagnostico);
            pstmt.setString(6, estado);
            pstmt.setInt(7, costo);

            // executeUpdate() se usa para INSERT, UPDATE y DELETE (devuelve las filas afectadas)
            int filasAfectadas = pstmt.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Orden insertada correctamente para el equipo " + idEquipo);
                return "Orden registrada con éxito para el equipo " + idEquipo;
            }

        } catch (SQLException e) {
            System.err.println("Error en insert: " + e.getMessage());
            return "Error al registrar Orden: " + e.getMessage();
        }

        return "No se pudo insertar el registro";
    }

    public static String borraPorId(int idBuscado) {
        String sql = "DELETE FROM orden_reparacion WHERE id_orden = ?";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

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

    public static boolean actualizarOrden(int id, int idEquipo, String fechaIngreso, String fechaEntrega,
            String falla, String diagnostico, String estado, int costo) {
        String sql = "UPDATE orden_reparacion SET id_equipo = ?, fecha_ingreso = ?, fecha_entrega = ?, falla_reportada = ?, diagnostico = ?, estado = ?, costo = ? WHERE id_orden = ?";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, idEquipo);
            pstmt.setString(2, fechaIngreso);
            pstmt.setString(3, fechaEntrega.isEmpty() ? null : fechaEntrega);
            pstmt.setString(4, falla);
            pstmt.setString(5, diagnostico);
            pstmt.setString(6, estado);
            pstmt.setInt(7, costo);
            pstmt.setInt(8, id);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar orden: " + e.getMessage());
            return false;
        }
    }

    public static void listarOrden( JTable tabla ) {
        // 1. Obtenemos el modelo de la JTable y limpiamos las filas anteriores
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        // 2. Consulta SQL sin WHERE para traer todos los registros
        String sql = "SELECT id_orden, id_equipo, fecha_ingreso, fecha_entrega, falla_reportada, diagnostico, estado, costo FROM orden_reparacion";
        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            // 3. Recorremos cada fila devuelta por la base de datos
            while (rs.next()) {
                Object[] fila = new Object[8];
                fila[0] = rs.getInt("id_orden");
                fila[1] = rs.getInt("id_equipo");
                fila[2] = rs.getString("fecha_ingreso");
                fila[3] = rs.getString("fecha_entrega");
                fila[4] = rs.getString("falla_reportada");
                fila[5] = rs.getString("diagnostico");
                fila[6] = rs.getString("estado");
                fila[7] = rs.getInt("costo");

                // Agregamos la fila completa a la tabla visual
                modelo.addRow(fila);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar órdenes: " + e.getMessage());
        }
    }
}
