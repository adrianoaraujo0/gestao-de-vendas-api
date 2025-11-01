package com.gvendas.gestao_vendas.servicos;

import com.gvendas.gestao_vendas.entidades.Categoria;
import com.gvendas.gestao_vendas.excecao.RegraNegocioException;
import com.gvendas.gestao_vendas.repositorio.CategoriaRepositorio;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class CategoriaServico {

    @Autowired
    private CategoriaRepositorio categoriaRepositorio;

    public List<Categoria> listarTodas(){
        return categoriaRepositorio.findAll();
    }

    public Optional<Categoria> buscarPorId(Long id){
        return categoriaRepositorio.findById(id);
    };

    public Categoria salvar(Categoria categoria){
        validarCategoriaDuplicada (categoria);
        return categoriaRepositorio.save(categoria);
    }

    public Categoria atualizar(Long codigo,Categoria categoria){
        Categoria categoriaSalvar = validarCategoriaExiste(codigo);
        validarCategoriaDuplicada(categoria);
        BeanUtils.copyProperties(categoria, categoriaSalvar, "codigo");
        return categoriaRepositorio.save(categoriaSalvar);
    }

    public Categoria validarCategoriaExiste(Long codigo){
         Optional<Categoria> categoria = buscarPorId(codigo);
         if(categoria.isEmpty()){
             throw new EmptyResultDataAccessException(1);
         }

         return categoria.get();
    }

    public void deletar(Long codigo){
        categoriaRepositorio.deleteById(codigo);
    }

    public void validarCategoriaDuplicada(Categoria categoria) {
        Categoria categoriaEncontrada = categoriaRepositorio.findByNome(categoria.getNome());

        if(categoriaEncontrada != null && categoriaEncontrada.getCodigo() != categoria.getCodigo()){
            throw new RegraNegocioException(String.format("A categoria %s já está cadastrada", categoria.getNome().toUpperCase()));
        }
    }




}
