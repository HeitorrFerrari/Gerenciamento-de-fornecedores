package com.example.GerenciamentoFornecedores.Models;

import jakarta.persistence.*;

@Entity(name = "Fornecedores")
@Table(name = "tb_fornecedores")

public class FornecedoresModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_fornecedor")
    private Long id;
    @Column(name = "cnpj_fornecedor")
    private String cnpj;
    private String nomeFantasia;
    private String contato;

    public FornecedoresModel() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getNomeFantasia() {
        return nomeFantasia;
    }

    public void setNomeFantasia(String nomeFantasia) {
        this.nomeFantasia = nomeFantasia;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }
}
