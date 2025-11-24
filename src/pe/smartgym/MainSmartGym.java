package pe.smartgym;

import java.time.LocalDateTime;

public class MainSmartGym {
    public static void main(String[] args) {

        SistemaGestion sistema = new SistemaGestion();

        // Registrar clientes
        Cliente c1 = new Cliente("C001", "Juan Pérez", "juan@example.com", 18);
        Cliente c2 = new Cliente("C002", "Ana López", "ana@example.com", 20);
        sistema.registrarCliente(c1);
        sistema.registrarCliente(c2);

        // Registrar entrenadores
        Entrenador e1 = new Entrenador("E001", "Carlos Ruiz", "carlos@example.com", "Fuerza");
        Entrenador e2 = new Entrenador("E002", "María Díaz", "maria@example.com", "Cardio");
        sistema.registrarEntrenador(e1);
        sistema.registrarEntrenador(e2);

        // Crear reservas
        LocalDateTime fecha1 = LocalDateTime.of(2025, 10, 5, 10, 0);
        LocalDateTime fecha2 = LocalDateTime.of(2025, 10, 5, 11, 0);

        sistema.crearReserva("C001", "E001", fecha1); // OK
        sistema.crearReserva("C002", "E001", fecha1); // ERROR: entrenador ocupado
        sistema.crearReserva("C002", "E001", fecha2); // OK

        // Mostrar todas las reservas
        sistema.listarReservas();
    }
}
