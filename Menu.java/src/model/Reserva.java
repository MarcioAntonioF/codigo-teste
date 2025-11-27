package Menu.java.src.model;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Column;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Entity
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "data_hora")
    private LocalDateTime dataHora;

    private String nomeCliente;
    private int quantidadePessoas;
    private int numeroMesa;
    private String status;

    // Constantes de status
    public static final String STATUS_ATIVA = "Ativa";
    public static final String STATUS_CANCELADA = "Cancelada";
    public static final String STATUS_FINALIZADA = "Finalizada";

    // Construtor padrão
    public Reserva() {
    }

    // Construtor sem id, Hibernate gera automaticamente
    public Reserva(LocalDateTime dataHora, String nomeCliente,
            int quantidadePessoas, int numeroMesa, String status) {
        this.dataHora = dataHora;
        this.nomeCliente = nomeCliente;
        this.quantidadePessoas = quantidadePessoas;
        this.numeroMesa = numeroMesa;
        this.status = status;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public int getQuantidadePessoas() {
        return quantidadePessoas;
    }

    public void setQuantidadePessoas(int quantidadePessoas) {
        this.quantidadePessoas = quantidadePessoas;
    }

    public int getNumeroMesa() {
        return numeroMesa;
    }

    public void setNumeroMesa(int numeroMesa) {
        this.numeroMesa = numeroMesa;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Métodos auxiliares
    public String getDataHoraFormatada() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return dataHora.format(formatter);
    }

    public void cancelar() {
        this.status = STATUS_CANCELADA;
    }

    public void finalizar() {
        this.status = STATUS_FINALIZADA;
    }

    public boolean isAtiva() {
        return status.equals(STATUS_ATIVA);
    }

    public boolean isCancelada() {
        return status.equals(STATUS_CANCELADA);
    }

    @Override
    public String toString() {
        return String.format("Reserva #%d | %s | Cliente: %s | %d pessoa%s | Mesa %d | Status: %s",
                id,
                getDataHoraFormatada(),
                nomeCliente,
                quantidadePessoas,
                quantidadePessoas != 1 ? "s" : "",
                numeroMesa,
                status);
    }
}
