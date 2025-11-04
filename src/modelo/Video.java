package modelo;

public class Video extends Contenido {
    private int duracionSegundos; 
    private String url;

    public Video(String id, String titulo, String cuerpo, String categoria, String etiqueta, String autor, int duracionSegundos, String url) {
        super(id, titulo, cuerpo, categoria, etiqueta, autor);
        this.duracionSegundos = duracionSegundos;
        this.url = url;
    }

    @Override
    public void publicar() {
        System.out.println("Video '" + getTitulo() + "' procesado y publicado en la URL: " + url);
    }

    @Override
    public void visualizar() {
        System.out.println("Cargando reproductor de video para: " + getTitulo() + " (Duración: " + duracionSegundos + " segundos)");
    }

    @Override
    public String generarResumen() {
        return "Tipo: Video, Título: " + getTitulo() + ", Autor: " + getAutor() + ", URL: " + url + ", Duración: " + duracionSegundos + "s";
    }
}