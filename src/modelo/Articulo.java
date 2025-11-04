package modelo;

public class Articulo extends Contenido {
    private int numeroPalabras;

    public Articulo(String id, String titulo, String cuerpo, String categoria, String etiqueta, String autor, int numeroPalabras) {
        super(id, titulo, cuerpo, categoria, etiqueta, autor);
        this.numeroPalabras = numeroPalabras;
    }

    @Override
    public void publicar() {
        System.out.println("Artículo '" + getTitulo() + "' publicado en formato de texto. Palabras: " + numeroPalabras);
    }

    @Override
    public void visualizar() {
        System.out.println("Visualizando el Artículo: " + getTitulo() + " (Contenido truncado: " + getCuerpo().substring(0, Math.min(getCuerpo().length(), 50)) + "...)");
    }

    @Override
    public String generarResumen() {
        return "Tipo: Artículo, Título: " + getTitulo() + ", Autor: " + getAutor() + ", Categoría: " + getCategoria() + ", Palabras: " + numeroPalabras;
    }
}