import java.io.*;

public class Agenda {
	//Atributos del array de contactos
    Contacto[] listaContactos;
    int contador;
    
    //Constructor que inicializa la agenda con un tamaño máximo de contactos
    public Agenda(int tamanoMaximo) {
        this.listaContactos = new Contacto[tamanoMaximo];
        this.contador = 0;
    }
    
    //Método para insertar un contacto en el array
    public boolean agregarContacto(Contacto nueva) {
        boolean exito = false;
        if (contador < listaContactos.length) {
            listaContactos[contador] = nueva;
            contador++;
            System.out.println("Guardado");
            exito = true;
        } else {
            System.out.println("Agenda llena.");
        }
        return exito;
    }

    //Método para listar todos los contactos por consola
    public void listarTodo() {
        for (int i = 0; i < contador; i++) {
            System.out.println(listaContactos[i].nombre + "-" + listaContactos[i].telefono + "-" + listaContactos[i].email);
        }
    }
    
    
    //Método para buscar un contacto, al ingresar su nombre
    public void buscarContacto(String nombreABuscar) {
        int i = 0;
        boolean encontrado = false;

        while (i < contador && !encontrado) {
            if (listaContactos[i].nombre.equalsIgnoreCase(nombreABuscar)) {
                System.out.println("\n--- Contacto Encontrado ---");
                System.out.println("Nombre: " + listaContactos[i].nombre);
                System.out.println("Teléfono: " + listaContactos[i].telefono);
                System.out.println("Email: " + listaContactos[i].email);
                encontrado = true;
            }
            i++;
        }
        if (!encontrado) {
            System.out.println("No se encontro el contacto. ");
        }
    }

    //Método para guardar los datos en un archivo
    public void guardarEnArchivo(Contacto p) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("contactos.txt", true))) {
            bw.write(p.nombre + "," + p.telefono + "," + p.email);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //Método para cargar los contactos de un archivo "contactos.txt" en caso exista previamente
    public void cargarDesdeArchivo() {
        try (BufferedReader br = new BufferedReader(new FileReader("contactos.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 3) {
                    Contacto p = new Contacto();
                    p.nombre = datos[0];
                    p.telefono = Integer.parseInt(datos[1]);
                    p.email = datos[2];               
                    if (contador < listaContactos.length) {
                        listaContactos[contador] = p;
                        contador++;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}