package model;

import java.util.ArrayList;

public class Estoque {
    ArrayList<Produto> produtos;

    public Estoque(){
        produtos = new ArrayList<Produto>();
    }  

    public void adicionarProduto(Produto produto){
        produtos.add(produto);
    }

    public void removerProduto(Produto produto){
        produtos.remove(produto);
    }

    public ArrayList<Produto> getProdutos(){
        return produtos;
    }

    public void setProdutos(ArrayList<Produto> produtos){
        this.produtos = produtos;
    }
    
    public void listarProdutos(){
        for(Produto produto : produtos){
            System.out.println("Nome: " + produto.getNome() + ", Descrição: " + produto.getDescricao() + ", ID: " + produto.getID() + ", Quantidade: " + produto.getQuantidade() + ", Valor: " + produto.getValor());
        }
    }
}