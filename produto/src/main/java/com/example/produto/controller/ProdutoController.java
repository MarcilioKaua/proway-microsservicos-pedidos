package com.example.produto.controller;

import com.example.produto.dto.ProdutoDTO;
import com.example.produto.service.ProdutoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ProdutoDTO> criarProduto(@RequestBody ProdutoDTO produtoDTO) {
        return ResponseEntity.ok(service.cadastrar(produtoDTO));
    }

    @GetMapping
    public ResponseEntity<List<ProdutoDTO>> listarProdutos() {
        return ResponseEntity.ok(service.listarProdutos());
    }

    @PutMapping("/estoque/{id}")
    public ResponseEntity<ProdutoDTO> atualizarEstoque(@PathVariable Long id, @RequestParam Integer quantidade) {
        return ResponseEntity.ok(service.atualizarEstoque(id, quantidade));
    }

    @PutMapping("/vender/{id}")
    public ResponseEntity<ProdutoDTO> venderProduto(@PathVariable Long id, @RequestParam Integer quantidade) {
        return ResponseEntity.ok(service.reduzirEstoque(id, quantidade));
    }
}
