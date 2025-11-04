package modelo;

public class Usuario {
    private String nombreUsuario;
    private String rol; 

    public Usuario(String nombreUsuario, String rol) {
        this.nombreUsuario = nombreUsuario;
        this.rol = rol;
    }

    public String getNombreUsuario() { return nombreUsuario; }
    public String getRol() { return rol; }

    public boolean puedePublicar() {
        return false; 
    }

    public boolean puedeEliminar() {
        return false; 
    }

    public boolean puedeCrearEditar() {
        return true; 
    }
}