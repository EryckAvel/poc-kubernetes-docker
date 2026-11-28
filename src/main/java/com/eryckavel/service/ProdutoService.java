package com.eryckavel.service;

import com.eryckavel.dto.request.ProdutoRequest;
import com.eryckavel.dto.response.ProdutoResponse;
import com.eryckavel.mapper.ProdutoMapper;
import com.eryckavel.model.Produto;
import com.eryckavel.repository.ProdutoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProdutoService {

    private static final Logger log = LogManager.getLogger(ProdutoService.class);

    private final ProdutoRepository produtoRepository;
    private final ProdutoMapper produtoMapper;

    public ProdutoService(ProdutoRepository produtoRepository, ProdutoMapper produtoMapper) {
        this.produtoRepository = produtoRepository;
        this.produtoMapper = produtoMapper;
    }

    @Transactional(readOnly = true)
    public List<ProdutoResponse> listar() {
        return produtoRepository.findAll().stream().map(produtoMapper::toResponse).toList();
    }

    @Transactional
    public ProdutoResponse cadastrar(ProdutoRequest request) {
        Produto produto = produtoMapper.toEntity(request);
        return produtoMapper.toResponse(produtoRepository.save(produto));
    }

    @Transactional
    public ProdutoResponse atualizar(Long id, ProdutoRequest request) {
        Produto produto = produtoRepository.findById(id).orElseThrow(() -> {
                    log.warn("Produto não encontrado. id: {}", id);
                    return new EntityNotFoundException("Produto não encontrado.");
                });
        produtoMapper.updateEntity(request, produto);
        return produtoMapper.toResponse(produto);
    }

    @Transactional
    public void deletar(Long id) {
        Produto produto = produtoRepository.findById(id).orElseThrow(() -> {
                    log.warn("Produto não encontrado. id: {}", id);
                    return new EntityNotFoundException("Produto não encontrado.");
                });
        produtoRepository.delete(produto);
    }

}