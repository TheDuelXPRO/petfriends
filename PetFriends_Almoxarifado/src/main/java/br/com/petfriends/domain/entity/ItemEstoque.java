package br.com.petfriends.domain.entity;

import br.com.petfriends.domain.valueobject.Quantidade;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.Objects;

@Entity
@Table(name = "itens_estoque")
public class ItemEstoque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String produtoId;

    @Embedded
    private Quantidade quantidade;

    @Column(nullable = false)
    private String localizacao;

    protected ItemEstoque() {}

    public ItemEstoque(String produtoId, Quantidade quantidade, String localizacao) {
        Objects.requireNonNull(produtoId, "O identificador do produto é obrigatório");
        Objects.requireNonNull(quantidade, "A quantidade é obrigatória");
        Objects.requireNonNull(localizacao, "A localização é obrigatória");
        this.produtoId = produtoId;
        this.quantidade = quantidade;
        this.localizacao = localizacao;
    }

    public void reservar(int quantidade) {
        this.quantidade = this.quantidade.subtrair(quantidade);
    }

    public void repor(int quantidade) {
        this.quantidade = this.quantidade.adicionar(quantidade);
    }

    public Long getId() { return id; }
    public String getProdutoId() { return produtoId; }
    public Quantidade getQuantidade() { return quantidade; }
    public String getLocalizacao() { return localizacao; }
}
