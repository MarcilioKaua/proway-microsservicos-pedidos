package com.example.pedido.controller;

import com.example.pedido.dto.PedidoDTO;
import com.example.pedido.model.Pedido;
import com.example.pedido.service.PedidoService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@AllArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;

    @PostMapping
    public ResponseEntity<Pedido> criarPedido(@RequestBody PedidoDTO pedidoDTO) {
        Pedido pedidoCriado = pedidoService.criarPedido(pedidoDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoCriado);
    }

    @GetMapping
    public ResponseEntity<List<Pedido>> listarPedidos() {
        List<Pedido> pedidos = pedidoService.listarPedidos();
        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPedido(@PathVariable Long id) {
        return pedidoService.listarPedidos()
                .stream()
                .filter(p -> p.getIdPedido().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Pedido> atualizarStatus(@PathVariable Long id,
                                                  @RequestParam String status) {
        Pedido pedido = pedidoService.listarPedidos()
                .stream()
                .filter(p -> p.getIdPedido().equals(id))
                .findFirst()
                .orElse(null);

        if (pedido == null) {
            return ResponseEntity.notFound().build();
        }

        pedido.setStatus(status);
        pedidoService.listarPedidos();
        return ResponseEntity.ok(pedido);
    }
}
