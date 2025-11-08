package com.utad.videojuegos;

public class Juego {
    private String titulo;
    private String plataforma;
    private String genero;
    private Integer anio;
    private String desarrollador;
    private String editor;
    private Boolean esEdicionEspecial;
    private String estado;
    private Double valorEstimado;
    private String notas;

    public Juego() {}

    public Juego(String titulo, String plataforma, String genero, Integer anio,
                 String desarrollador, String editor, Boolean esEdicionEspecial,
                 String estado, Double valorEstimado, String notas) {
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.genero = genero;
        this.anio = anio;
        this.desarrollador = desarrollador;
        this.editor = editor;
        this.esEdicionEspecial = esEdicionEspecial;
        this.estado = estado;
        this.valorEstimado = valorEstimado;
        this.notas = notas;
    }

    // Getters y setters
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getPlataforma() { return plataforma; }
    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public Integer getAnio() { return anio; }
    public void setAnio(Integer anio) { this.anio = anio; }

    public String getDesarrollador() { return desarrollador; }
    public void setDesarrollador(String desarrollador) { this.desarrollador = desarrollador; }

    public String getEditor() { return editor; }
    public void setEditor(String editor) { this.editor = editor; }

    public Boolean getEsEdicionEspecial() { return esEdicionEspecial; }
    public void setEsEdicionEspecial(Boolean esEdicionEspecial) { this.esEdicionEspecial = esEdicionEspecial; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Double getValorEstimado() { return valorEstimado; }
    public void setValorEstimado(Double valorEstimado) { this.valorEstimado = valorEstimado; }

    public String getNotas() { return notas; }
    public void setNotas(String notas) { this.notas = notas; }

    @Override
    public String toString() {
        return "Juego{" +
                "titulo='" + titulo + '\'' +
                ", plataforma='" + plataforma + '\'' +
                ", genero='" + genero + '\'' +
                ", anio=" + anio +
                ", desarrollador='" + desarrollador + '\'' +
                ", editor='" + editor + '\'' +
                ", esEdicionEspecial=" + esEdicionEspecial +
                ", estado='" + estado + '\'' +
                ", valorEstimado=" + valorEstimado +
                ", notas='" + notas + '\'' +
                '}';
    }
}
