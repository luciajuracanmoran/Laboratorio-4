package vista;

import java.util.List;
import modelo.Contenido;

public class CMSVista {
    
    public int mostrarMenuPrincipal() {
        System.out.println("\n--- Sistema de Gestión de Contenidos (CMS) EGA ---");
        System.out.println("1. Crear Contenido");
        System.out.println("2. Editar Contenido (Simulado)");
        System.out.println("3. Eliminar Contenido");
        System.out.println("4. Publicar Contenido");
        System.out.println("5. Buscar Contenido por Tipo");
        System.out.println("6. Generar Reporte de Contenidos");
        System.out.println("7. Salir");
        System.out.print("Seleccione una opción: ");
        return 0; 
    }

    public void mostrarResultado(String mensaje) {
        System.out.println("\n[INFO] " + mensaje);
    }

    public void mostrarListaContenidos(String tituloLista, List<Contenido> contenidos) {
        System.out.println("\n--- " + tituloLista + " ---");
        if (contenidos.isEmpty()) {
            System.out.println("No se encontraron contenidos.");
        } else {
            for (Contenido c : contenidos) {
                System.out.println("ID: " + c.getId() + " | Título: " + c.getTitulo() + " | Tipo: " + c.getClass().getSimpleName() + " | Autor: " + c.getAutor());
            }
        }
    }

    public void mostrarReporte(List<String> reportes) {
        System.out.println("\n--- REPORTE DE CONTENIDOS PUBLICADOS ---");
        if (reportes.isEmpty()) {
            System.out.println("No hay contenidos para reportar.");
        } else {
            for (String reporte : reportes) {
                System.out.println("- " + reporte);
            }
        }
    }

    public void solicitarDato(String dato) {
        System.out.print("Ingrese el " + dato + ": ");
    }
}