package br.com.petfriends.domain.entity;

import br.com.petfriends.domain.valueobject.Endereco;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "entregas")
public class Entrega {

    public enum StatusEntrega {
        ESTREVIADO, EM_TRANSITO, ENTREGUE, DEVOLVIDO
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String pedidoId;

    @Embedded
    private Endereco enderecoDestino;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusEntrega status;

    @Column private LocalDateTime dataDespacho;
    @Column private LocalDateTime dataEntrega;

    protected Entrega() {}

    public Entrega(String pedidoId, Endereco enderecoDestino) {
        Objects.requireNonNull(pedidoId, "O identificador do pedido é obrigatório");
        Objects.requireNonNull(enderecoDestino, "O endereço de destino é obrigatório");
        this.pedidoId = pedidoId;
        this.enderecoDestino = enderecoDestino;
        this.status = StatusEntrega.ESTREVIADO;
    }

    public void iniciarTransito() {
        if (this.status != StatusEntrega.ESTREVIADO)
            throw new IllegalStateException("A entrega precisa estar estreviada para iniciar o trânsito");
        this.status = StatusEntrega.EM_TRANSITO;
        this.dataDespacho = LocalDateTime.now();
    }

    public void confirmarEntrega() {
        if (this.status != StatusEntrega.EM_TRANSITO)
            throw new IllegalStateException("A entrega precisa estar em trânsito para ser confirmada");
        this.status = StatusEntrega.ENTREGUE;
        this.dataEntrega = LocalDateTime.now();
    }

    public void devolver() { this.status = StatusEntrega.DEVOLVIDO; }

    public Long getId() { return id; }
    public String getPedidoId() { return pedidoId; }
    public Endereco getEnderecoDestino() { return enderecoDestino; }
    public StatusEntrega getStatus() { return status; }
    public LocalDateTime getDataDespacho() { return dataDespacho; }
    public LocalDateTime getDataEntrega() { return dataEntrega; }
}
