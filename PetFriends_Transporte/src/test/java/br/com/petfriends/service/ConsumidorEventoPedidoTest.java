package br.com.petfriends.service;

import br.com.petfriends.domain.entity.Entrega;
import br.com.petfriends.domain.valueobject.Endereco;
import br.com.petfriends.messaging.consumer.ConsumidorEventoPedido;
import br.com.petfriends.repository.EntregaRepositorio;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ConsumidorEventoPedidoTest {

    @Mock
    private EntregaRepositorio entregaRepositorio;

    @InjectMocks
    private ConsumidorEventoPedido consumidor;

    @Test
    void deveCriarEntregaAoReceberPedidoDespachado() throws Exception {
        String mensagem = """
            {"pedidoId":"PED-001","numeroPedido":"PED-001","clienteId":"CLI-001",
             "ocorridoEm":"2026-06-15T11:00:00",
             "enderecoEntrega":{"logradouro":"Rua das Flores","numero":"100",
             "complemento":null,"cidade":"São Paulo","uf":"SP","cep":"01310100"},
             "itensDespachados":[{"produtoId":"PROD-001","descricao":"Ração","quantidade":2}]}
            """;
        when(entregaRepositorio.findByPedidoId("PED-001")).thenReturn(Optional.empty());
        consumidor.aoReceberPedidoDespachado(mensagem);
        ArgumentCaptor<Entrega> captor = ArgumentCaptor.forClass(Entrega.class);
        verify(entregaRepositorio, times(1)).save(captor.capture());
        assertEquals("PED-001", captor.getValue().getPedidoId());
        assertEquals(Entrega.StatusEntrega.ESTREVIADO, captor.getValue().getStatus());
    }

    @Test
    void deveIgnorarEventoDuplicado() throws Exception {
        String mensagem = """
            {"pedidoId":"PED-001","numeroPedido":"PED-001","clienteId":"CLI-001",
             "ocorridoEm":"2026-06-15T11:00:00",
             "enderecoEntrega":{"logradouro":"Rua X","numero":"1",
             "complemento":null,"cidade":"SP","uf":"SP","cep":"01310100"},
             "itensDespachados":[]}
            """;
        Entrega jaExistente = new Entrega("PED-001",
                new Endereco("Rua X", "1", null, "SP", "SP", "01310100"));
        when(entregaRepositorio.findByPedidoId("PED-001")).thenReturn(Optional.of(jaExistente));
        consumidor.aoReceberPedidoDespachado(mensagem);
        verify(entregaRepositorio, never()).save(any());
    }
}
