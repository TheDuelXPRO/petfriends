package br.com.petfriends.messaging.config;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import java.util.HashMap;
import java.util.Map;

@Configuration
public class KafkaConfiguracao {

    @Value("${spring.kafka.bootstrap-servers}")
    private String servidores;

    @Value("${spring.kafka.consumer.group-id}")
    private String grupoConsumidor;

    @Bean
    public ConsumerFactory<String, String> fabricaConsumidor() {
        Map<String, Object> propriedades = new HashMap<>();
        propriedades.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, servidores);
        propriedades.put(ConsumerConfig.GROUP_ID_CONFIG, grupoConsumidor);
        propriedades.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        propriedades.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        propriedades.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
        return new DefaultKafkaConsumerFactory<>(propriedades);
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, String> fabricaListenerKafka() {
        ConcurrentKafkaListenerContainerFactory<String, String> fabrica =
                new ConcurrentKafkaListenerContainerFactory<>();
        fabrica.setConsumerFactory(fabricaConsumidor());
        return fabrica;
    }
}
