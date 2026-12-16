/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import static Controller.Conexion.conectar;

/**
 *
 * @author yutug
 */
public class Equipo {
     public static void select() {
        String sql = "SELECT id_equipo, id_cliente, tipo_equipo, marca, modelo, numero_serie, descripcion FROM equipo";
        try (Connection con = conectar();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("--- TODOS LOS REGISTROS ---");
            while (rs.next()) {
                int id_equipo = rs.getInt("id_equipo");
                int id_cliente = rs.getInt("id_cliente");
                String tipo = rs.getString("tipo_equipo");
                String marca = rs.getString("marca");
                String modelo = rs.getString("modelo");
                String num_serie = rs.getString("numero_serie");
                String desc = rs.getString("descripcion");
                System.out.println("ID_Equipo: " + id_equipo + " | ID_Cliente: "+id_cliente+" | Tipo: " + tipo +
                        " | Marca: "+marca+" | Modelo: "+modelo+" | Numero Serie: " + num_serie+" | Descripcion: "+desc);
            }
        } catch (SQLException e) {
            System.err.println("Error en select: " + e.getMessage());
        }
    }

        public static String selectId(int idBuscado) {
        String sql = "SELECT id_equipo, id_cliente, tipo_equipo, marca, modelo, numero_serie, descripcion FROM equipo WHERE id_equipo=?";
        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, idBuscado);
            try (ResultSet rs = pstmt.executeQuery()) {
                System.out.println("--- RESULTADO DE BÚSQUEDA (ID: " + idBuscado + ") ---");
                if (rs.next()) {
                    int id_equipo = rs.getInt("id_equipo");
                    int id_cliente = rs.getInt("id_cliente");
                    String tipo = rs.getString("tipo_equipo");
                    String marca = rs.getString("marca");
                    String modelo = rs.getString("modelo");
                    String num_serie = rs.getString("numero_serie");
                    String desc = rs.getString("descripcion");
                    System.out.println("ID_Equipo: " + id_equipo + " | ID_Cliente: "+id_cliente+" | Tipo: " + tipo +
                        " | Marca: "+marca+" | Modelo: "+modelo+" | Numero Serie: " + num_serie+" | Descripcion: "+desc);
                   return "ID_Equipo: " + id_equipo + " | ID_Cliente: "+id_cliente+" | Tipo: " + tipo +
                        " | Marca: "+marca+" | Modelo: "+modelo+" | Numero Serie: " + num_serie+" | Descripcion: "+desc;
                } else {
                    System.out.println("No se encontró ningún registro con el ID " + idBuscado);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en selectId: " + e.getMessage());
        }
        return "No se han encontrado registro con ese ID";
    }

        public static String insertEquipo(int id_cliente,String tipo, String marca, String modelo, String num_serie, String descripcion) {
        String sql = "INSERT INTO equipo (id_cliente, tipo_equipo, marca, modelo, numero_serie, descripcion) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, id_cliente);
            pstmt.setString(2, tipo);
            pstmt.setString(3, marca);
            pstmt.setString(4, modelo);
            pstmt.setString(5, num_serie);
            pstmt.setString(6, descripcion);
        int filasAfectadas = pstmt.executeUpdate();
        if (filasAfectadas > 0) {
            System.out.println("Registro insertado correctamente: " + num_serie);
            return "Equipo registrado con éxito: " + marca + " " + modelo;
        }
        } catch (SQLException e) {
            System.err.println("Error en insert: " + e.getMessage());
            return "Error al registrar Equipo: " + e.getMessage();
        }
        return "No se pudo insertar el registro";
        }

  public static String borraPorId(int idBuscado) {
    String sql = "DELETE FROM equipo WHERE id_equipo = ?";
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

    public static boolean actualizarEquipo(int id, int idCliente, String tipo, String marca,
            String modelo, String numSerie, String descripcion) {
        String sql = "UPDATE equipo SET id_cliente = ?, tipo_equipo = ?, marca = ?, modelo = ?, numero_serie = ?, descripcion = ? WHERE id_equipo = ?";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, idCliente);
            pstmt.setString(2, tipo);
            pstmt.setString(3, marca);
            pstmt.setString(4, modelo);
            pstmt.setString(5, numSerie);
            pstmt.setString(6, descripcion);
            pstmt.setInt(7, id);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar equipo: " + e.getMessage());
            return false;
        }
    }

    public static void listarEquipo( JTable tabla ) {
        // 1. Obtenemos el modelo de la JTable y limpiamos las filas anteriores
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        // 2. Consulta SQL sin WHERE para traer todos los registros
        String sql = "SELECT id_equipo, id_cliente, tipo_equipo, marca, modelo, numero_serie, descripcion FROM equipo";
        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            // 3. Recorremos cada fila devuelta por la base de datos
            while (rs.next()) {
                Object[] fila = new Object[7];
                fila[0] = rs.getInt("id_equipo");
                fila[1] = rs.getInt("id_cliente");
                fila[2] = rs.getString("tipo_equipo");
                fila[3] = rs.getString("marca");
                fila[4] = rs.getString("modelo");
                fila[5] = rs.getString("numero_serie");
                fila[6] = rs.getString("descripcion");

                // Agregamos la fila completa a la tabla visual
                modelo.addRow(fila);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar equipos: " + e.getMessage());
        }
    }
}
