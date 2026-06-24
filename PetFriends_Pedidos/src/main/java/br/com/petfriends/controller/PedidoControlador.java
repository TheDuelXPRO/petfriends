package br.com.petfriends.controller;

import br.com.petfriends.domain.entity.Pedido;
import br.com.petfriends.domain.valueobject.ItemPedido;
import br.com.petfriends.messaging.event.EventoPedidoDespachado;
import br.com.petfriends.service.PedidoServico;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoControlador {

    private final PedidoServico pedidoServico;

    public PedidoControlador(PedidoServico pedidoServico) {
        this.pedidoServico = pedidoServico;
    }

    @PostMapping
    public ResponseEntity<Pedido> criarPedido(@RequestBody CriarPedidoRequisicao requisicao) {
        Pedido pedido = pedidoServico.criarPedido(
                requisicao.numeroPedido(),
                requisicao.clienteId(),
                requisicao.itens());
        return ResponseEntity.status(HttpStatus.CREATED).body(pedido);
    }

    @PutMapping("/{numeroPedido}/fechar")
    public ResponseEntity<Pedido> fecharPedido(@PathVariable String numeroPedido) {
        return ResponseEntity.ok(pedidoServico.fecharPedido(numeroPedido));
    }

    @PutMapping("/{numeroPedido}/iniciar-preparacao")
    public ResponseEntity<Pedido> iniciarPreparacao(@PathVariable String numeroPedido) {
        return ResponseEntity.ok(pedidoServico.iniciarPreparacao(numeroPedido));
    }

    @PutMapping("/{numeroPedido}/despachar")
    public ResponseEntity<Pedido> despacharPedido(@PathVariable String numeroPedido,
                                                   @RequestBody EventoPedidoDespachado.EnderecoEntrega endereco) {
        return ResponseEntity.ok(pedidoServico.despacharPedido(numeroPedido, endereco));
    }

    @PutMapping("/{numeroPedido}/cancelar")
    public ResponseEntity<Pedido> cancelarPedido(@PathVariable String numeroPedido) {
        return ResponseEntity.ok(pedidoServico.cancelarPedido(numeroPedido));
    }

    @PutMapping("/{numeroPedido}/confirmar-entrega")
    public ResponseEntity<Pedido> confirmarEntrega(@PathVariable String numeroPedido) {
        return ResponseEntity.ok(pedidoServico.confirmarEntrega(numeroPedido));
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Pedido>> listarPorCliente(@PathVariable String clienteId) {
        return ResponseEntity.ok(pedidoServico.listarPorCliente(clienteId));
    }

    @GetMapping("/{numeroPedido}")
    public ResponseEntity<Pedido> buscarPedido(@PathVariable String numeroPedido) {
        return ResponseEntity.ok(pedidoServico.buscarPorNumero(numeroPedido));
    }

    public record CriarPedidoRequisicao(String numeroPedido, String clienteId, List<ItemPedido> itens) {}
}
