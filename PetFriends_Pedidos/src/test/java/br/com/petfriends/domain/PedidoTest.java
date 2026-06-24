package br.com.petfriends.dominio;

import br.com.petfriends.domain.entity.Pedido;
import br.com.petfriends.domain.valueobject.ItemPedido;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    private Pedido pedido;
    private ItemPedido item;

    @BeforeEach
    void configurar() {
        pedido = new Pedido("PED-001", "CLI-001");
        item = new ItemPedido("PROD-001", "Ração Premium", 2, new BigDecimal("50.00"));
    }

    @Test
    void deveCriarPedidoComStatusNovo() {
        assertEquals(Pedido.StatusPedido.NOVO, pedido.getStatus());
        assertEquals("PED-001", pedido.getNumeroPedido());
        assertEquals("CLI-001", pedido.getClienteId());
    }

    @Test
    void deveFecharPedidoComSucesso() {
        pedido.adicionarItem(item);
        pedido.fechar();
        assertEquals(Pedido.StatusPedido.FECHADO, pedido.getStatus());
    }

    @Test
    void deveLancarExcecaoAoFecharPedidoSemItens() {
        assertThrows(IllegalStateException.class, pedido::fechar);
    }

    @Test
    void deveIniciarPreparacaoComSucesso() {
        pedido.adicionarItem(item);
        pedido.fechar();
        pedido.iniciarPreparacao();
        assertEquals(Pedido.StatusPedido.EM_PREPARACAO, pedido.getStatus());
    }

    @Test
    void deveDespacharPedidoComSucesso() {
        pedido.adicionarItem(item);
        pedido.fechar();
        pedido.iniciarPreparacao();
        pedido.despachar();
        assertEquals(Pedido.StatusPedido.ESTREVIADO, pedido.getStatus());
    }

    @Test
    void deveCancelarPedidoFechado() {
        pedido.adicionarItem(item);
        pedido.fechar();
        pedido.cancelar();
        assertEquals(Pedido.StatusPedido.CANCELADO, pedido.getStatus());
    }

    @Test
    void deveCancelarPedidoEmPreparacao() {
        pedido.adicionarItem(item);
        pedido.fechar();
        pedido.iniciarPreparacao();
        pedido.cancelar();
        assertEquals(Pedido.StatusPedido.CANCELADO, pedido.getStatus());
    }

    @Test
    void deveCalcularValorTotalCorretamente() {
        pedido.adicionarItem(item);
        pedido.adicionarItem(new ItemPedido("PROD-002", "Brinquedo", 1, new BigDecimal("30.00")));
        assertEquals(new BigDecimal("130.00"), pedido.calcularValorTotal());
    }

    @Test
    void deveLancarExcecaoParaQuantidadeInvalida() {
        assertThrows(IllegalArgumentException.class, () ->
                new ItemPedido("PROD-001", "Ração", 0, new BigDecimal("50.00")));
    }
}
