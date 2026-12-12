package com.guilherme.controleestoque.domain.model;

public enum ProdutoStatus {
        Esgotado("esgotado"), Disponivel("disponível");

        public final String statusProduto;

        ProdutoStatus(String statusProduto){
            this.statusProduto = statusProduto;
        }

        public String getStatusProduto(){
            return statusProduto;
        }
    }