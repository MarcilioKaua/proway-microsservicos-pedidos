package com.example.pedido.service;

import com.example.pedido.dto.PedidoDTO;
import com.example.pedido.dto.PedidoMensagemDTO;
import com.example.pedido.model.Pedido;
import com.example.pedido.producer.PedidoProducer;
import com.example.pedido.repository.PedidoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final PedidoProducer pedidoProducer;

    public Pedido criarPedido(PedidoDTO pedidoDTO) {
        Pedido pedido = new Pedido();
        pedido.setListaProdutos(pedidoDTO.getListaProdutos());
        pedido.setValorTotal(pedidoDTO.getValorTotal());
        pedido.setStatus("CRIADO");

        Pedido salvo = pedidoRepository.save(pedido);

        for (Long produtoId : pedidoDTO.getListaProdutos()) {
            PedidoMensagemDTO mensagem = new PedidoMensagemDTO(salvo.getIdPedido(), produtoId, 1); // quantidade = 1 por exemplo
            pedidoProducer.enviarMensagemProduto(mensagem);
        }

        return salvo;
    }

    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }
}
