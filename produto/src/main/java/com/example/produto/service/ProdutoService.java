package com.example.produto.service;

import com.example.produto.dto.ProdutoDTO;
import com.example.produto.mapper.ProdutoMapper;
import com.example.produto.model.Produto;
import com.example.produto.repository.ProdutoRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public ProdutoDTO cadastrar(ProdutoDTO produtoDTO) {
        Produto produto = ProdutoMapper.toEntity(produtoDTO);
        Produto salvo = produtoRepository.save(produto);
        return ProdutoMapper.toDTO(salvo);
    }

    public List<ProdutoDTO> listarProdutos() {
        return produtoRepository.findAll()
                .stream()
                .map(ProdutoMapper::toDTO)
                .toList();
    }

    public ProdutoDTO atualizarEstoque(Long id, Integer novaQuantidade) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        produto.setQtdEstoque(novaQuantidade);

        Produto produtoAtualizado = produtoRepository.save(produto);
        return ProdutoMapper.toDTO(produtoAtualizado);
    }

    public ProdutoDTO reduzirEstoque(Long id, Integer quantidadeVendida) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        if (produto.getQtdEstoque() < quantidadeVendida) {
            throw new RuntimeException("Estoque insuficiente");
        }

        produto.setQtdEstoque(produto.getQtdEstoque() - quantidadeVendida);
        Produto produtoAtualizado = produtoRepository.save(produto);

        return ProdutoMapper.toDTO(produtoAtualizado);
    }
}
