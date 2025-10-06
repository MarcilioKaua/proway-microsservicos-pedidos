package com.example.produto.mapper;

import com.example.produto.dto.ProdutoDTO;
import com.example.produto.model.Produto;

public class ProdutoMapper {

    public static ProdutoDTO toDTO(Produto produto) {
        return new ProdutoDTO(
                produto.getNome(),
                produto.getPreco(),
                produto.getQtdEstoque()
        );
    }

    public static Produto toEntity(ProdutoDTO dto) {
        Produto produto = new Produto();
        produto.setNome(dto.getNome());
        produto.setPreco(dto.getPreco());
        produto.setQtdEstoque(dto.getQtdEstoque());
        return produto;
    }
}
