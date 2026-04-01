import java.util.Objects;

public class Contacto {

    private String nombre;
    private String apellido;
    private String apodo;
    private String telefonoMovil;
    private String telefonoConvencional;
    private String correoElectronico;
    private int frecuencia;

    public Contacto(String nombre, String apellido, String apodo,
                    String telefonoMovil, String telefonoConvencional,
                    String correoElectronico, int frecuencia) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.apodo = apodo;
        this.telefonoMovil = telefonoMovil;
        this.telefonoConvencional = telefonoConvencional;
        this.correoElectronico = correoElectronico;
        this.frecuencia = frecuencia;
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

    public String getTelefonoMovil() {
        return telefonoMovil;
    }

    public String getTelefonoConvencional() {
        return telefonoConvencional;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public int getFrecuencia() {
        return frecuencia;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setApodo(String apodo) {
        this.apodo = apodo;
    }

    public void setTelefonoMovil(String telefonoMovil) {
        this.telefonoMovil = telefonoMovil;
    }

    public void setTelefonoConvencional(String telefonoConvencional) {
        this.telefonoConvencional = telefonoConvencional;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public void setFrecuencia(int frecuencia) {
        this.frecuencia = frecuencia;
    }

    public void incrementarFrecuencia() {
        this.frecuencia++;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    @Override
    public String toString() {
        return "Contacto{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", apodo='" + apodo + '\'' +
                ", telefonoMovil='" + telefonoMovil + '\'' +
                ", telefonoConvencional='" + telefonoConvencional + '\'' +
                ", correoElectronico='" + correoElectronico + '\'' +
                ", frecuencia=" + frecuencia +
                '}';
    }

    public String toDisplayString() {
        return "Nombre: " + getNombreCompleto() +
                " | Apodo: " + apodo +
                " | Movil: " + telefonoMovil +
                " | Convencional: " + telefonoConvencional +
                " | Correo: " + correoElectronico +
                " | Frecuencia: " + frecuencia;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Contacto)) return false;
        Contacto contacto = (Contacto) o;
        return Objects.equals(nombre, contacto.nombre) &&
                Objects.equals(apellido, contacto.apellido) &&
                Objects.equals(apodo, contacto.apodo) &&
                Objects.equals(telefonoMovil, contacto.telefonoMovil) &&
                Objects.equals(telefonoConvencional, contacto.telefonoConvencional) &&
                Objects.equals(correoElectronico, contacto.correoElectronico);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, apellido, apodo, telefonoMovil, telefonoConvencional, correoElectronico);
    }
}