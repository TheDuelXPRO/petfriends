package br.com.petfriends.messaging.event;

import java.time.LocalDateTime;
import java.util.List;

public class EventoPedidoFechado {

    private String pedidoId;
    private String numeroPedido;
    private String clienteId;
    private LocalDateTime ocorridoEm;
    private List<ItemPedido> itens;

    public EventoPedidoFechado() {}

    public EventoPedidoFechado(String pedidoId, String numeroPedido, String clienteId, List<ItemPedido> itens) {
        this.pedidoId = pedidoId;
        this.numeroPedido = numeroPedido;
        this.clienteId = clienteId;
        this.ocorridoEm = LocalDateTime.now();
        this.itens = itens;
    }

    public String getPedidoId() { return pedidoId; }
    public String getNumeroPedido() { return numeroPedido; }
    public String getClienteId() { return clienteId; }
    public LocalDateTime getOcorridoEm() { return ocorridoEm; }
    public List<ItemPedido> getItens() { return itens; }

    public void setPedidoId(String pedidoId) { this.pedidoId = pedidoId; }
    public void setNumeroPedido(String numeroPedido) { this.numeroPedido = numeroPedido; }
    public void setClienteId(String clienteId) { this.clienteId = clienteId; }
    public void setOcorridoEm(LocalDateTime ocorridoEm) { this.ocorridoEm = ocorridoEm; }
    public void setItens(List<ItemPedido> itens) { this.itens = itens; }

    public static class ItemPedido {
        private String produtoId;
        private String nomeProduto;
        private int quantidade;

        public ItemPedido() {}

        public ItemPedido(String produtoId, String nomeProduto, int quantidade) {
            this.produtoId = produtoId;
            this.nomeProduto = nomeProduto;
            this.quantidade = quantidade;
        }

        public String getProdutoId() { return produtoId; }
        public String getNomeProduto() { return nomeProduto; }
        public int getQuantidade() { return quantidade; }
        public void setProdutoId(String produtoId) { this.produtoId = produtoId; }
        public void setNomeProduto(String nomeProduto) { this.nomeProduto = nomeProduto; }
        public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    }
}
