package br.com.petfriends.domain.valueobject;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class Quantidade {

    @Column(name = "quantidade_valor", nullable = false)
    private int valor;

    protected Quantidade() {}

    public Quantidade(int valor) {
        if (valor < 0) throw new IllegalArgumentException("Quantidade não pode ser negativa");
        this.valor = valor;
    }

    public Quantidade subtrair(int quantidade) {
        if (quantidade > this.valor) throw new IllegalStateException("Estoque insuficiente para reserva");
        return new Quantidade(this.valor - quantidade);
    }

    public Quantidade adicionar(int quantidade) {
        return new Quantidade(this.valor + quantidade);
    }

    public int getValor() { return valor; }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Quantidade)) return false;
        return this.valor == ((Quantidade) o).valor;
    }

    @Override
    public int hashCode() { return Objects.hash(valor); }
}
