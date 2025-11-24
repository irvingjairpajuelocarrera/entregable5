package pe.smartgym;

public class Entrenador extends Persona {
    private String especialidad;

    public Entrenador(String codigo, String nombre, String correo, String especialidad) {
        super(codigo, nombre, correo);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    @Override
    public String toString() {
        return "[ENTRENADOR] " + super.toString() + ", Especialidad: " + especialidad;
    }
}
