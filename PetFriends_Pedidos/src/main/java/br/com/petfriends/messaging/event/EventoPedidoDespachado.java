package br.com.petfriends.messaging.event;

import java.time.LocalDateTime;
import java.util.List;

public class EventoPedidoDespachado {

    private String pedidoId;
    private String numeroPedido;
    private String clienteId;
    private LocalDateTime ocorridoEm;
    private EnderecoEntrega enderecoEntrega;
    private List<ItemDespachado> itensDespachados;

    public EventoPedidoDespachado() {}

    public EventoPedidoDespachado(String pedidoId, String numeroPedido, String clienteId,
                                   EnderecoEntrega enderecoEntrega, List<ItemDespachado> itensDespachados) {
        this.pedidoId = pedidoId;
        this.numeroPedido = numeroPedido;
        this.clienteId = clienteId;
        this.ocorridoEm = LocalDateTime.now();
        this.enderecoEntrega = enderecoEntrega;
        this.itensDespachados = itensDespachados;
    }

    public String getPedidoId() { return pedidoId; }
    public String getNumeroPedido() { return numeroPedido; }
    public String getClienteId() { return clienteId; }
    public LocalDateTime getOcorridoEm() { return ocorridoEm; }
    public EnderecoEntrega getEnderecoEntrega() { return enderecoEntrega; }
    public List<ItemDespachado> getItensDespachados() { return itensDespachados; }

    public void setPedidoId(String v) { this.pedidoId = v; }
    public void setNumeroPedido(String v) { this.numeroPedido = v; }
    public void setClienteId(String v) { this.clienteId = v; }
    public void setOcorridoEm(LocalDateTime v) { this.ocorridoEm = v; }
    public void setEnderecoEntrega(EnderecoEntrega v) { this.enderecoEntrega = v; }
    public void setItensDespachados(List<ItemDespachado> v) { this.itensDespachados = v; }

    public static class EnderecoEntrega {
        private String logradouro, numero, complemento, cidade, uf, cep;
        public EnderecoEntrega() {}
        public EnderecoEntrega(String logradouro, String numero, String complemento,
                                String cidade, String uf, String cep) {
            this.logradouro = logradouro; this.numero = numero; this.complemento = complemento;
            this.cidade = cidade; this.uf = uf; this.cep = cep;
        }
        public String getLogradouro() { return logradouro; }
        public String getNumero() { return numero; }
        public String getComplemento() { return complemento; }
        public String getCidade() { return cidade; }
        public String getUf() { return uf; }
        public String getCep() { return cep; }
        public void setLogradouro(String v) { this.logradouro = v; }
        public void setNumero(String v) { this.numero = v; }
        public void setComplemento(String v) { this.complemento = v; }
        public void setCidade(String v) { this.cidade = v; }
        public void setUf(String v) { this.uf = v; }
        public void setCep(String v) { this.cep = v; }
    }

    public static class ItemDespachado {
        private String produtoId, descricao;
        private int quantidade;
        public ItemDespachado() {}
        public ItemDespachado(String produtoId, String descricao, int quantidade) {
            this.produtoId = produtoId; this.descricao = descricao; this.quantidade = quantidade;
        }
        public String getProdutoId() { return produtoId; }
        public String getDescricao() { return descricao; }
        public int getQuantidade() { return quantidade; }
        public void setProdutoId(String v) { this.produtoId = v; }
        public void setDescricao(String v) { this.descricao = v; }
        public void setQuantidade(int v) { this.quantidade = v; }
    }
}
