package com.prog11.princ;

import com.prog11.bbdd.ConnectionDB;
import com.prog11.bbdd.PropietariosDAO;
import com.prog11.bbdd.VehiculosDAO;
import java.sql.Connection;
import java.util.ArrayList;


/**
 * Clase Principal de Conexion de Bases de Datos Usando la base de datos
 * Concesionario. Haremos prueba con el manejo de base de datos. Los siguientes
 * son las pruebas a realizar: 
 * 1.- Insertar varios vehículos y propietarios. 
 * 2.- Listar todos los vehículos. 
 * 3.- Actualizar propietario de un vehículo. 
 * 4.- Listar todos los vehículos. 
 * 5.- Eliminar un vehículo que exista. 
 * 6.- Eliminar un vehículo que no exista. 
 * 7.- Listar todos los vehículos. 
 * 8.- Listar los vehículos de una marca. 
 * 9.- Listar todos los vehículos de un propietario.
 * 10.- Eliminar un propietario con vehículos. 
 * 11.- Eliminar un propietario sin
 * vehículos.
 */
public class Prog11_Principal {

    public static void insertarPropietario(Connection con, String nombre, String dni) {
        if (!PropietariosDAO.existePropietario(con, dni)) {
            PropietariosDAO.insertarPropietario(con, nombre, dni);
        } else {
            System.out.println("Saltando insercion: El propietario: " + nombre + " ya existe.");
        }
    }

    public static void insertarVehiculo(Connection con, String mat, String marca, int kms, double precio, String desc, int idProp) {
        if (!VehiculosDAO.existeVehiculo(con, mat)) {
            VehiculosDAO.insertarVehiculo(con, mat, marca, kms, precio, desc, idProp);
        } else {
            System.out.println("Saltando insercion: El vehiculo con matricula: " + mat + " ya existe.");
        }
    }

    public static void imprimirListado(Connection con) {
        ArrayList<String> todosVehiculos = VehiculosDAO.recuperarTodosVehiculos(con);
        if (!todosVehiculos.isEmpty()) {
            for (String v : todosVehiculos) {
                System.out.println(v);
            }
        } else {
            System.out.println("No se encontraron registros que coincidan con la busqueda.");
        }
    }

    public static void imprimirListadoMarca(Connection con) {
        ArrayList<String> vehiculosMarca = VehiculosDAO.recuperarVehiculosPorMarca(con, "Ford");
        if (!vehiculosMarca.isEmpty()) {
            for (String v : vehiculosMarca) {
                System.out.println(v);
            }
        } else {
            System.out.println("No se encontraron registros que coincidan con la busqueda.");
        }
    }

    public static void imprimirListadoPropietario(Connection con) {
        ArrayList<String> vehiculosPropietario = PropietariosDAO.recuperarVehiculosPropietario(con, "12345678A");
        if (!vehiculosPropietario.isEmpty()) {
            for (String v : vehiculosPropietario) {
                System.out.println(v);
            }
        } else {
            System.out.println("No se encontraron registros que coincidan con la busqueda.");
        }
    }

    public static void main(String[] args) {
        String barra = """
                       -------------------------------------------
                       """;
        // 1. Abrimos la conexión
        Connection con = ConnectionDB.openConnection();

        if (con != null) {
            System.out.println("--- CONEXION ESTABLECIDA ---");
            System.out.println(barra);

            try {
                String dniJuan = "12345678A";
                String dniMaria = "87654321B";
                String dniPedro = "Z0987654T";
                String dniLis = "Z1237654T";
                // 1.-  Insertar varios vehículos y propietarios.
                // - Pruebas con propietarios
                System.out.println("\n1. Insertando propietarios...");
                System.out.println(barra);
                String juan_Perez = "Juan Perez";
                insertarPropietario(con, juan_Perez,    dniJuan);
                String maria_Garcia = "Maria Garcia";
                insertarPropietario(con, maria_Garcia,    dniMaria);
                insertarPropietario(con, "Pedro Perez" ,    dniPedro);
                insertarPropietario(con, "Lis Soto"    ,    dniLis);

                // - Pruebas con vehiculos
                int idJuan = PropietariosDAO.obtenerIdPorDni(con, dniJuan);
                int idMaria = PropietariosDAO.obtenerIdPorDni(con, dniMaria);
                int idPedro = PropietariosDAO.obtenerIdPorDni(con, dniPedro);
                int idLis = PropietariosDAO.obtenerIdPorDni(con, dniLis);
                System.out.println("\n-- Insertando vehiculos...");
                System.out.println(barra);
                insertarVehiculo(con, "1234BBB", "Seat", 50000, 12000.50, "Modelo Leon.Coche en buen estado", idJuan);
                insertarVehiculo(con, "5678CCC", "Toyota", 20000, 18500.00, "Modelo  Auris. Híbrido impecable", idMaria);
                insertarVehiculo(con, "9999DDD", "Ford", 100000, 5000.00, "Modelo Fiesta. Ideal para ciudad", idJuan);
                insertarVehiculo(con, "1234TRE", "Ford", 60000, 8000.00, "Modelo Focus. Ideal para ciudad", idPedro);
                insertarVehiculo(con, "1234JDZ", "Kia", 50000, 12000.50, "Modelo Sportage. Suv familiar", idLis);
                insertarVehiculo(con, "4321JDZ", "Tesla", 3000, 120000.00, "Modelo Cybertruck. Pick-up todoterreno", idLis);

                // 2.-  Listar todos los vehículos.
                System.out.println("\n2. Listado de todos los vehiculos y sus propietarios:");
                System.out.println(barra);
                imprimirListado(con);

                // 3.-  Actualizar propietario de un vehículo.
                String mat = "1234JDZ";
                System.out.println("\n3. Actualizando propietario del Kia Sportage (" + mat +") a Maria Garcia(ID:" + idMaria +").");
                System.out.println(barra);
                actualizoCorrectamente(con, idMaria, mat);
                
                mat = "4321JDZ";
                System.out.println("\n3. Actualizando propietario del Tesla CyberTruck (" + mat + ") a Pedro Perez(ID:" + idPedro +").");
                System.out.println(barra);
                actualizoCorrectamente(con, idPedro, mat);
                              

                // 4.-  Listar todos los vehículos.
                System.out.println("\n4. Listado de todos los vehiculos y sus propietarios:");
                System.out.println(barra);
                imprimirListado(con);

                // 5.- Eliminar un vehículo que exista. 
                String matricula = "1234BBB";
                System.out.println("\n5. Eliminando vehiculo con matricula " + matricula +".");
                
                System.out.println(barra);
                eliminoCorrectamente(con, matricula);

                // 6.- Eliminar un vehículo que no exista. 
                System.out.println("\n6. Eliminando vehiculo con matricula 2323AAA.");
                System.out.println(barra);
                int res = VehiculosDAO.eliminarVehiculo(con, "1234BBB");
                if (res == -1) {
                    System.out.println("No se elimino ningun vehiculo porque no existe");
                } else if (res == 0) {
                    System.out.println("Este mensaje no deberia aparecer en pantalla");
                }

                // 7.-  Listar todos los vehículos.
                System.out.println("\n7. Listado de todos los vehiculos y sus propietarios:");
                System.out.println(barra);
                imprimirListado(con);

                // 8.- Listar los vehículos de una marca. 
                System.out.println("\n8. Listado de todos los vehiculos de una marca: Ford");
                System.out.println(barra);
                imprimirListadoMarca(con);

                // 9.- Listar todos los vehículos de un propietario.
                System.out.println("\n9. Recuperando vehiculos de Juan Perez (DNI: 12345678A):");
                System.out.println(barra);
                imprimirListadoPropietario(con);

                // 10.- Eliminar un propietario con vehículos. 
                System.out.println("\n10. Eliminando a Pedro Perez (DNI: Z0987654T).");
                System.out.println(barra);
                PropietariosDAO.eliminarPropietario(con, "Z0987654T");

                // 11.- Eliminar un propietario sin vehículos.
                System.out.println("\n11. Eliminando a Lis Soto (DNI: Z1237654T).");
                System.out.println(barra);
                PropietariosDAO.eliminarPropietario(con, "Z1237654T");

                System.out.println("\n");
                System.out.println("Quedan vehiculos en la base de datos?");
                System.out.println(barra);
                imprimirListado(con);
            } catch (Exception e) {
                System.out.println("Error durante la ejecución: " + e.getMessage());
            } finally {
                // Cierro la conexión siempre
                ConnectionDB.closeConnection(con);
                System.out.println(barra);
                System.out.println("\n--- CONEXION CERRADA ---");
                System.out.println(barra);
            }
        } else {
            System.out.println("No se pudo iniciar el programa: Fallo en la conexion.");
        }
    }

    public static void eliminoCorrectamente(Connection con, String matricula) {
        int exitoso =VehiculosDAO.eliminarVehiculo(con, matricula);
        if (exitoso==0){
            System.out.println("Vehiculo con matricula " + matricula + " eliminado exitosamente");
        } else {
            System.out.println("Vehiculo con matricula " + matricula + " no se pudo eliminar");
        }
    }

    public static void actualizoCorrectamente(Connection con, int idMaria, String matricula) {
        int actualizado = VehiculosDAO.actualizarPropietario(con, matricula, idMaria);
        if (actualizado==0){
            System.out.println("Vehiculo actualizado correctamente");
        } else {
            System.out.println("Vehiculo no se pudo actualizar");
        }
    }
}
