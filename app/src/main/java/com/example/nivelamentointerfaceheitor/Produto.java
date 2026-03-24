package com.example.nivelamentointerfaceheitor;

import android.util.Log;

public class Produto implements iCRUD {

    private String nome;
    private String fornecedor;

    @Override
    public void incluir() {
        Log.i(Api.TAG, "incluir: Produto");
    }

    @Override
    public void alternar() {
        Log.i(Api.TAG, "alternar: Produto");
    }

    @Override
    public void deletar() {
        Log.i(Api.TAG, "deletar: Produto");
    }

    @Override
    public void listar() {
        Log.i(Api.TAG, "listar: Produto");
    }

    // getters e setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(String fornecedor) {
        this.fornecedor = fornecedor;
    }
}