import modelo.*;
import vista.CMSVista;
import controlador.CMSControlador;

public class MainApp {
    public static void main(String[] args) {
        
        CMSModelo modelo = new CMSModelo();
        CMSVista vista = new CMSVista();

        CMSControlador controladorAdmin = new CMSControlador(modelo, vista, "admin_ega");
        controladorAdmin.iniciar();

        vista.mostrarResultado("\n--- ADMINISTRADOR CREA CONTENIDOS ---");
        
        controladorAdmin.manejarCrearContenido("Articulo", "A001", "POO y Polimorfismo", "Una explicación detallada...", "Programación", "Java");
        controladorAdmin.manejarCrearContenido("Video", "V002", "Laboratorio 4: CMS en Java", "Grabación del ejercicio práctico...", "Laboratorios", "POO");
        controladorAdmin.manejarCrearContenido("Imagen", "I003", "Diagrama UML del CMS", "Diagrama de clases propuesto...", "Diagramas", "UML");
        
        vista.mostrarResultado("\n--- ADMINISTRADOR PUBLICA CONTENIDOS ---");
        controladorAdmin.manejarPublicarContenido("A001"); 
        controladorAdmin.manejarPublicarContenido("V002"); 
        controladorAdmin.manejarPublicarContenido("I003"); 

        vista.mostrarResultado("\n--- ADMINISTRADOR BUSCA Y REPORTA ---");
        controladorAdmin.manejarBusquedaPorTipo("Video");
        controladorAdmin.manejarGenerarReporte(); 

        CMSControlador controladorEditor = new CMSControlador(modelo, vista, "editor_jefe");
        controladorEditor.iniciar();

        vista.mostrarResultado("\n--- EDITOR INTENTA OPERACIONES RESTRINGIDAS ---");
        controladorEditor.manejarPublicarContenido("A001"); 
        controladorEditor.manejarEliminarContenido("A001"); 

        vista.mostrarResultado("\n--- EDITOR CREA CONTENIDO PROPIO ---");
        controladorEditor.manejarCrearContenido("Articulo", "A004", "Guía de Estudio", "Resumen de temas clave...", "Estudio", "Examen");
        
        vista.mostrarResultado("\n--- ADMINISTRADOR ELIMINA CONTENIDO ---");
        controladorAdmin.manejarEliminarContenido("I003");
        controladorAdmin.manejarGenerarReporte(); 
    }
}
