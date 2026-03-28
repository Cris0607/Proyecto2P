import java.io.FileNotFoundException;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        Agenda agenda = new Agenda();

        try {
            agenda.cargarContactosDesdeArchivo("contactos.txt");
        } catch (FileNotFoundException e) {
            System.out.println("No se encontro el archivo contactos.txt");
            System.out.println("Crea el archivo en la raiz del proyecto y vuelve a ejecutar.");
            return;
        }

        System.out.println("CONTACTOS CARGADOS DESDE ARCHIVO");
        agenda.mostrarContactos();

        System.out.println("BUSQUEDA EXACTA: 'juanca' ");
        imprimirLista(agenda.buscarExacto("juanca"));

        System.out.println("BUSQUEDA EXACTA: 'juan carlos' ");
        imprimirLista(agenda.buscarExacto("juan carlos"));

        System.out.println("BUSQUEDA EXACTA: 'juan' ");
        imprimirLista(agenda.buscarExacto("juan"));

        System.out.println("BUSQUEDA EXACTA: 'lucho' ");
        imprimirLista(agenda.buscarExacto("lucho"));

        System.out.println("BUSQUEDA POR PREFIJO: 'pe' ");
        System.out.println("Deben salir ordenados por frecuencia de busqueda:");
        imprimirLista(agenda.buscarPorPrefijo("pe"));

        System.out.println("BUSQUEDA POR PREFIJO: 'ma' ");
        imprimirLista(agenda.buscarPorPrefijo("ma"));

        System.out.println("BUSQUEDA POR PREFIJO: 'ju' ");
        imprimirLista(agenda.buscarPorPrefijo("ju"));

        System.out.println("CONTACTOS CON FRECUENCIA ACTUALIZADA ");
        agenda.mostrarContactos();
    }

    public static void imprimirLista(LinkedList<Contacto> lista) {
        if (lista == null || lista.isEmpty()) {
            System.out.println("Sin resultados");
            return;
        }

        for (Contacto c : lista) {
            System.out.println(c);
        }
    }
}