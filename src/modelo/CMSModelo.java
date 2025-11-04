package modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CMSModelo {
    private List<Contenido> contenidos;
    private List<Usuario> usuarios;

    public CMSModelo() {
        this.contenidos = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        usuarios.add(new Administrador("admin_ega"));
        usuarios.add(new Editor("editor_jefe"));
    }

    public void agregarContenido(Contenido contenido) {
        this.contenidos.add(contenido);
    }

    public boolean eliminarContenido(String id) {
        return contenidos.removeIf(c -> c.getId().equals(id));
    }

    public Contenido obtenerContenido(String id) {
        return contenidos.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void publicarContenido(Contenido contenido) {
        if (contenido != null) {
            contenido.publicar(); 
        }
    }

    public List<Contenido> buscarPorTipo(String tipo) {
        return contenidos.stream()
                .filter(c -> c.getClass().getSimpleName().equalsIgnoreCase(tipo))
                .collect(Collectors.toList());
    }

    public List<Contenido> buscarPorCategoria(String categoria) {
        return contenidos.stream()
                .filter(c -> c.getCategoria().equalsIgnoreCase(categoria))
                .collect(Collectors.toList());
    }

    public List<String> generarReporteContenidos() {
        return contenidos.stream()
                .map(Contenido::generarResumen) 
                .collect(Collectors.toList());
    }

    public Usuario obtenerUsuario(String nombreUsuario) {
        return usuarios.stream()
                .filter(u -> u.getNombreUsuario().equals(nombreUsuario))
                .findFirst()
                .orElse(null);
    }
}