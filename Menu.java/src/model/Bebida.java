package Menu.java.src.model;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;

@Entity
public class Bebida extends ItemCardapio {

    // Constantes de categoria
    public static final String CATEGORIA_REFRIGERANTE = "Refrigerante";
    public static final String CATEGORIA_SUCO = "Suco Natural";
    public static final String CATEGORIA_ALCOOLICA = "Alcoólica";

    // Atributos
    private String categoria;
    private int volume;
    private boolean gelada;

    // Construtores
    public Bebida() {
        super();
    }

    public Bebida(int id, String nome, String descricao, double preco,
            String categoria, int volume, boolean gelada) {
        super(id, nome, descricao, preco);
        this.categoria = categoria;
        this.volume = volume;
        this.gelada = gelada;
    }

    // Getters e Setters
    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    public boolean getGelada() {
        return gelada;
    }

    public void setGelada(boolean gelada) {
        this.gelada = gelada;
    }

    // Métodos
    @Override
    public double calcularPrecoFinal() {
        double precoFinal = getPreco();

        if (volume == 300) {
            precoFinal *= 0.8;
        } else if (volume == 500) {
            precoFinal *= 1.0;
        } else if (volume == 750) {
            precoFinal *= 1.2;
        } else if (volume == 1000) {
            precoFinal *= 1.3;
        } else {
            precoFinal *= 1.0;
        }

        if (gelada) {
            precoFinal += 1.0;
        }

        if (CATEGORIA_ALCOOLICA.equals(categoria)) {
            precoFinal *= 1.15;
        }

        return precoFinal;
    }

    @Override
    public String getTipo() {
        return "Bebida";
    }

    @Override
    public String toString() {
        String temp = gelada ? " (gelada)" : " (natural)";
        return super.toString() + " | " + categoria + " | " + volume + "ml" + temp;
    }
}
