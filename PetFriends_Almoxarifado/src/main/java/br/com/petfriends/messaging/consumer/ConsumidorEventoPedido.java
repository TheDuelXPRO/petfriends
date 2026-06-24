package br.com.petfriends.messaging.consumer;

import br.com.petfriends.domain.entity.ItemEstoque;
import br.com.petfriends.messaging.event.EventoPedidoFechado;
import br.com.petfriends.repository.ItemEstoqueRepositorio;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumidorEventoPedido {

    private static final Logger logger = LoggerFactory.getLogger(ConsumidorEventoPedido.class);

    private final ItemEstoqueRepositorio itemEstoqueRepositorio;
    private final ObjectMapper mapeadorJson;

    public ConsumidorEventoPedido(ItemEstoqueRepositorio itemEstoqueRepositorio) {
        this.itemEstoqueRepositorio = itemEstoqueRepositorio;
        this.mapeadorJson = new ObjectMapper();
        this.mapeadorJson.registerModule(new JavaTimeModule());
    }

    @KafkaListener(topics = "${topicos.pedido-fechado}", groupId = "${spring.kafka.consumer.group-id}")
    public void aoReceberPedidoFechado(String mensagem) {
        try {
            EventoPedidoFechado evento = mapeadorJson.readValue(mensagem, EventoPedidoFechado.class);
            logger.info("Evento recebido: pedidoId={}", evento.getPedidoId());

            for (EventoPedidoFechado.ItemPedido item : evento.getItens()) {
                ItemEstoque estoque = itemEstoqueRepositorio
                        .findByProdutoId(item.getProdutoId())
                        .orElseThrow(() -> new IllegalStateException(
                                "Produto não encontrado no estoque: " + item.getProdutoId()));
                estoque.reservar(item.getQuantidade());
                itemEstoqueRepositorio.save(estoque);
                logger.info("Estoque reservado: produtoId={} quantidade={}", item.getProdutoId(), item.getQuantidade());
            }
        } catch (Exception e) {
            logger.error("Erro ao processar evento PedidoFechado: {}", e.getMessage());
        }
    }
}
