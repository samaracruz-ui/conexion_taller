/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prueba;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Samara Cruz
 */
public class Database {
    
    // Ajusta si tu puerto/credenciales son distintos
    private static final String URL =
        "jdbc:mysql://localhost:3306/evidencia?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = ""; // vacío si no tienes clave

    private Database() {} // evitar instanciación

    /** Devuelve una conexión JDBC lista para usar. */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
    
    
}
