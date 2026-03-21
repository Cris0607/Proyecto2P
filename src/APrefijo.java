import java.util.LinkedList;

public class APrefijo<E> {

    private NodoAPrefijo<E> raiz;

    public APrefijo() {
        raiz = new NodoAPrefijo<>('*');
    }

    private String normalizar(String s) {
        return s == null ? "" : s.trim().toLowerCase();
    }

    public void insertar(String palabra, E dato) {
        palabra = normalizar(palabra);
        if (palabra.isEmpty()) return;
        raiz.addWord(palabra, dato);
    }

    public boolean eliminar(String palabra, E dato) {
        palabra = normalizar(palabra);
        if (palabra.isEmpty()) return false;
        return raiz.removeWord(palabra, dato);
    }

    public LinkedList<E> buscar(String palabra) {
        palabra = normalizar(palabra);
        if (palabra.isEmpty()) return new LinkedList<>();

        LinkedList<E> res = raiz.findContent(palabra);
        return res == null ? new LinkedList<>() : res;
    }

    public LinkedList<E> buscarPrefijo(String prefijo) {
        prefijo = normalizar(prefijo);
        return raiz.buscarPrefijo(prefijo);
    }

    public void imprimir() {
        raiz.print("");
    }
}