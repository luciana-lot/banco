/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author lucia
 */
public class Cconexion {
    public static Connection conectar() {
        String usuario = "luciana";
        String contrasena = "#3Programacion3";
        String url = "jdbc:mysql://190.165.111.181/banco";

        Connection con = null;
        try {
            con = DriverManager.getConnection(url, usuario, contrasena);
            System.out.println("conexion correcta");
        } catch (Exception e) {
            System.out.println("Conexión incorrecta");
        }
        return con;
    }
}
