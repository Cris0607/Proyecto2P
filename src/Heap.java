import java.util.ArrayList;
import java.util.Comparator;

public class Heap<E> {
    private ArrayList<E> datos;
    private int max;
    private int n;
    private boolean ordenAsc;
    private Comparator<E> cmp;

    public Heap(int max, boolean ordenAsc, Comparator<E> cmp) {
        this.max = max;
        this.ordenAsc = ordenAsc;
        datos = new ArrayList<>(max);
        this.n = 0;
        this.cmp = cmp;
    }

    public int idxIzq(int r) {
        int valor = r * 2 + 1;
        if (valor >= n) return -1;
        return valor;
    }

    public int idxDer(int r) {
        int valor = r * 2 + 2;
        if (valor >= n) return -1;
        return valor;
    }

    public int idxRaiz(int hijo) {
        int valor = (hijo - 1) / 2;
        if (valor < 0) return -1;
        return valor;
    }

    public boolean eshoja(int i) {
        return (idxIzq(i) == -1 && idxDer(i) == -1);
    }

    private int mayor(int raiz, int izq, int der) {
        int mayor = raiz;

        if (izq != -1 && cmp.compare(datos.get(izq), datos.get(mayor)) > 0) {
            mayor = izq;
        }

        if (der != -1 && cmp.compare(datos.get(der), datos.get(mayor)) > 0) {
            mayor = der;
        }

        return mayor;
    }

    private int menor(int raiz, int izq, int der) {
        int menor = raiz;

        if (izq != -1 && cmp.compare(datos.get(izq), datos.get(menor)) < 0) {
            menor = izq;
        }

        if (der != -1 && cmp.compare(datos.get(der), datos.get(menor)) < 0) {
            menor = der;
        }

        return menor;
    }

    private int revisar(int raiz, int izq, int der) {
        if (ordenAsc)
            return mayor(raiz, izq, der);
        return menor(raiz, izq, der);
    }

    private void intercambio(int x, int y) {
        E tmp = datos.get(x);
        datos.set(x, datos.get(y));
        datos.set(y, tmp);
    }

    public void construirHeap(ArrayList<E> AMalo) {
        this.datos = new ArrayList<>(AMalo);
        this.n = datos.size();

        for (int i = (n / 2) - 1; i >= 0; i--) {
            Ajustar(i);
        }
    }

    private void Ajustar(int idanio) {
        if (idanio < 0 || idanio >= n) return;
        if (eshoja(idanio)) return;

        int idx_mayor_o_menor = revisar(idanio, idxIzq(idanio), idxDer(idanio));

        if (idanio == idx_mayor_o_menor) return;

        intercambio(idanio, idx_mayor_o_menor);
        Ajustar(idx_mayor_o_menor);
    }

    public E desencolar() {
        if (n == 0) return null;

        E eliminado = datos.get(0);

        if (n == 1) {
            datos.remove(0);
            n--;
            return eliminado;
        }

        datos.set(0, datos.get(n - 1));
        datos.remove(n - 1);
        n--;

        Ajustar(0);

        return eliminado;
    }

    public int size() {
        return n;
    }

    public boolean estaVacio() {
        return n == 0;
    }

    public E getRaiz() {
        if (n == 0) return null;
        return datos.get(0);
    }

    public String toString() {
        String s = "";
        for (int i = 0; i < datos.size(); i++) {
            s += datos.get(i);
            if (i < datos.size() - 1) {
                s += "\n";
            }
        }
        return s;
    }
}