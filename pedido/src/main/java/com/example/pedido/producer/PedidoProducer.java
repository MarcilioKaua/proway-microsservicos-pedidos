package com.example.pedido.producer;

import com.example.pedido.dto.PedidoMensagemDTO;
import lombok.AllArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PedidoProducer {

    private final RabbitTemplate rabbitTemplate;

    @Value("${app.rabbitmq.filaPedidos}")
    private String filaPedidos;

    public PedidoProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void enviarMensagemProduto(PedidoMensagemDTO pedidoMensagemDTO) {
        rabbitTemplate.convertAndSend(filaPedidos, pedidoMensagemDTO);
    }
}
