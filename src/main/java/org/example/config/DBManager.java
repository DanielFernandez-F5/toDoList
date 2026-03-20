package org.example.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBManager {

    private static String url;
    private static String user;
    private static String password;
    private static Connection connection;

    static {
        cargarCredenciales();
    }

    private static void cargarCredenciales() {
        Properties properties = new Properties();

        try (FileInputStream fis = new FileInputStream(".env")) {
            properties.load(fis);

            url = properties.getProperty("DB_URL");
            user = properties.getProperty("DB_USER");
            password = properties.getProperty("DB_PASSWORD");

        } catch (IOException e) {
            System.err.println(">> [Error] No se pudo encontrar o leer el archivo .env");
            e.printStackTrace();
        }
    }

    public static Connection initConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(url, user, password);
            System.out.println("5. ¡Conexión a la DDBB exitosa! :)");
        }
        return connection;
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.err.println("Hay un error al cerrar la conexión a la DDBB.");
            e.printStackTrace();
        }
    }
}