package com.example.produto.producer;

import com.example.produto.dto.ConfirmacaoDTO;
import com.example.produto.enums.StatusConfirmacao;
import lombok.AllArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ProdutoProducer {

    private RabbitTemplate rabbitTemplate;

    @Value("${app.rabbitmq.filaConfirmacao}")
    private String filaConfirmacao;

    public ProdutoProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void enviarConfirmacao(Long pedidoId, StatusConfirmacao status) {
        ConfirmacaoDTO confirmacaoDTO = new ConfirmacaoDTO(pedidoId, status);
        rabbitTemplate.convertAndSend(filaConfirmacao, confirmacaoDTO);
    }
}
