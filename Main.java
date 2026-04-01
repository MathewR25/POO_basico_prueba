import java.util.Scanner;
import java.io.*;
import java.time.*;

/**
 * Clase principal, controla el flujo de la agenda.
 * Se encarga del menu y la medición del tiempo de ejecución del programa
 */
public class Main {
    public static void main(String[] args) {
    	// Inicio del cronómetro para calcular el tiempo de ejecución
    	Instant inicio = Instant.now();
    	
    	//Inicialización de Scanner y Agenda
        Scanner ingreso = new Scanner(System.in);
        Agenda agendaNueva = new Agenda(100);
        File archivoControl = new File("contactos.txt");
        
        //Verifica si existe un archivo contactos.txt
        if (archivoControl.exists()) {
            System.out.println("Cargando contactos guardados...");
            agendaNueva.cargarDesdeArchivo();
        } else {
            System.out.println("Iniciando por primera vez (no hay archivo de contactos).");
        }
        
        int opcion = 0;
        
        //Bucle principal del menú
        while (opcion != 4) {
            System.out.println("\n--- AGENDA DE CONTACTOS ---");
            System.out.println("1 - Agregar contacto");
            System.out.println("2 - Listar contactos");
            System.out.println("3 - Buscar contacto");
            System.out.println("4 - Salir");
            System.out.print("Seleccione una opción: ");

            opcion = ingreso.nextInt();
            ingreso.nextLine();
            
            //Se encarga de invocar los métodos de acuerdo a la opción ingresada por el usuario
            switch (opcion) {
                case 1:
                    Contacto nueva = new Contacto();
                    
                    System.out.print("Nombre: ");
                    nueva.nombre = ingreso.nextLine();
                    System.out.print("Teléfono: ");
                    nueva.telefono = ingreso.nextInt();

                    ingreso.nextLine();

                    System.out.print("Email: ");
                    nueva.email = ingreso.nextLine();

                    if (agendaNueva.agregarContacto(nueva)) {
                        agendaNueva.guardarEnArchivo(nueva);
                    }
                    break;
                case 2:
                    agendaNueva.listarTodo();
                    break;
                case 3:
                    System.out.print("Ingrese el nombre a buscar: ");
                    String busqueda = ingreso.nextLine();
                    agendaNueva.buscarContacto(busqueda);
                    break;
                case 4:
                    System.out.print("Cerrando agenda...");
                    break;
                default:
                    System.out.println("Esa opción no existe");
            }
        }
        ingreso.close();
        
        // Cálculo del tiempo de ejecución y lo muestra por pantalla
        Instant fin = Instant.now();
        long tiempoTotal = Duration.between(inicio, fin).toSeconds();
        System.out.println("Tiempo total de ejecución: " + tiempoTotal + " s.");
    }
}
