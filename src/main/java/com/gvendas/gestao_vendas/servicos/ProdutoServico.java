package com.gvendas.gestao_vendas.servicos;

import com.gvendas.gestao_vendas.entidades.Produto;
import com.gvendas.gestao_vendas.excecao.RegraNegocioException;
import com.gvendas.gestao_vendas.repositorio.ProdutoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoServico {
    @Autowired
    ProdutoRepositorio produtoRepositorio;

    @Autowired
    CategoriaServico categoriaServico;

    public List<Produto> listarTodos(Long codigoCategoria){
        return produtoRepositorio.findByCategoriaCodigo(codigoCategoria);
    }

    public Optional<Produto> buscarPorCodigo(Long codigo, Long codigoCategoria){
        return  produtoRepositorio.buscarPorCodigo(codigo, codigoCategoria);
    }

    public Produto salvarProduto(Produto produto){
        validarCategoriaDoProdutoExiste(produto.getCategoria().getCodigo());
        validarProdutoDuplicado(produto);
        return produtoRepositorio.save(produto);
    }

    private void validarProdutoDuplicado(Produto produto){
       boolean exists = produtoRepositorio.findByCategoriaCodigoAndDescricao(produto.getCategoria().getCodigo(), produto.getDescricao()).isPresent();
        if(exists){
            throw new RegraNegocioException(String.format("O produto %s já existe nessa categoria", produto.getDescricao()));
        }
    }

    private void validarCategoriaDoProdutoExiste(Long codigoCategoria){
        if(codigoCategoria == null){
            throw new RegraNegocioException("Categoria não pode ser nula.");
        }

        if(categoriaServico.buscarPorId(codigoCategoria).isEmpty()){
            throw new RegraNegocioException(String.format("A categoria de código %s informada não existe no cadastro", codigoCategoria));
        }
    }


}
