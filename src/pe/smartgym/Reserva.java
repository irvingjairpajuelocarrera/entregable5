package pe.smartgym;

import java.time.LocalDateTime;

public class Reserva {
    private Cliente cliente;
    private Entrenador entrenador;
    private LocalDateTime fechaHora;

    public Reserva(Cliente cliente, Entrenador entrenador, LocalDateTime fechaHora) {
        this.cliente = cliente;
        this.entrenador = entrenador;
        this.fechaHora = fechaHora;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Entrenador getEntrenador() {
        return entrenador;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    @Override
    public String toString() {
        return "Reserva -> Cliente: " + cliente.getNombre() +
                ", Entrenador: " + entrenador.getNombre() +
                ", Fecha y hora: " + fechaHora;
    }
}
