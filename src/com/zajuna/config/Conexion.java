package com.zajuna.config;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Clase para conectar Java con MySQL usando el patrón Singleton básico.
 */
public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/zajuna_db";
    private static final String USER = "root";
    private static final String PASS = ""; 

    public static Connection conectar() {
        Connection con = null;
        try {
            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("CONEXIÓN EXITOSA A LA BD");
        } catch (Exception e) {
            System.out.println("ERROR DE CONEXIÓN: " + e.getMessage());
        }
        return con;
    }
}