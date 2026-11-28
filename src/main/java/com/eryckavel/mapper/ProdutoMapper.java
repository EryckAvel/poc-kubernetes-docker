package com.eryckavel.mapper;

import com.eryckavel.dto.request.ProdutoRequest;
import com.eryckavel.dto.response.ProdutoResponse;
import com.eryckavel.model.Produto;
import org.springframework.stereotype.Component;

@Component
public class ProdutoMapper {

    public Produto toEntity(ProdutoRequest request) {
        Produto produto = new Produto();
        produto.setCodigoProduto(request.codigoProduto());
        produto.setDescricao(request.descricao());
        return produto;
    }

    public void updateEntity(ProdutoRequest request, Produto produto) {
        produto.setCodigoProduto(request.codigoProduto());
        produto.setDescricao(request.descricao());
    }

    public ProdutoResponse toResponse(Produto produto) {
        return new ProdutoResponse(
                produto.getId(),
                produto.getCodigoProduto(),
                produto.getDescricao()
        );
    }
}