package com.gvendas.gestao_vendas.controladores;
import com.gvendas.gestao_vendas.entidades.Categoria;
import com.gvendas.gestao_vendas.servicos.CategoriaServico;
import javax.validation.Valid;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Api(tags = "Categoria")
@RestController
@RequestMapping("/categoria")
public class CategoriaControlador {

    @Autowired
    private CategoriaServico categoriaServico;

    @GetMapping
    @ApiOperation(value = "Listar")
    public List<Categoria> listarTodas(){
        return categoriaServico.listarTodas();
    }

    @GetMapping("/{codigo}")
    @ApiOperation(value = "Listar por código")
    public ResponseEntity<Categoria> buscarPorId(@PathVariable Long codigo) {
        Optional<Categoria> categoria = categoriaServico.buscarPorId(codigo);

        return categoria
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ApiOperation(value = "Salvar")
    public ResponseEntity<Categoria> salvar(@Valid @RequestBody Categoria categoria){
        Categoria categoriaSalva = categoriaServico.salvar(categoria);
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaSalva);
    }

    @PutMapping("/{codigo}")
    @ApiOperation(value = "Atualizar")
    public  ResponseEntity<Categoria> atualizar(@Valid @PathVariable Long codigo, @RequestBody Categoria categoria){
        Categoria categoriaAtualizada = categoriaServico.atualizar(codigo, categoria);

        return ResponseEntity.ok(categoriaAtualizada);
    }

    @DeleteMapping("/{codigo}")
    @ApiOperation(value = "Deletar")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@Valid @PathVariable Long codigo){
        categoriaServico.deletar(codigo);
    }




}
