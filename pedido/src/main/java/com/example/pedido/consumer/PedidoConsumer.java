package com.example.pedido.consumer;

import com.example.pedido.dto.ConfirmacaoDTO;
import lombok.AllArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class PedidoConsumer {

    @RabbitListener(queues = "${app.rabbitmq.filaConfirmacao}")
    public void receberConfirmacao(ConfirmacaoDTO confirmacaoDTO) {
        System.out.println("Confirmação recebida: Pedido "
                + confirmacaoDTO.getPedidoId()
                + " - Status: " + confirmacaoDTO.getStatus());
    }
}
