package br.com.petfriends.messaging.publisher;

import br.com.petfriends.messaging.event.EventoPedidoDespachado;
import br.com.petfriends.messaging.event.EventoPedidoFechado;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PublicadorEventoPedido {

    private static final Logger logger = LoggerFactory.getLogger(PublicadorEventoPedido.class);

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper mapeadorJson;

    @Value("${topicos.pedido-fechado}")
    private String topicoPedidoFechado;

    @Value("${topicos.pedido-despachado}")
    private String topicoPedidoDespachado;

    public PublicadorEventoPedido(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
        this.mapeadorJson = new ObjectMapper();
        this.mapeadorJson.registerModule(new JavaTimeModule());
    }

    public void publicarPedidoFechado(EventoPedidoFechado evento) {
        try {
            String mensagem = mapeadorJson.writeValueAsString(evento);
            kafkaTemplate.send(topicoPedidoFechado, evento.getPedidoId(), mensagem);
            logger.info("Evento PedidoFechado publicado: pedidoId={}", evento.getPedidoId());
        } catch (Exception e) {
            logger.error("Erro ao publicar evento PedidoFechado: {}", e.getMessage());
        }
    }

    public void publicarPedidoDespachado(EventoPedidoDespachado evento) {
        try {
            String mensagem = mapeadorJson.writeValueAsString(evento);
            kafkaTemplate.send(topicoPedidoDespachado, evento.getPedidoId(), mensagem);
            logger.info("Evento PedidoDespachado publicado: pedidoId={}", evento.getPedidoId());
        } catch (Exception e) {
            logger.error("Erro ao publicar evento PedidoDespachado: {}", e.getMessage());
        }
    }
}
