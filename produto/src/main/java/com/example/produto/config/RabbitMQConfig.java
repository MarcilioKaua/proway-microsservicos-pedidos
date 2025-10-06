package com.example.produto.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Value;

@Configuration

public class RabbitMQConfig {

    @Value("${app.rabbitmq.filaPedidos}")
    private String filaPedidos;

    @Value("${app.rabbitmq.filaConfirmacao}")
    private String filaConfirmacao;

    @Bean
    public Queue filaPedidos() {
        return new Queue(filaPedidos, true);
    }

    @Bean
    public Queue filaConfirmacao() {
        return new Queue(filaConfirmacao, true);
    }

    @Bean
    public Jackson2JsonMessageConverter jackson2JsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(jackson2JsonMessageConverter());
        return template;
    }
}
