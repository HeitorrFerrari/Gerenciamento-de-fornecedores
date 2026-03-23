package com.example.GerenciamentoFornecedores.Controllers;


import com.example.GerenciamentoFornecedores.Models.FornecedoresModel;
import com.example.GerenciamentoFornecedores.Services.FornecedoresService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController("/fornecedores")
public class FornecedorController {

    private FornecedoresService fornecedoresService;

    @PostMapping
    public ResponseEntity<FornecedoresModel> criarAluno(@RequestBody FornecedoresModel produtoModel) {

        FornecedoresModel request = fornecedoresService.criarFornecedor(produtoModel);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(produtoModel.getId())
                .toUri();
        return ResponseEntity.created(uri).body(request);
    }

    @GetMapping
    public ResponseEntity<List<FornecedoresModel>> buscarFornecedores () {
        List<FornecedoresModel> request = fornecedoresService.buscarFornecedores();
        return ResponseEntity.ok().body(request);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<FornecedoresModel>> buscarPorId(@PathVariable Long id) {
        Optional<FornecedoresModel> request = fornecedoresService.buscarId(id);
        return ResponseEntity.ok().body(request);
    }

    @DeleteMapping
    public ResponseEntity<?> deletarFornecedor(@PathVariable Long id) {
        fornecedoresService.deletarFornecedor(id);
        return ResponseEntity.noContent().build();
    }
}
