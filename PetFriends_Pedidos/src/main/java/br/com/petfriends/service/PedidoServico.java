package br.com.petfriends.service;

import br.com.petfriends.domain.entity.Pedido;
import br.com.petfriends.domain.valueobject.ItemPedido;
import br.com.petfriends.messaging.event.EventoPedidoDespachado;
import br.com.petfriends.messaging.event.EventoPedidoFechado;
import br.com.petfriends.messaging.publisher.PublicadorEventoPedido;
import br.com.petfriends.repository.PedidoRepositorio;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PedidoServico {

    private final PedidoRepositorio pedidoRepositorio;
    private final PublicadorEventoPedido publicadorEventoPedido;

    public PedidoServico(PedidoRepositorio pedidoRepositorio,
                          PublicadorEventoPedido publicadorEventoPedido) {
        this.pedidoRepositorio = pedidoRepositorio;
        this.publicadorEventoPedido = publicadorEventoPedido;
    }

    @Transactional
    public Pedido criarPedido(String numeroPedido, String clienteId, List<ItemPedido> itens) {
        Pedido pedido = new Pedido(numeroPedido, clienteId);
        itens.forEach(pedido::adicionarItem);
        return pedidoRepositorio.save(pedido);
    }

    @Transactional
    public Pedido fecharPedido(String numeroPedido) {
        Pedido pedido = buscarPorNumero(numeroPedido);
        pedido.fechar();
        pedidoRepositorio.save(pedido);

        List<EventoPedidoFechado.ItemPedido> itensEvento = pedido.getItens().stream()
                .map(i -> new EventoPedidoFechado.ItemPedido(
                        i.getProdutoId(), i.getNomeProduto(), i.getQuantidade()))
                .collect(Collectors.toList());

        publicadorEventoPedido.publicarPedidoFechado(
                new EventoPedidoFechado(
                        pedido.getId().toString(),
                        pedido.getNumeroPedido(),
                        pedido.getClienteId(),
                        itensEvento));
        return pedido;
    }

    @Transactional
    public Pedido iniciarPreparacao(String numeroPedido) {
        Pedido pedido = buscarPorNumero(numeroPedido);
        pedido.iniciarPreparacao();
        return pedidoRepositorio.save(pedido);
    }

    @Transactional
    public Pedido despacharPedido(String numeroPedido, EventoPedidoDespachado.EnderecoEntrega endereco) {
        Pedido pedido = buscarPorNumero(numeroPedido);
        pedido.despachar();
        pedidoRepositorio.save(pedido);

        List<EventoPedidoDespachado.ItemDespachado> itensEvento = pedido.getItens().stream()
                .map(i -> new EventoPedidoDespachado.ItemDespachado(
                        i.getProdutoId(), i.getNomeProduto(), i.getQuantidade()))
                .collect(Collectors.toList());

        publicadorEventoPedido.publicarPedidoDespachado(
                new EventoPedidoDespachado(
                        pedido.getId().toString(),
                        pedido.getNumeroPedido(),
                        pedido.getClienteId(),
                        endereco,
                        itensEvento));
        return pedido;
    }

    @Transactional
    public Pedido cancelarPedido(String numeroPedido) {
        Pedido pedido = buscarPorNumero(numeroPedido);
        pedido.cancelar();
        return pedidoRepositorio.save(pedido);
    }

    @Transactional
    public Pedido confirmarEntrega(String numeroPedido) {
        Pedido pedido = buscarPorNumero(numeroPedido);
        pedido.confirmarEntrega();
        return pedidoRepositorio.save(pedido);
    }

    public Pedido buscarPorNumero(String numeroPedido) {
        return pedidoRepositorio.findByNumeroPedido(numeroPedido)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Pedido não encontrado: " + numeroPedido));
    }

    public List<Pedido> listarPorCliente(String clienteId) {
        return pedidoRepositorio.findByClienteId(clienteId);
    }
}
