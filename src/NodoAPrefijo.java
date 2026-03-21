import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class NodoAPrefijo<E> {

    LinkedList<E> LDatos;
    boolean fin;
    Character ch;
    Map<Character, NodoAPrefijo<E>> hijos;

    public NodoAPrefijo(Character ch) {
        this.LDatos = new LinkedList<>();
        this.fin = false;
        this.ch = ch;
        this.hijos = new HashMap<>();
    }

    public void addWord(String s, E dato) {
        if (s == null || s.isEmpty()) return;

        NodoAPrefijo<E> actual = this;

        for (int i = 0; i < s.length(); i++) {
            char letra = s.charAt(i);

            if (!actual.hijos.containsKey(letra)) {
                actual.hijos.put(letra, new NodoAPrefijo<>(letra));
            }

            actual = actual.hijos.get(letra);
        }

        actual.fin = true;

        if (!actual.LDatos.contains(dato)) {
            actual.LDatos.add(dato);
        }
    }

    public void print(String path) {
        if (this.fin) {
            System.out.println(path);
        }

        Object[] claves = this.hijos.keySet().toArray();
        for (int i = 0; i < claves.length; i++) {
            Character key = (Character) claves[i];
            this.hijos.get(key).print(path + key);
        }
    }

    public LinkedList<E> findContent(String s) {
        if (s == null || s.isEmpty()) return null;

        NodoAPrefijo<E> actual = this;

        for (int i = 0; i < s.length(); i++) {
            char letra = s.charAt(i);

            if (!actual.hijos.containsKey(letra)) {
                return null;
            }

            actual = actual.hijos.get(letra);
        }

        if (actual.fin) {
            return new LinkedList<>(actual.LDatos);
        }

        return null;
    }

    public LinkedList<E> buscarPrefijo(String prefijo) {
        LinkedList<E> resultados = new LinkedList<>();
        if (prefijo == null) return resultados;

        NodoAPrefijo<E> actual = this;

        for (int i = 0; i < prefijo.length(); i++) {
            char letra = prefijo.charAt(i);

            if (!actual.hijos.containsKey(letra)) {
                return resultados;
            }

            actual = actual.hijos.get(letra);
        }

        recorrerPrefijo(actual, resultados);
        return resultados;
    }

    private void recorrerPrefijo(NodoAPrefijo<E> nodo, LinkedList<E> resultados) {
        if (nodo.fin) {
            for (E dato : nodo.LDatos) {
                if (!resultados.contains(dato)) {
                    resultados.add(dato);
                }
            }
        }

        Object[] claves = nodo.hijos.keySet().toArray();
        for (int i = 0; i < claves.length; i++) {
            Character key = (Character) claves[i];
            recorrerPrefijo(nodo.hijos.get(key), resultados);
        }
    }

    public boolean removeWord(String s, E dato) {
        if (s == null || s.isEmpty()) return false;
        return removeWord(this, s, 0, dato);
    }

    private boolean removeWord(NodoAPrefijo<E> actual, String s, int idx, E dato) {
        if (idx == s.length()) {
            if (!actual.fin) return false;

            boolean eliminado = actual.LDatos.remove(dato);

            if (actual.LDatos.isEmpty()) {
                actual.fin = false;
            }

            return eliminado;
        }

        char letra = s.charAt(idx);
        NodoAPrefijo<E> hijo = actual.hijos.get(letra);

        if (hijo == null) return false;

        boolean eliminado = removeWord(hijo, s, idx + 1, dato);

        if (eliminado) {
            if (!hijo.fin && hijo.hijos.isEmpty() && hijo.LDatos.isEmpty()) {
                actual.hijos.remove(letra);
            }
        }

        return eliminado;
    }
}