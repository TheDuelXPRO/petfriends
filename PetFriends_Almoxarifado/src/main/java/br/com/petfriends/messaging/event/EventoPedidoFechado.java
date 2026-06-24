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

    public String getPedidoId() { return pedidoId; }
    public String getNumeroPedido() { return numeroPedido; }
    public String getClienteId() { return clienteId; }
    public LocalDateTime getOcorridoEm() { return ocorridoEm; }
    public List<ItemPedido> getItens() { return itens; }

    public void setPedidoId(String v) { this.pedidoId = v; }
    public void setNumeroPedido(String v) { this.numeroPedido = v; }
    public void setClienteId(String v) { this.clienteId = v; }
    public void setOcorridoEm(LocalDateTime v) { this.ocorridoEm = v; }
    public void setItens(List<ItemPedido> v) { this.itens = v; }

    public static class ItemPedido {
        private String produtoId, nomeProduto;
        private int quantidade;
        public ItemPedido() {}
        public String getProdutoId() { return produtoId; }
        public String getNomeProduto() { return nomeProduto; }
        public int getQuantidade() { return quantidade; }
        public void setProdutoId(String v) { this.produtoId = v; }
        public void setNomeProduto(String v) { this.nomeProduto = v; }
        public void setQuantidade(int v) { this.quantidade = v; }
    }
}
