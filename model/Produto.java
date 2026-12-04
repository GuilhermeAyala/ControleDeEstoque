package ControleDeEstoque.model;

public class Produto {
    Produto[] produtos = Produto[];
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
            System.out.print("");
        }
    }
    
    public static Produto mostrarProdutos(Produto[]){
        for(int i = 0; i < produtos.length; i++){
            return Produto[produtos];
        }
    }
}


