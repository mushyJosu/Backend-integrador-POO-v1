package com.critlight.critlight;

import io.javalin.Javalin;
import com.critlight.critlight.config.DatabaseConfig;

public class Critlight {

    public static void main(String[] args) {

        // 1. Crear la instancia de Javalin en el puerto 8080
        Javalin app = Javalin.create(config -> {
            // Permitir peticiones desde el frontend React
            config.bundledPlugins.enableCors(cors -> {
                cors.addRule(it -> {
                    it.anyHost();
                });
            });
        }).start(8080);

        // 2. Endpoint de prueba para verificar que el servidor funciona
        app.get("/", ctx -> {
            ctx.result("CRITLIGHT API funcionando correctamente");
        });

        app.get("/api/health", ctx -> {
            ctx.json("{\"status\": \"ok\", \"mensaje\": \"API de CRITLIGHT activa\"}");
        });

        System.out.println("Servidor iniciado en http://localhost:8080");

        // AGREGA ESTO AQUÍ ↓
        try {
            DatabaseConfig.getDataSource().getConnection();
            System.out.println("BD conectada correctamente");
        } catch (Exception e) {
            System.out.println("Error conectando a la BD: " + e.getMessage());
        }

    }  // ← cierre del main
}      // ← cierre de la clase