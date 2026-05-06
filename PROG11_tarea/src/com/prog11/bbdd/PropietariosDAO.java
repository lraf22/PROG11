package com.prog11.bbdd;

import java.sql.*;
import java.util.ArrayList;

/**
 * Clase DAO para la gestión de la tabla Propietarios. Se define como clase
 * estática (constructor privado) para centralizar el acceso a datos.
 */
public class PropietariosDAO {

    // Constructor privado para evitar que se instancie la clase
    private PropietariosDAO() {
    }

    /**
     * Método para insertar un nuevo propietario en la base de datos.
     *
     * @param con
     * @param nombre
     * @param dni
     * @return 0 si la inserción es correcta, -1 si ocurre un error (ej. DNI
     * duplicado).
     */
    public static int insertarPropietario(Connection con, String nombre, String dni) {
        String sql = "INSERT INTO Propietarios (nombre_prop, dni_prop) VALUES (?, ?)";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, nombre);
            pstmt.setString(2, dni);
            pstmt.executeUpdate();
            return 0;
        } catch (SQLException e) {
            return -1;
        }
    }

    /**
     * Método para recuperar una lista de vehículos asociados a un propietario
     * específico mediante su DNI.
     *
     * @param con
     * @param dni
     * @return ArrayList de Strings con la información de los vehículos o null
     * en caso de error.
     */
    public static ArrayList<String> recuperarVehiculosPropietario(Connection con, String dni) {
        ArrayList<String> lista = new ArrayList<>();
        String sql = "SELECT v.mat_veh, v.marca_veh, v.kms_veh, v.precio_veh FROM Vehiculos v "
                + "JOIN Propietarios p ON v.id_prop = p.id_prop WHERE p.dni_prop = ?";
        // Uso de try-with-resources para asegurar el cierre automático del PreparedStatement
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, dni);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                lista.add(String.format("Matricula: %s, Marca: %s, Kms: %d, Precio: %.2f",
                        rs.getString("mat_veh"), rs.getString("marca_veh"),
                        rs.getInt("kms_veh"), rs.getDouble("precio_veh")));
            }
            return lista;
        } catch (SQLException e) {
            return null;
        }
    }

    /**
     * Método para eliminar un propietario de la tabla según su DNI. Nota: Si la
     * BD tiene ON DELETE CASCADE, se borrarán también sus vehículos. (Como es
     * mi caso, que fue configurada así por mi parte)
     *
     * @param con
     * @param dni
     * @return El número de filas eliminadas (1 si tuvo éxito, 0 si no existía
     * el DNI).
     */
    public static int eliminarPropietario(Connection con, String dni) {
        String sql = "DELETE FROM Propietarios WHERE dni_prop = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, dni);
            return pstmt.executeUpdate();
        } catch (SQLException e) {
            return 0;
        }
    }

    /**
     * Método para consultar propietario con dni
     *
     * @param con
     * @param dni
     * @return true si existe, false en caso contrario
     */
    public static boolean existePropietario(Connection con, String dni) {
        String sql = "SELECT 1 FROM Propietarios WHERE dni_prop = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, dni);
            ResultSet rs = pstmt.executeQuery();
            return rs.next(); // Si hay un resultado, es que ya existe
        } catch (SQLException e) {
            return false;
        }
    }

    public static int obtenerIdPorDni(Connection con, String dni) {
        String sql = "SELECT id_prop FROM propietarios WHERE dni_prop = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, dni);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("id_prop");
            }
        } catch (SQLException e) {
            System.out.println("Error al recuperar ID: " + e.getMessage());
        }
        return -1; // Devolvemos -1 si no lo encuentra
    }

}
