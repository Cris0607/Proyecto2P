import java.util.Objects;

public class Contacto {

    private String nombre;
    private String apellido;
    private String apodo;
    private String telefono;
    private int frecuencia;

    public Contacto(String nombre, String apellido, String apodo, String telefono, int freq) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.apodo = apodo;
        this.telefono = telefono;
        this.frecuencia = freq;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getApodo() {
        return apodo;
    }

    public String getTelefono() {
        return telefono;
    }

    public int getFrecuencia() {
        return frecuencia;
    }

    public void setFrecuencia(int f) {
        this.frecuencia = f;
    }

    public void incrementarFrecuencia() {
        this.frecuencia++;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "Contacto{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", apodo='" + apodo + '\'' +
                ", telefono='" + telefono + '\'' +
                ", frecuencia=" + frecuencia +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Contacto)) return false;
        Contacto contacto = (Contacto) o;
        return Objects.equals(nombre, contacto.nombre) &&
                Objects.equals(apellido, contacto.apellido) &&
                Objects.equals(apodo, contacto.apodo) &&
                Objects.equals(telefono, contacto.telefono);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, apellido, apodo, telefono);
    }
}