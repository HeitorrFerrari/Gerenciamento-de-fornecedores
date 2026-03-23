package com.example.GerenciamentoFornecedores.Services;

import com.example.GerenciamentoFornecedores.Models.FornecedoresModel;
import com.example.GerenciamentoFornecedores.Repositories.FornecedoresRepositorie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FornecedoresService {

    @Autowired
    private FornecedoresRepositorie fornecedoresRepositorie;

    public FornecedoresModel criarFornecedor(FornecedoresModel fornecedoresModel) {
        return fornecedoresRepositorie.save(fornecedoresModel);
    }

    public List<FornecedoresModel> buscarFornecedores() {
        return fornecedoresRepositorie.findAll();
    }

    public Optional<FornecedoresModel> buscarId(Long id) {
        return fornecedoresRepositorie.findById(id);
    }

    public void deletarFornecedor(Long id) {
        fornecedoresRepositorie.deleteById(id);
    }
}