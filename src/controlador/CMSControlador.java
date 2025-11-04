package controlador;

import java.util.List;
import modelo.*;
import vista.CMSVista;

public class CMSControlador {
    private CMSModelo modelo;
    private CMSVista vista;
    private Usuario usuarioActual;

    public CMSControlador(CMSModelo modelo, CMSVista vista, String nombreUsuario) {
        this.modelo = modelo;
        this.vista = vista;
        this.usuarioActual = modelo.obtenerUsuario(nombreUsuario); 

        if (this.usuarioActual == null) {
            // ¡ESTA ES LA CORRECCIÓN CLAVE! Ya no usamos el error de sintaxis "rol: 'Ninguno'".
            this.usuarioActual = new Usuario("Invitado", "Ninguno"); 
        }
    }

    public void iniciar() {
        vista.mostrarResultado("Bienvenido, " + usuarioActual.getNombreUsuario() + " (" + usuarioActual.getRol() + ")");
    }

    public void manejarCrearContenido(String tipo, String id, String titulo, String cuerpo, String categoria, String etiqueta) {
        if (!usuarioActual.puedeCrearEditar()) {
            vista.mostrarResultado("Acceso Denegado: Su rol (" + usuarioActual.getRol() + ") no puede crear contenido.");
            return;
        }

        Contenido nuevoContenido = null;
        switch (tipo.toLowerCase()) {
            case "articulo":
                int numPalabras = (int) (Math.random() * 1000) + 100;
                nuevoContenido = new Articulo(id, titulo, cuerpo, categoria, etiqueta, usuarioActual.getNombreUsuario(), numPalabras);
                break;
            case "video":
                int duracion = (int) (Math.random() * 600) + 30;
                String url = "http://ega.com/video/" + id;
                nuevoContenido = new Video(id, titulo, cuerpo, categoria, etiqueta, usuarioActual.getNombreUsuario(), duracion, url);
                break;
            case "imagen":
                int x = 1920;
                int y = 1080;
                nuevoContenido = new Imagen(id, titulo, cuerpo, categoria, etiqueta, usuarioActual.getNombreUsuario(), x, y);
                break;
            default:
                vista.mostrarResultado("Tipo de contenido no soportado.");
                return;
        }

        modelo.agregarContenido(nuevoContenido);
        vista.mostrarResultado(tipo + " creado exitosamente con ID: " + id);
    }

    public void manejarEliminarContenido(String id) {
        if (!usuarioActual.puedeEliminar()) {
            vista.mostrarResultado("Acceso Denegado: Su rol (" + usuarioActual.getRol() + ") no puede eliminar contenido.");
            return;
        }

        if (modelo.eliminarContenido(id)) {
            vista.mostrarResultado("Contenido con ID " + id + " eliminado.");
        } else {
            vista.mostrarResultado("Error: Contenido con ID " + id + " no encontrado.");
        }
    }

    public void manejarPublicarContenido(String id) {
        if (!usuarioActual.puedePublicar()) {
            vista.mostrarResultado("Acceso Denegado: Su rol (" + usuarioActual.getRol() + ") no puede publicar contenido.");
            return;
        }

        Contenido contenido = modelo.obtenerContenido(id);

        if (contenido != null) {
            modelo.publicarContenido(contenido);
            vista.mostrarResultado("Contenido publicado por " + usuarioActual.getNombreUsuario() + ".");
        } else {
            vista.mostrarResultado("Error: Contenido con ID " + id + " no encontrado.");
        }
    }

    public void manejarBusquedaPorTipo(String tipo) {
        List<Contenido> resultados = modelo.buscarPorTipo(tipo);
        vista.mostrarListaContenidos("Resultados de Búsqueda por Tipo (" + tipo + ")", resultados);
    }

    public void manejarGenerarReporte() {
        List<String> reporte = modelo.generarReporteContenidos();
        vista.mostrarReporte(reporte);
    }
}