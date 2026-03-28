import java.util.Comparator;

public class ComparadorFrecuencia implements Comparator<Contacto> {
    @Override
    public int compare(Contacto c1, Contacto c2) {
        int cmp = Integer.compare(c1.getFrecuencia(), c2.getFrecuencia());

        if (cmp != 0) {
            return cmp;
        }

        String n1 = (c1.getNombre() == null) ? "" : c1.getNombre().toLowerCase();
        String n2 = (c2.getNombre() == null) ? "" : c2.getNombre().toLowerCase();

        return n1.compareTo(n2);
    }
}