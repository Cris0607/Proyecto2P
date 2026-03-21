import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {

        Agenda agenda = new Agenda();

        Contacto c1 = new Contacto("Juan Carlos", "Perez Lopez", "Juanca", "0991111111", 5);
        Contacto c2 = new Contacto("Maria Jose", "Gomez Vera", "Majo", "0992222222", 3);
        Contacto c3 = new Contacto("Luis Alberto", "Perez Sanchez", "Lucho", "0993333333", 8);

        agenda.insertarContacto(c1);
        agenda.insertarContacto(c2);
        agenda.insertarContacto(c3);

        System.out.println("CONTACTOS EN AGENDA:");
        agenda.mostrarContactos();

        System.out.println("\nBUSCAR EXACTO: 'juan carlos'");
        imprimirLista(agenda.buscarExacto("juan carlos"));

        System.out.println("\nBUSCAR EXACTO: 'perez lopez'");
        imprimirLista(agenda.buscarExacto("perez lopez"));

        System.out.println("\nBUSCAR EXACTO: 'juanca'");
        imprimirLista(agenda.buscarExacto("juanca"));

        System.out.println("\nBUSCAR PREFIJO: 'pe'");
        imprimirLista(agenda.buscarPorPrefijo("pe"));

        System.out.println("\nBUSCAR PREFIJO: 'maj'");
        imprimirLista(agenda.buscarPorPrefijo("maj"));

        System.out.println("\nELIMINAR CONTACTO: " + c1);
        agenda.eliminarContacto(c1);

        System.out.println("\nBUSCAR EXACTO 'juanca' DESPUES DE ELIMINAR:");
        imprimirLista(agenda.buscarExacto("juanca"));

        System.out.println("\nBUSCAR PREFIJO 'juan' DESPUES DE ELIMINAR:");
        imprimirLista(agenda.buscarPorPrefijo("juan"));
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