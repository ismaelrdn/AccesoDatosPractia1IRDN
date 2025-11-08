package com.utad.videojuegos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL  = "jdbc:postgresql://localhost:5432/videojuegos";
    private static final String USER = "postgres";
    private static final String PASS = "731569"; // <-- cámbiala por la tuya

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
