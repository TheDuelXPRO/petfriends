package br.com.petfriends.service;

import br.com.petfriends.domain.entity.ItemEstoque;
import br.com.petfriends.domain.valueobject.Quantidade;
import br.com.petfriends.messaging.consumer.ConsumidorEventoPedido;
import br.com.petfriends.repository.ItemEstoqueRepositorio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ConsumidorEventoPedidoTest {

    @Mock
    private ItemEstoqueRepositorio itemEstoqueRepositorio;

    @InjectMocks
    private ConsumidorEventoPedido consumidor;

    private ItemEstoque itemEstoque;

    @BeforeEach
    void configurar() {
        itemEstoque = new ItemEstoque("PROD-001", new Quantidade(100), "A-01");
    }

    @Test
    void deveReservarEstoqueAoReceberPedidoFechado() throws Exception {
        String mensagem = """
            {"pedidoId":"PED-001","numeroPedido":"PED-001","clienteId":"CLI-001",
             "ocorridoEm":"2026-06-15T10:00:00",
             "itens":[{"produtoId":"PROD-001","nomeProduto":"Ração","quantidade":10}]}
            """;
        when(itemEstoqueRepositorio.findByProdutoId("PROD-001")).thenReturn(Optional.of(itemEstoque));
        consumidor.aoReceberPedidoFechado(mensagem);
        assertEquals(90, itemEstoque.getQuantidade().getValor());
        verify(itemEstoqueRepositorio, times(1)).save(itemEstoque);
    }

    @Test
    void naoDeveSalvarQuandoProdutoNaoEncontrado() throws Exception {
        String mensagem = """
            {"pedidoId":"PED-002","numeroPedido":"PED-002","clienteId":"CLI-001",
             "ocorridoEm":"2026-06-15T10:00:00",
             "itens":[{"produtoId":"PROD-999","nomeProduto":"Inexistente","quantidade":5}]}
            """;
        when(itemEstoqueRepositorio.findByProdutoId("PROD-999")).thenReturn(Optional.empty());
        consumidor.aoReceberPedidoFechado(mensagem);
        verify(itemEstoqueRepositorio, never()).save(any());
    }
}
