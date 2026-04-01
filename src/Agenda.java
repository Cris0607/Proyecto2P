import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

public class Agenda {

    private APrefijo<Contacto> indice;
    private ArrayList<Contacto> contactos;

    public Agenda() {
        indice = new APrefijo<>();
        contactos = new ArrayList<>();
    }

    public void insertarContacto(Contacto c) {
        if (c == null) return;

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
        LinkedList<Contacto> resultado = indice.buscar(palabra);
        registrarBusqueda(resultado);
        return ordenarPorFrecuencia(resultado);
    }

    public LinkedList<Contacto> buscarPorPrefijo(String prefijo) {
        LinkedList<Contacto> resultado = indice.buscarPrefijo(prefijo);
        registrarBusqueda(resultado);
        return ordenarPorFrecuencia(resultado);
    }

    public ArrayList<Contacto> getContactos() {
        return contactos;
    }

    public void mostrarContactos() {
        if (contactos.isEmpty()) {
            System.out.println("No hay contactos registrados.");
            return;
        }

        for (Contacto c : contactos) {
            System.out.println(c.toDisplayString());
        }
    }

    public void cargarContactosDesdeArchivo(String ruta) throws FileNotFoundException {
        File archivo = new File(ruta);
        Scanner sc = new Scanner(archivo);

        while (sc.hasNextLine()) {
            String linea = sc.nextLine().trim();

            if (linea.isEmpty()) continue;
            if (linea.startsWith("#")) continue;

            String lineaMin = linea.toLowerCase();
            if (lineaMin.startsWith("nombre;") || lineaMin.startsWith("nombre,")) {
                continue;
            }

            String[] partes;
            if (linea.contains(";")) {
                partes = linea.split(";");
            } else {
                partes = linea.split(",");
            }

            if (partes.length < 6) {
                continue;
            }

            String nombre = partes[0].trim();
            String apellido = partes[1].trim();
            String apodo = partes[2].trim();
            String telefonoMovil = partes[3].trim();
            String telefonoConvencional = partes[4].trim();
            String correoElectronico = partes[5].trim();

            int frecuencia = 0;
            if (partes.length >= 7) {
                try {
                    frecuencia = Integer.parseInt(partes[6].trim());
                } catch (NumberFormatException e) {
                    frecuencia = 0;
                }
            }

            Contacto c = new Contacto(
                    nombre,
                    apellido,
                    apodo,
                    telefonoMovil,
                    telefonoConvencional,
                    correoElectronico,
                    frecuencia
            );

            insertarContacto(c);
        }

        sc.close();
    }

    private void registrarBusqueda(LinkedList<Contacto> lista) {
        if (lista == null) return;

        for (Contacto c : lista) {
            c.incrementarFrecuencia();
        }
    }

    private LinkedList<Contacto> ordenarPorFrecuencia(LinkedList<Contacto> lista) {
        LinkedList<Contacto> ordenados = new LinkedList<>();

        if (lista == null || lista.isEmpty()) {
            return ordenados;
        }

        ArrayList<Contacto> copia = new ArrayList<>(lista);

        Heap<Contacto> heap = new Heap<>(Math.max(1, copia.size()), true, new ComparadorFrecuencia());
        heap.construirHeap(copia);

        while (!heap.estaVacio()) {
            ordenados.add(heap.desencolar());
        }

        return ordenados;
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