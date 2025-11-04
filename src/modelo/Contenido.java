package modelo;

import java.time.LocalDateTime;

public abstract class Contenido implements IPublicable {
    private String id;
    private String titulo;
    private String cuerpo;
    private String categoria;
    private String etiqueta;
    private LocalDateTime fechaCreacion;
    private String autor; 

    public Contenido(String id, String titulo, String cuerpo, String categoria, String etiqueta, String autor) {
        this.id = id;
        this.titulo = titulo;
        this.cuerpo = cuerpo;
        this.categoria = categoria;
        this.etiqueta = etiqueta;
        this.fechaCreacion = LocalDateTime.now(); 
        this.autor = autor;
    }

    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getCuerpo() { return cuerpo; }
    public String getCategoria() { return categoria; }
    public String getEtiqueta() { return etiqueta; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public String getAutor() { return autor; }

    public abstract String generarResumen();
}