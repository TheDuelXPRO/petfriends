package br.com.petfriends.domain.valueobject;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.math.BigDecimal;
import java.util.Objects;

@Embeddable
public class ItemPedido {

    @Column(nullable = false)
    private String produtoId;

    @Column(nullable = false)
    private String nomeProduto;

    @Column(nullable = false)
    private int quantidade;

    @Column(nullable = false)
    private BigDecimal precoUnitario;

    public ItemPedido() {}

    @JsonCreator
    public ItemPedido(
            @JsonProperty("produtoId") String produtoId,
            @JsonProperty("nomeProduto") String nomeProduto,
            @JsonProperty("quantidade") int quantidade,
            @JsonProperty("precoUnitario") BigDecimal precoUnitario) {
        if (quantidade <= 0)
            throw new IllegalArgumentException("A quantidade deve ser maior que zero");
        if (precoUnitario == null || precoUnitario.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("O preço unitário deve ser maior que zero");
        this.produtoId = produtoId;
        this.nomeProduto = nomeProduto;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }

    public BigDecimal calcularSubtotal() {
        return precoUnitario.multiply(BigDecimal.valueOf(quantidade));
    }

    public String getProdutoId() { return produtoId; }
    public String getNomeProduto() { return nomeProduto; }
    public int getQuantidade() { return quantidade; }
    public BigDecimal getPrecoUnitario() { return precoUnitario; }

    public void setProdutoId(String produtoId) { this.produtoId = produtoId; }
    public void setNomeProduto(String nomeProduto) { this.nomeProduto = nomeProduto; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public void setPrecoUnitario(BigDecimal precoUnitario) { this.precoUnitario = precoUnitario; }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ItemPedido)) return false;
        ItemPedido outro = (ItemPedido) o;
        return Objects.equals(produtoId, outro.produtoId);
    }

    @Override
    public int hashCode() { return Objects.hash(produtoId); }
}
