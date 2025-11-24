package pe.smartgym;

public class Cliente extends Persona {
    private int edad;

    public Cliente(String codigo, String nombre, String correo, int edad) {
        super(codigo, nombre, correo);
        this.edad = edad;
    }

    public int getEdad() {
        return edad;
    }

    @Override
    public String toString() {
        return "[CLIENTE] " + super.toString() + ", Edad: " + edad;
    }
}
