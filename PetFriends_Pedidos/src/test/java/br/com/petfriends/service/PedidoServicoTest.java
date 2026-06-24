package br.com.petfriends.service;

import br.com.petfriends.domain.entity.Pedido;
import br.com.petfriends.domain.valueobject.ItemPedido;
import br.com.petfriends.messaging.publisher.PublicadorEventoPedido;
import br.com.petfriends.repository.PedidoRepositorio;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PedidoServicoTest {

    @Mock
    private PedidoRepositorio pedidoRepositorio;

    @Mock
    private PublicadorEventoPedido publicadorEventoPedido;

    @InjectMocks
    private PedidoServico pedidoServico;

    @Test
    void deveCriarPedidoComSucesso() {
        List<ItemPedido> itens = List.of(
                new ItemPedido("PROD-001", "Ração", 2, new BigDecimal("50.00")));

        Pedido pedidoSalvo = new Pedido("PED-001", "CLI-001");
        itens.forEach(pedidoSalvo::adicionarItem);

        when(pedidoRepositorio.save(any())).thenReturn(pedidoSalvo);

        Pedido resultado = pedidoServico.criarPedido("PED-001", "CLI-001", itens);

        assertEquals(Pedido.StatusPedido.NOVO, resultado.getStatus());
        verify(pedidoRepositorio, times(1)).save(any());
    }

    @Test
    void deveFecharPedidoEPublicarEvento() {
        Pedido pedido = new Pedido("PED-001", "CLI-001");
        pedido.adicionarItem(new ItemPedido("PROD-001", "Ração", 1, new BigDecimal("50.00")));

        when(pedidoRepositorio.findByNumeroPedido("PED-001")).thenReturn(Optional.of(pedido));
        when(pedidoRepositorio.save(any())).thenReturn(pedido);

        pedidoServico.fecharPedido("PED-001");

        assertEquals(Pedido.StatusPedido.FECHADO, pedido.getStatus());
        verify(publicadorEventoPedido, times(1)).publicarPedidoFechado(any());
    }

    @Test
    void deveLancarExcecaoQuandoPedidoNaoEncontrado() {
        when(pedidoRepositorio.findByNumeroPedido("PED-999")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> pedidoServico.fecharPedido("PED-999"));
    }
}
