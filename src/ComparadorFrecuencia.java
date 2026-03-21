import java.util.Comparator;

public class ComparadorFrecuencia implements Comparator<Contacto> {
    @Override
    public int compare(Contacto c1, Contacto c2) {
        return c1.getFrecuencia() - c2.getFrecuencia();
    }
}