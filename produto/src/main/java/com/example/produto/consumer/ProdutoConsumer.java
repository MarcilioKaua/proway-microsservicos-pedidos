package com.example.produto.consumer;

import com.example.produto.dto.PedidoMensagemDTO;
import com.example.produto.enums.StatusConfirmacao;
import com.example.produto.producer.ProdutoProducer;
import com.example.produto.service.ProdutoService;
import lombok.AllArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ProdutoConsumer {

    @Autowired
    private ProdutoService produtoService;
    @Autowired
    private ProdutoProducer produtoProducer;

    @Value("${app.rabbitmq.filaPedidos}")
    private String filaPedidos;

    public ProdutoConsumer(ProdutoService produtoService, ProdutoProducer produtoProducer) {
        this.produtoService = produtoService;
        this.produtoProducer = produtoProducer;
    }

    @RabbitListener(queues = "${app.rabbitmq.filaPedidos}")
    public void processarPedido(PedidoMensagemDTO pedidoMensagemDTO) {
        try {
            produtoService.reduzirEstoque(pedidoMensagemDTO.getProdutoId(), pedidoMensagemDTO.getQuantidade());
            produtoProducer.enviarConfirmacao(pedidoMensagemDTO.getPedidoId(), StatusConfirmacao.OK);
        } catch (RuntimeException e) {
            produtoProducer.enviarConfirmacao(pedidoMensagemDTO.getPedidoId(), StatusConfirmacao.FALHA);
        }
    }
}
