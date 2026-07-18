package historial;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        Navegador navegador = new Navegador();

        int opcion;

        do {

            Menu.mostrarMenu();
            opcion = leer.nextInt();
            leer.nextLine();

            switch (opcion) {

                case 1:

                    System.out.print("Ingrese la página: ");
                    String pagina = leer.nextLine();

                    navegador.visitarPagina(pagina);

                    break;

                case 2:

                    navegador.retroceder();

                    break;

                case 3:

                    navegador.avanzar();

                    break;

                case 4:

                    navegador.mostrarPaginaActual();

                    break;

                case 5:

                    navegador.mostrarHistorial();

                    break;

                case 6:

                    navegador.limpiarHistorial();

                    break;

                case 7:

                    System.out.println("Gracias por usar el sistema.");

                    break;

                default:

                    System.out.println("Opción inválida.");

            }

        } while (opcion != 7);

    }

}