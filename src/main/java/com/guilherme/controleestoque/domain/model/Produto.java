package ControleDeEstoque.src.main.java.com.guilherme.controleestoque.domain.model;

public class Produto {
    Produto[] produtos;
    public String nome;
    public int valor;

    public Produto(String nome, int valor){
        this.nome = nome;
        this.valor = valor;
    }

    public static Produto criarProduto(String nome, int valor){
        if(nome != null && valor != 0){
            Produto novoProduto = new Produto(nome, valor);
            return novoProduto;
        }
        else{
            System.out.print("não foi possível criar o produto");
            return null;
        }
    }
    
    public static void mostrarProdutos(Produto[] produtos){
        for(int i = 0; i < produtos.length; i++){
            System.out.println(produtos[i].nome + "" + produtos[i].valor);
        }
    }

}

//oque é o produto e quais regras de negócio ele possui