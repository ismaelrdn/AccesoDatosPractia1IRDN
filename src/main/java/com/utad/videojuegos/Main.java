package com.utad.videojuegos;

import java.nio.file.Paths;
import java.sql.SQLException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        JuegoDAO dao = new JuegoDAO();

        try {
            //Crear tabla si no existe
            dao.crearTablaSiNoExiste();
            System.out.println("Tabla 'juegos' verificada o creada correctamente.");

            //Insertar algunos datos iniciales (solo la primera vez)
            insertarDatosDemo(dao);

            //Importar XML: insertar en BD
            String rutaImport = Paths.get("src", "main", "resources", "juegos_import.xml").toString();
            List<Juego> desdeXml = XMLImporter.leer(rutaImport);
            int importados = dao.insertarLote(desdeXml);
            System.out.println("Importados desde XML a BD: " + importados);

            //Exportar BD: XML
            List<Juego> todos = dao.listarTodos();
            String rutaExport = Paths.get("src", "main", "resources", "salida_juegos.xml").toString();
            int exportados = XMLExporter.exportar(rutaExport, todos);
            System.out.println("Exportados desde BD a XML: " + exportados);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void insertarDatosDemo(JuegoDAO dao) throws SQLException {
        dao.insertar(new Juego(
                "Super Mario Odyssey", "Nintendo Switch", "Plataformas", 2017,
                "Nintendo EPD", "Nintendo", false,
                "Nuevo", 49.99,
                "Incluye caja original."
        ));

        dao.insertar(new Juego(
                "The Last of Us Part II", "PS4", "Acción", 2020,
                "Naughty Dog", "Sony", true,
                "Usado", 35.00,
                "Con manual y funda metálica."
        ));

        dao.insertar(new Juego(
                "Halo Infinite", "Xbox Series X", "FPS", 2021,
                "343 Industries", "Microsoft", false,
                "Nuevo", 59.99,
                "Primera edición de lanzamiento."
        ));

        dao.insertar(new Juego(
                "Elden Ring", "PC", "RPG", 2022,
                "FromSoftware", "Bandai Namco", true,
                "Precintado", 69.95,
                "Versión coleccionista con mapa."
        ));

        dao.insertar(new Juego(
                "Spider-Man 2", "PS5", "Acción", 2023,
                "Insomniac Games", "Sony", false,
                "Nuevo", 74.99,
                "Incluye DLC de traje exclusivo."
        ));

        //Mensaje por consola para confirmar
        System.out.println("Datos insertados correctamente.");
    }
}