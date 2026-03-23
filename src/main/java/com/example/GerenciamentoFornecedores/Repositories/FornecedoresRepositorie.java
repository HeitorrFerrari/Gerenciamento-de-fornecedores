package com.example.GerenciamentoFornecedores.Repositories;

import com.example.GerenciamentoFornecedores.Models.FornecedoresModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FornecedoresRepositorie extends JpaRepository<FornecedoresModel,Long> {
}
