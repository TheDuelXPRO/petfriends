package br.com.petfriends.domain.entity;

import br.com.petfriends.domain.valueobject.ItemPedido;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "pedidos")
public class Pedido {

    public enum StatusPedido {
        NOVO, FECHADO, EM_PREPARACAO, ESTREVIADO,
        EM_TRANSITO, ENTREGUE, CANCELADO, DEVOLVIDO
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String numeroPedido;

    @Column(nullable = false)
    private String clienteId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusPedido status;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "itens_pedido", joinColumns = @JoinColumn(name = "pedido_id"))
    private List<ItemPedido> itens = new ArrayList<>();

    @Column(nullable = false)
    private LocalDateTime dataCriacao;

    @Column
    private LocalDateTime dataAtualizacao;

    protected Pedido() {}

    public Pedido(String numeroPedido, String clienteId) {
        Objects.requireNonNull(numeroPedido, "O número do pedido é obrigatório");
        Objects.requireNonNull(clienteId, "O identificador do cliente é obrigatório");
        this.numeroPedido = numeroPedido;
        this.clienteId = clienteId;
        this.status = StatusPedido.NOVO;
        this.dataCriacao = LocalDateTime.now();
    }

    public void adicionarItem(ItemPedido item) {
        Objects.requireNonNull(item, "O item não pode ser nulo");
        this.itens.add(item);
        this.dataAtualizacao = LocalDateTime.now();
    }

    public void fechar() {
        if (this.status != StatusPedido.NOVO)
            throw new IllegalStateException("Somente pedidos com status NOVO podem ser fechados");
        if (this.itens.isEmpty())
            throw new IllegalStateException("Não é possível fechar um pedido sem itens");
        this.status = StatusPedido.FECHADO;
        this.dataAtualizacao = LocalDateTime.now();
    }

    public void iniciarPreparacao() {
        if (this.status != StatusPedido.FECHADO)
            throw new IllegalStateException("Somente pedidos FECHADOS podem entrar em preparação");
        this.status = StatusPedido.EM_PREPARACAO;
        this.dataAtualizacao = LocalDateTime.now();
    }

    public void despachar() {
        if (this.status != StatusPedido.EM_PREPARACAO)
            throw new IllegalStateException("Somente pedidos EM_PREPARACAO podem ser despachados");
        this.status = StatusPedido.ESTREVIADO;
        this.dataAtualizacao = LocalDateTime.now();
    }

    public void iniciarTransito() {
        if (this.status != StatusPedido.ESTREVIADO)
            throw new IllegalStateException("Somente pedidos ESTREVIADOS podem entrar em trânsito");
        this.status = StatusPedido.EM_TRANSITO;
        this.dataAtualizacao = LocalDateTime.now();
    }

    public void confirmarEntrega() {
        if (this.status != StatusPedido.EM_TRANSITO)
            throw new IllegalStateException("Somente pedidos EM_TRANSITO podem ser entregues");
        this.status = StatusPedido.ENTREGUE;
        this.dataAtualizacao = LocalDateTime.now();
    }

    public void cancelar() {
        if (this.status != StatusPedido.FECHADO && this.status != StatusPedido.EM_PREPARACAO)
            throw new IllegalStateException("Pedidos só podem ser cancelados quando FECHADOS ou EM_PREPARACAO");
        this.status = StatusPedido.CANCELADO;
        this.dataAtualizacao = LocalDateTime.now();
    }

    public void devolver() {
        if (this.status != StatusPedido.EM_TRANSITO)
            throw new IllegalStateException("Somente pedidos EM_TRANSITO podem ser devolvidos");
        this.status = StatusPedido.DEVOLVIDO;
        this.dataAtualizacao = LocalDateTime.now();
    }

    public BigDecimal calcularValorTotal() {
        return itens.stream()
                .map(ItemPedido::calcularSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Long getId() { return id; }
    public String getNumeroPedido() { return numeroPedido; }
    public String getClienteId() { return clienteId; }
    public StatusPedido getStatus() { return status; }
    public List<ItemPedido> getItens() { return Collections.unmodifiableList(itens); }
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public LocalDateTime getDataAtualizacao() { return dataAtualizacao; }
    public BigDecimal getValorTotal() { return calcularValorTotal(); }
}
