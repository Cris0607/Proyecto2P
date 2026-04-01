import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Agenda agenda = new Agenda();
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    cargarArchivo(agenda);
                    break;
                case 2:
                    insertarManual(agenda);
                    break;
                case 3:
                    buscarPorPrefijo(agenda);
                    break;
                case 4:
                    agenda.mostrarContactos();
                    break;
                case 5:
                    eliminarContacto(agenda);
                    break;
                case 0:
                    System.out.println("Gracias");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }

            System.out.println();
        } while (opcion != 0);
    }

    public static void mostrarMenu() {
        System.out.println("AGENDA DE CONTACTOS");
        System.out.println("1. Cargar contactos desde archivo");
        System.out.println("2. Insertar nuevo contacto manualmente");
        System.out.println("3. Buscar contactos por prefijo");
        System.out.println("4. Mostrar todos los contactos");
        System.out.println("5. Eliminar un contacto");
        System.out.println("0. Salir");
    }

    public static void cargarArchivo(Agenda agenda) {
        try {
            agenda.cargarContactosDesdeArchivo("contactos.txt");
            System.out.println("Contactos cargados correctamente desde contactos.txt");
        } catch (FileNotFoundException e) {
            System.out.println("No se encontro el archivo contactos.txt");
        }
    }

    public static void insertarManual(Agenda agenda) {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Apellido: ");
        String apellido = sc.nextLine();

        System.out.print("Apodo: ");
        String apodo = sc.nextLine();

        System.out.print("Telefono movil: ");
        String telefonoMovil = sc.nextLine();

        System.out.print("Telefono convencional: ");
        String telefonoConvencional = sc.nextLine();

        System.out.print("Correo electronico: ");
        String correo = sc.nextLine();

        Contacto c = new Contacto(
                nombre,
                apellido,
                apodo,
                telefonoMovil,
                telefonoConvencional,
                correo,
                0
        );

        agenda.insertarContacto(c);
        System.out.println("Contacto insertado correctamente.");
    }

    public static void buscarPorPrefijo(Agenda agenda) {
        System.out.print("Ingrese el prefijo: ");
        String prefijo = sc.nextLine();

        LinkedList<Contacto> resultados = agenda.buscarPorPrefijo(prefijo);

        if (resultados.isEmpty()) {
            System.out.println("Sin resultados.");
            return;
        }

        System.out.println("Contactos encontrados:");
        imprimirListaConIndice(resultados);
    }

    public static void eliminarContacto(Agenda agenda) {
        System.out.print("Ingrese el prefijo para buscar el contacto a eliminar: ");
        String prefijo = sc.nextLine();

        LinkedList<Contacto> resultados = agenda.buscarPorPrefijo(prefijo);

        if (resultados.isEmpty()) {
            System.out.println("No se encontraron contactos con ese prefijo.");
            return;
        }

        System.out.println("Seleccione el contacto a eliminar:");
        imprimirListaConIndice(resultados);

        int opcion = leerEntero("Numero del contacto a eliminar: ");

        if (opcion < 1 || opcion > resultados.size()) {
            System.out.println("Opcion invalida.");
            return;
        }

        Contacto seleccionado = resultados.get(opcion - 1);
        boolean eliminado = agenda.eliminarContacto(seleccionado);

        if (eliminado) {
            System.out.println("Contacto eliminado correctamente.");
        } else {
            System.out.println("No se pudo eliminar el contacto.");
        }
    }

    public static void imprimirListaConIndice(LinkedList<Contacto> lista) {
        for (int i = 0; i < lista.size(); i++) {
            Contacto c = lista.get(i);
            System.out.println((i + 1) + ". " + c.toDisplayString());
        }
    }

    public static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero valido.");
            }
        }
    }
}