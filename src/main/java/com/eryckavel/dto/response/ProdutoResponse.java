package com.eryckavel.dto.response;

public record ProdutoResponse(
        Long id,
        String codigoProduto,
        String descricao
) {
}