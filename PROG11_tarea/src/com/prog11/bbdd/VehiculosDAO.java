package com.prog11.bbdd;

import java.sql.*;
import java.util.ArrayList;

/**
 * Clase DAO para la gestión de la tabla Vehiculos.
 * Se define como clase estática (constructor privado) para centralizar el acceso a datos.
 */
public class VehiculosDAO {

    // Constructor privado para evitar que se instancie la clase
    private VehiculosDAO() {
    }

    /**
     * Método para insertar vehículo en la base de datos
     * @param con
     * @param mat
     * @param marca
     * @param kms
     * @param precio
     * @param desc
     * @param idProp
     * @return 0 si se inserto el vehículo, -1 en caso contrario
     */
    public static int insertarVehiculo(Connection con, String mat, String marca, int kms, double precio, String desc, int idProp) {
        String sql = "INSERT INTO Vehiculos VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, mat);
            pstmt.setString(2, marca);
            pstmt.setInt(3, kms);
            pstmt.setDouble(4, precio);
            pstmt.setString(5, desc);
            pstmt.setInt(6, idProp);
            pstmt.executeUpdate();
            return 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar vehículo: " + e.getMessage());
            return -1;
        }
    }

    /**
     * Método para actualizar vehículo con la matricula
     *
     * @param con
     * @param matricula
     * @param idProp
     * @return 0 si se actualizo el vehículo, -1 en caso contrario
     */
    public static int actualizarPropietario(Connection con, String matricula, int idProp) {
        String sql = "UPDATE Vehiculos SET id_prop = ? WHERE mat_veh = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, idProp);
            pstmt.setString(2, matricula);
            int filas = pstmt.executeUpdate();
            return filas > 0 ? 0 : -1;
        } catch (SQLException e) {
            System.out.println("Error al actualizar vehículo: " + e.getMessage());
            return -1;
        }
    }
    /**
     * Método para recuperar todos los vehículos con el dni de su dueño
     * 
     * @param con
     * @return lista de String con los vehiculos recuperados
     */
    public static ArrayList<String> recuperarTodosVehiculos(Connection con) {
        ArrayList<String> lista = new ArrayList<>();
        String sql = "SELECT v.*, p.nombre_prop FROM Vehiculos v JOIN Propietarios p ON v.id_prop = p.id_prop";
        try (Statement stmt = con.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add("Matricula: " + rs.getString("mat_veh") + ", Propietario: " + rs.getString("nombre_prop"));
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar los vehiculos: " + e.getMessage());
        }
        return lista;
    }

    /**
     * Método para recuperar todos los vehículos de la misma marca
     * 
     * @param con
     * @param marca
     * @return ArrayList de Strings con la información de los vehiculos o null en caso de error.
     */
    public static ArrayList<String> recuperarVehiculosPorMarca(Connection con, String marca) {
        ArrayList<String> lista = new ArrayList<>();
        String sql = "SELECT v.*, p.nombre_prop FROM vehiculos v JOIN propietarios p ON v.id_prop = p.id_prop WHERE v.marca_veh = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, marca);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                lista.add("Matricula: " + rs.getString("mat_veh") +
                        ", Marca: " + rs.getString("marca_veh") +
                        ", Propietario: " + rs.getString("nombre_prop"));
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar por marca: " + e.getMessage());
        }
        return lista;
    }
    
     /**
     * Método para eliminar vehículo con la matricula
     * 
     * @param con
     * @param matricula
     * @return 0 si se elimino el vehículo, -1 en caso contrario
     */
    public static int eliminarVehiculo(Connection con, String matricula){
        String sql = "DELETE FROM vehiculos WHERE mat_veh = ?";
        
        try(PreparedStatement pstmt = con.prepareStatement(sql)){
            pstmt.setString(1,matricula);
            int filas = pstmt.executeUpdate();
            return filas > 0 ? 0 : -1;
        }catch (SQLException e){
            System.out.println("Error al eliminar el vehiculo: " + e.getMessage());
            return -1;
        }
    }
    
    /**
     * Método para consultar vehículo con la matricula
     * 
     * @param con
     * @param matricula
     * @return true si existe, false en caso contrario
     */
    public static boolean existeVehiculo(Connection con, String matricula) {
    String sql = "SELECT 1 FROM vehiculos WHERE mat_veh = ?";
    try (PreparedStatement pstmt = con.prepareStatement(sql)) {
        pstmt.setString(1, matricula);
        ResultSet rs = pstmt.executeQuery();
        return rs.next(); // Si hay un resultado, es que ya existe
    } catch (SQLException e) {
        return false;
    }
}
   
}
