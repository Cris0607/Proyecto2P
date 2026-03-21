import java.util.ArrayList;
import java.util.LinkedList;

public class Agenda {

    private APrefijo<Contacto> indice;
    private ArrayList<Contacto> contactos;

    public Agenda() {
        indice = new APrefijo<>();
        contactos = new ArrayList<>();
    }

    public void insertarContacto(Contacto c) {
        contactos.add(c);
        indexarContacto(c);
    }

    public boolean eliminarContacto(Contacto c) {
        boolean eliminado = contactos.remove(c);
        if (!eliminado) return false;

        desindexarContacto(c);
        return true;
    }

    public LinkedList<Contacto> buscarExacto(String palabra) {
        return indice.buscar(palabra);
    }

    public LinkedList<Contacto> buscarPorPrefijo(String prefijo) {
        return indice.buscarPrefijo(prefijo);
    }

    public void mostrarContactos() {
        for (Contacto c : contactos) {
            System.out.println(c);
        }
    }

    private void indexarContacto(Contacto c) {
        agregarIndices(c.getNombre(), c);
        agregarIndices(c.getApellido(), c);
        agregarIndices(c.getApodo(), c);
    }

    private void desindexarContacto(Contacto c) {
        eliminarIndices(c.getNombre(), c);
        eliminarIndices(c.getApellido(), c);
        eliminarIndices(c.getApodo(), c);
    }

    private void agregarIndices(String texto, Contacto c) {
        if (texto == null) return;

        texto = texto.trim().toLowerCase();
        if (texto.isEmpty()) return;

        indice.insertar(texto, c);

        String[] partes = texto.split("\\s+");
        for (String parte : partes) {
            if (!parte.isEmpty()) {
                indice.insertar(parte, c);
            }
        }
    }

    private void eliminarIndices(String texto, Contacto c) {
        if (texto == null) return;

        texto = texto.trim().toLowerCase();
        if (texto.isEmpty()) return;

        indice.eliminar(texto, c);

        String[] partes = texto.split("\\s+");
        for (String parte : partes) {
            if (!parte.isEmpty()) {
                indice.eliminar(parte, c);
            }
        }
    }
}