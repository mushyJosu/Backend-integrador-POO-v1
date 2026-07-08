/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.critlight.critlight.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import javax.sql.DataSource;

/**
 *
 * @author josue-mushy
 */
public class DatabaseConfig {

    // Esta variable guarda el pool de conexiones
    // "static" significa que existe una sola instancia para toda la app
    private static HikariDataSource dataSource;

    // Método que configura y devuelve el pool de conexiones
    public static DataSource getDataSource() {

        if (dataSource == null) {

            HikariConfig config = new HikariConfig();

            // Dónde está MySQL y qué BD usar
            config.setJdbcUrl("jdbc:mysql://localhost:3306/CRITLIGHT" +
                "?useSSL=false" +
                "&serverTimezone=UTC" +
                "&allowPublicKeyRetrieval=true" +
                "&characterEncoding=UTF-8");

            // Credenciales — cámbialas por las tuyas
            config.setUsername("root");
            config.setPassword("MushySecs.2604!");

            // Configuración del pool
            config.setMaximumPoolSize(10);   // máximo 10 conexiones simultáneas
            config.setMinimumIdle(2);        // mínimo 2 conexiones siempre listas
            config.setConnectionTimeout(30000); // esperar máx 30seg por conexión
            config.setPoolName("CritlightPool");

            dataSource = new HikariDataSource(config);
            System.out.println("Conexión a MySQL establecida correctamente");
        }

        return dataSource;
    }
}
