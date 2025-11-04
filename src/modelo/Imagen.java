package modelo;

public class Imagen extends Contenido {
    private int resolucionX;
    private int resolucionY;

    public Imagen(String id, String titulo, String cuerpo, String categoria, String etiqueta, String autor, int resolucionX, int resolucionY) {
        super(id, titulo, cuerpo, categoria, etiqueta, autor);
        this.resolucionX = resolucionX;
        this.resolucionY = resolucionY;
    }

    @Override
    public void publicar() {
        System.out.println("Imagen '" + getTitulo() + "' subida y optimizada. Resolución: " + resolucionX + "x" + resolucionY);
    }

    @Override
    public void visualizar() {
        System.out.println("Mostrando imagen en miniatura: " + getTitulo() + " (Resolución original: " + resolucionX + "x" + resolucionY + ")");
    }

    @Override
    public String generarResumen() {
        return "Tipo: Imagen, Título: " + getTitulo() + ", Autor: " + getAutor() + ", Resolución: " + resolucionX + "x" + resolucionY;
    }
}