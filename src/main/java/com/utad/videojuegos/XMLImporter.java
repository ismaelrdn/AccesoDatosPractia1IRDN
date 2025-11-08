package com.utad.videojuegos;

import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class XMLImporter {

    public static List<Juego> leer(String rutaXml) throws Exception {
        List<Juego> lista = new ArrayList<>();
        DocumentBuilderFactory f = DocumentBuilderFactory.newInstance();
        DocumentBuilder b = f.newDocumentBuilder();
        Document doc = b.parse(new File(rutaXml));
        doc.getDocumentElement().normalize();

        NodeList juegos = doc.getElementsByTagName("juego");
        for (int i = 0; i < juegos.getLength(); i++) {
            Node n = juegos.item(i);
            if (n.getNodeType() == Node.ELEMENT_NODE) {
                Element e = (Element) n;
                Juego j = new Juego(
                        text(e, "titulo"),
                        text(e, "plataforma"),
                        text(e, "genero"),
                        toInt(text(e, "año")),
                        text(e, "desarrollador"),
                        text(e, "editor"),
                        toBool(text(e, "esEdicionEspecial")),
                        text(e, "estado"),
                        toDouble(text(e, "valorEstimado")),
                        text(e, "notas")
                );
                lista.add(j);
            }
        }
        return lista;
    }

    private static String text(Element e, String tag) {
        NodeList nl = e.getElementsByTagName(tag);
        if (nl.getLength() == 0) return null;
        Node n = nl.item(0);
        return n == null ? null : n.getTextContent().trim();
    }

    private static Integer toInt(String s) {
        try { return s == null || s.isBlank() ? null : Integer.parseInt(s.trim()); }
        catch (Exception ex) { return null; }
    }

    private static Double toDouble(String s) {
        try { return s == null || s.isBlank() ? null : Double.parseDouble(s.trim()); }
        catch (Exception ex) { return null; }
    }

    private static Boolean toBool(String s) {
        try { return s == null ? null : Boolean.parseBoolean(s.trim()); }
        catch (Exception ex) { return null; }
    }
}
