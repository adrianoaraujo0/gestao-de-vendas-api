package com.gvendas.gestao_vendas.controladores;

import com.gvendas.gestao_vendas.entidades.Produto;
import com.gvendas.gestao_vendas.servicos.ProdutoServico;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.security.ProtectionDomain;
import java.util.List;
import java.util.Optional;

@Api(tags = "Produto")
@RestController
@RequestMapping("/categoria{codigoCategoria}/produto")
public class ProdutoControlador {

    @Autowired
    ProdutoServico produtoServico;


    @GetMapping
    @ApiOperation(value = "Listar", nickname = "listarTodas")
    public ResponseEntity<List<Produto>> listar(@PathVariable Long codigoCategoria){
//        return produtoServico.listarTodos(codigoCategoria);
        List<Produto> produtos = produtoServico.listarTodos(codigoCategoria);
        return ResponseEntity.status(HttpStatus.OK).body(produtos);
    }

    @GetMapping("/{codigo}")
    @ApiOperation(value = "Listar por código", nickname = "BuscarPorCodigo")
    public ResponseEntity<Produto> buscarPorCodigo(@PathVariable Long codigoCategoria ,@PathVariable Long codigo){
        Optional<Produto> produtoEncontrado = produtoServico.buscarPorCodigo(codigo, codigoCategoria);

         return produtoEncontrado
                .map(ResponseEntity::ok)
                 .orElseThrow();
    }

    @PostMapping
    @ApiOperation(value = "Salvar produto", nickname = "SalvarProduto")
    public ResponseEntity<Produto> salvarProduto(@Valid @RequestBody Produto produto){
        Produto salvarProduto = produtoServico.salvarProduto(produto);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvarProduto);
    }


}
