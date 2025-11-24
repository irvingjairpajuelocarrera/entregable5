package pe.smartgym;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class SistemaGestion {

    private List<Cliente> clientes;
    private List<Entrenador> entrenadores;
    private List<Reserva> reservas;

    public SistemaGestion() {
        clientes = new ArrayList<>();
        entrenadores = new ArrayList<>();
        reservas = new ArrayList<>();
    }

    // Registrar cliente
    public void registrarCliente(Cliente c) {
        clientes.add(c);
    }

    // Registrar entrenador
    public void registrarEntrenador(Entrenador e) {
        entrenadores.add(e);
    }

    // Crear reserva validando si existe cliente y entrenador y si no hay conflicto
    public boolean crearReserva(String codCliente, String codEntrenador, LocalDateTime fechaHora) {
        Cliente c = buscarClientePorCodigo(codCliente);
        Entrenador e = buscarEntrenadorPorCodigo(codEntrenador);

        if (c == null || e == null) {
            System.out.println("Error: cliente o entrenador no encontrado.");
            return false;
        }

        for (Reserva r : reservas) {
            if (r.getEntrenador().getCodigo().equals(codEntrenador)
                    && r.getFechaHora().equals(fechaHora)) {
                System.out.println("Error: el entrenador ya tiene una reserva en ese horario.");
                return false;
            }
        }

        Reserva nueva = new Reserva(c, e, fechaHora);
        reservas.add(nueva);
        System.out.println("Reserva creada correctamente.");
        return true;
    }

    public Cliente buscarClientePorCodigo(String codigo) {
        for (Cliente c : clientes) {
            if (c.getCodigo().equals(codigo)) {
                return c;
            }
        }
        return null;
    }

    public Entrenador buscarEntrenadorPorCodigo(String codigo) {
        for (Entrenador e : entrenadores) {
            if (e.getCodigo().equals(codigo)) {
                return e;
            }
        }
        return null;
    }

    public void listarReservas() {
        if (reservas.isEmpty()) {
            System.out.println("No hay reservas registradas.");
            return;
        }

        for (Reserva r : reservas) {
            System.out.println(r);
        }
    }
}
