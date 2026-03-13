package com.example.demo.services;

import com.example.demo.models.ProdutoModel;
import com.example.demo.repository.ProdutoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private static final Logger log = LoggerFactory.getLogger(ProdutoService.class);
    @Autowired
    private ProdutoRepository produtoRepository;

    public ProdutoModel criarProduto (ProdutoModel produtoModel){
        return produtoRepository.save(produtoModel);
    }
    public List<ProdutoModel> buscarProdutos(){
        return produtoRepository.findAll();
    }

    public void deletarProduto(Long id){
        produtoRepository.deleteById(id);
    }

    public ProdutoModel atualizarProduto (Long id, ProdutoModel produtoModel){
        ProdutoModel newProduto = produtoRepository.findById(id).get();
        newProduto.setNome(produtoModel.getNome());
        newProduto.setQuatidadeEmEstoque(produtoModel.getQuatidadeEmEstoque());
        return produtoRepository.save(newProduto);
    }
}
