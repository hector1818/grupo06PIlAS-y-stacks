package historial;

import java.util.Stack;

public class Navegador {

    private Stack<String> atras;
    private Stack<String> adelante;
    private String paginaActual;

    public Navegador() {
        atras = new Stack<>();
        adelante = new Stack<>();
        paginaActual = null;
    }

    // Visitar una nueva página
    public void visitarPagina(String pagina) {

        if (paginaActual != null) {
            atras.push(paginaActual);
        }

        paginaActual = pagina;
        adelante.clear();

        System.out.println("Página visitada: " + paginaActual);
    }

    // Retroceder
    public void retroceder() {

        if (atras.isEmpty()) {
            System.out.println("No hay páginas anteriores.");
            return;
        }

        adelante.push(paginaActual);
        paginaActual = atras.pop();

        System.out.println("Ahora estás en: " + paginaActual);
    }

    // Avanzar
    public void avanzar() {

        if (adelante.isEmpty()) {
            System.out.println("No hay páginas siguientes.");
            return;
        }

        atras.push(paginaActual);
        paginaActual = adelante.pop();

        System.out.println("Ahora estás en: " + paginaActual);
    }

    // Mostrar página actual
    public void mostrarPaginaActual() {

        if (paginaActual == null) {
            System.out.println("No hay página abierta.");
        } else {
            System.out.println("Página actual: " + paginaActual);
        }

    }

    // Mostrar historial
    public void mostrarHistorial() {

        System.out.println("\n===== HISTORIAL =====");

        System.out.println("Páginas anteriores:");

        if (atras.isEmpty()) {
            System.out.println("Vacío");
        } else {
            for (String pagina : atras) {
                System.out.println(pagina);
            }
        }

        System.out.println("\nPágina actual:");

        if (paginaActual == null) {
            System.out.println("Sin página");
        } else {
            System.out.println(paginaActual);
        }

        System.out.println("\nPáginas siguientes:");

        if (adelante.isEmpty()) {
            System.out.println("Vacío");
        } else {
            for (String pagina : adelante) {
                System.out.println(pagina);
            }
        }

    }

    // Limpiar historial
    public void limpiarHistorial() {

        atras.clear();
        adelante.clear();
        paginaActual = null;

        System.out.println("Historial eliminado.");

    }

}