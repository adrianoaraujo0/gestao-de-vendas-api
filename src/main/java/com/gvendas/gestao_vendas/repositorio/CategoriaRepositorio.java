package com.gvendas.gestao_vendas.repositorio;

import com.gvendas.gestao_vendas.entidades.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoriaRepositorio extends JpaRepository<Categoria, Long> {
    Categoria findByNome(String nome);
}
