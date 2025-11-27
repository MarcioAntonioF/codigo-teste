package Menu.java.src.model;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;

@Entity
public class Mesa {

    // Chave primária
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // 1. Constantes
    public static final String LOCALIZACAO_JANELA = "Janela";
    public static final String LOCALIZACAO_CENTRO = "Centro";
    public static final String LOCALIZACAO_VARANDA = "Varanda";

    // 2. Atributos
    private int numero;
    private int capacidade;
    private String localizacao;

    // 3. Construtores
    public Mesa() {
    }

    public Mesa(int numero, int capacidade, String localizacao) {
        this.numero = numero;
        this.capacidade = capacidade;
        this.localizacao = localizacao;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    // Métodos

    public boolean comporta(int quantidadePessoas) {
        return this.capacidade >= quantidadePessoas;
    }

    public boolean estaEm(String local) {
        return this.localizacao.equalsIgnoreCase(local);
    }

    @Override
    public String toString() {
        return String.format("Mesa %d | Capacidade: %d pessoa%s | Localização: %s",
                numero,
                capacidade,
                capacidade != 1 ? "s" : "",
                localizacao);
    }
}
