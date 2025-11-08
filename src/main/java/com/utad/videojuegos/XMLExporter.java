package com.utad.videojuegos;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.List;

public class XMLExporter {

    public static int exportar(String rutaSalida, List<Juego> juegos) throws Exception {
        DocumentBuilderFactory f = DocumentBuilderFactory.newInstance();
        DocumentBuilder b = f.newDocumentBuilder();
        Document doc = b.newDocument();

        Element root = doc.createElement("juegos");
        doc.appendChild(root);

        for (Juego j : juegos) {
            Element e = doc.createElement("juego");

            append(doc, e, "titulo", j.getTitulo());
            append(doc, e, "plataforma", j.getPlataforma());
            append(doc, e, "genero", j.getGenero());
            append(doc, e, "año", j.getAnio() == null ? null : String.valueOf(j.getAnio()));
            append(doc, e, "desarrollador", j.getDesarrollador());
            append(doc, e, "editor", j.getEditor());
            append(doc, e, "esEdicionEspecial", j.getEsEdicionEspecial() == null ? null : String.valueOf(j.getEsEdicionEspecial()));
            append(doc, e, "estado", j.getEstado());
            append(doc, e, "valorEstimado", j.getValorEstimado() == null ? null : String.valueOf(j.getValorEstimado()));
            append(doc, e, "notas", j.getNotas());

            root.appendChild(e);
        }

        Transformer t = TransformerFactory.newInstance().newTransformer();
        t.setOutputProperty(OutputKeys.INDENT, "yes");
        t.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
        t.transform(new DOMSource(doc), new StreamResult(new File(rutaSalida)));

        return juegos.size();
    }

    private static void append(Document doc, Element parent, String tag, String value) {
        Element child = doc.createElement(tag);
        if (value != null) child.setTextContent(value);
        parent.appendChild(child);
    }
}

