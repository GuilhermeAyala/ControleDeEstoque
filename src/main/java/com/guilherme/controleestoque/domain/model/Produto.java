package com.guilherme.controleestoque.domain.model;

public class Produto {
    Produto[] produtos;
    public String nome;
    public int valor;
    public ProdutoStatus statusProduto;

    public Produto(String nome, int valor, ProdutoStatus statusProduto){
        this.nome = nome;
        this.valor = valor;
        this.statusProduto = statusProduto;
    }

    public static Produto criarProduto(String nome, int valor, ProdutoStatus statusProduto){
        if(nome != null && valor != 0 && statusProduto != null){
            Produto novoProduto = new Produto(nome, valor, statusProduto);
            return novoProduto;
        }
        else{
            System.out.print("não foi possível criar o produto");
            return null;
        }
    }
    
    public static void mostrarProdutos(Produto[] produtos){
        for(int i = 0; i < produtos.length; i++){
            System.out.println(produtos[i].nome + "" + produtos[i].valor + "" + produtos[i].statusProduto);
        }
    }

}

//oque é o produto e quais regras de negócio ele possui