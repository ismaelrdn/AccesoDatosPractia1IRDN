package com.utad.videojuegos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JuegoDAO {

    private static final String CREATE_TABLE_SQL = """
        CREATE TABLE IF NOT EXISTS juegos(
            id SERIAL PRIMARY KEY,
            titulo              VARCHAR(200) NOT NULL,
            plataforma          VARCHAR(100) NOT NULL,
            genero              VARCHAR(80),
            anio                INT,
            desarrollador       VARCHAR(120),
            editor              VARCHAR(120),
            esEdicionEspecial   BOOLEAN,
            estado              VARCHAR(40),
            valorEstimado       NUMERIC(10,2),
            notas               TEXT
        );
        """;

    private static final String INSERT_SQL = """
        INSERT INTO juegos(titulo, plataforma, genero, anio, desarrollador, editor,
                           esEdicionEspecial, estado, valorEstimado, notas)
        VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

    private static final String SELECT_ALL_SQL = """
        SELECT * FROM juegos ORDER BY id
        """;

    public void crearTablaSiNoExiste() throws SQLException {
        try (Connection c = ConexionBD.conectar();
             Statement st = c.createStatement()) {
            st.execute(CREATE_TABLE_SQL);
        }
    }

    public int insertar(Juego j) throws SQLException {
        try (Connection c = ConexionBD.conectar();
             PreparedStatement ps = c.prepareStatement(INSERT_SQL)) {
            ps.setString(1, j.getTitulo());
            ps.setString(2, j.getPlataforma());
            ps.setString(3, j.getGenero());
            if (j.getAnio() == null) ps.setNull(4, Types.INTEGER); else ps.setInt(4, j.getAnio());
            ps.setString(5, j.getDesarrollador());
            ps.setString(6, j.getEditor());
            ps.setObject(7, j.getEsEdicionEspecial(), Types.BOOLEAN);
            ps.setString(8, j.getEstado());
            if (j.getValorEstimado() == null) ps.setNull(9, Types.NUMERIC); else ps.setDouble(9, j.getValorEstimado());
            ps.setString(10, j.getNotas());
            return ps.executeUpdate();
        }
    }

    public int insertarLote(List<Juego> juegos) throws SQLException {
        int count = 0;
        try (Connection c = ConexionBD.conectar();
             PreparedStatement ps = c.prepareStatement(INSERT_SQL)) {
            for (Juego j : juegos) {
                ps.setString(1, j.getTitulo());
                ps.setString(2, j.getPlataforma());
                ps.setString(3, j.getGenero());
                if (j.getAnio() == null) ps.setNull(4, Types.INTEGER); else ps.setInt(4, j.getAnio());
                ps.setString(5, j.getDesarrollador());
                ps.setString(6, j.getEditor());
                ps.setObject(7, j.getEsEdicionEspecial(), Types.BOOLEAN);
                ps.setString(8, j.getEstado());
                if (j.getValorEstimado() == null) ps.setNull(9, Types.NUMERIC); else ps.setDouble(9, j.getValorEstimado());
                ps.setString(10, j.getNotas());
                ps.addBatch();
            }
            int[] res = ps.executeBatch();
            for (int r : res) if (r >= 0) count += r;
        }
        return count;
    }

    public List<Juego> listarTodos() throws SQLException {
        List<Juego> out = new ArrayList<>();
        try (Connection c = ConexionBD.conectar();
             PreparedStatement ps = c.prepareStatement(SELECT_ALL_SQL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Juego j = new Juego();
                j.setTitulo(rs.getString("titulo"));
                j.setPlataforma(rs.getString("plataforma"));
                j.setGenero(rs.getString("genero"));
                j.setAnio(rs.getInt("anio"));
                j.setDesarrollador(rs.getString("desarrollador"));
                j.setEditor(rs.getString("editor"));
                j.setEsEdicionEspecial(rs.getBoolean("esEdicionEspecial"));
                j.setEstado(rs.getString("estado"));
                j.setValorEstimado(rs.getDouble("valorEstimado"));
                j.setNotas(rs.getString("notas"));
                out.add(j);
            }
        }
        return out;
    }
}
