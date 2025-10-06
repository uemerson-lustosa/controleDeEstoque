package model;

import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Produto{
    Scanner scannerString = new Scanner(System.in);
    Scanner scannerNum = new Scanner(System.in);

    protected String nome;
    protected String descricao;
    protected int ID;
    protected int quantidade;
    protected float valor;
    protected LocalDateTime dataDeCadastro;
    protected LocalDateTime dataDeAtualizacao;
    protected LocalDateTime dataDeRemocao;

    public Produto(){}
    public Produto(String nome, String descricao, int ID, int quantidade, float valor){
        this.nome = nome;
        this.descricao = descricao;
        this.ID = 0;
        this.quantidade = quantidade;
        this.valor = valor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public float getValor() {
        return valor;
    }

    public void setValor(float valor) {
        this.valor = valor;
    }

    public LocalDateTime getDataDeCadastro() {
        return dataDeCadastro;
    }

    public void setDataDeCadastro(LocalDateTime dataDeCadastro) {
        this.dataDeCadastro = dataDeCadastro;
    }

    public LocalDateTime getDataDeAtualizacao() {
        return dataDeAtualizacao;
    }

    public void setDataDeAtualizacao(LocalDateTime dataDeAtualizacao) {
        this.dataDeAtualizacao = dataDeAtualizacao;
    }

    public LocalDateTime getDataDeRemocao() {
        return dataDeRemocao;
    }

    public void setDataDeRemocao(LocalDateTime dataDeRemocao) {
        this.dataDeRemocao = dataDeRemocao;
    }

    public void cadastrarProduto(){
        System.out.println("Nome: ");
        this.nome = scannerString.nextLine();
        System.out.println("Descricao: ");
        this.descricao = scannerString.nextLine();
        System.out.println("Quantidade: ");
        this.quantidade = scannerNum.nextInt();
        System.out.println("Valor: ");
        this.valor = scannerNum.nextFloat();
        this.ID +=1;
        System.out.println("Produto cadastrado com sucesso! ID: " + this.ID);
        this.dataDeCadastro = LocalDateTime.now();
    }

    public void mostrarProduto(){
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    System.out.println("Nome: " + this.nome);
    System.out.println("Descricao: " + this.descricao);
    System.out.println("ID: " + this.ID);
    System.out.println("Quantidade: " + this.quantidade);
    System.out.println("Valor: R$" + this.valor);
    System.out.println("Valor total em estoque: R$" + this.valor * this.quantidade);
    System.out.println("Data de cadastro: " + (this.dataDeCadastro != null ? this.dataDeCadastro.format(formatter) : "N/A"));
    System.out.println("Data de atualização: " + (this.dataDeAtualizacao != null ? this.dataDeAtualizacao.format(formatter) : "N/A"));
    System.out.println("Data de remoção: " + (this.dataDeRemocao != null ? this.dataDeRemocao.format(formatter) : "N/A"));
    }

    public void adicionarEstoque(int quantidade){
        this.quantidade += quantidade;
        System.out.println("Estoque atualizado! Quantidade atual: " + this.quantidade);
        this.dataDeAtualizacao = LocalDateTime.now();
    }

    public void removerEstoque(int quantidade){
        System.out.println("Informe a quantidade que você deseja remover: ");
        quantidade = scannerNum.nextInt();
        if(this.quantidade >= quantidade){
            this.quantidade -= quantidade;
            System.out.println("Estoque atualizado! Quantidade atual: " + this.quantidade);
        } else {
            System.out.println("Quantidade insuficiente em estoque!");
        }
        this.dataDeAtualizacao = LocalDateTime.now();
    }

    public void atualizarDadosDoProduto(){
        int opcao = 0;
        do{
            System.out.println("O que deseja atualizar?");
            System.out.println("1 - Nome");
            System.out.println("2 - Descricao");
            System.out.println("3 - Quantidade");
            System.out.println("4 - Valor");
            System.out.println("5 - Sair");
            opcao = scannerNum.nextInt();
            switch(opcao){
                case 1:
                    System.out.println("Novo nome: ");
                    this.nome = scannerString.nextLine();
                    System.out.println("Nome atualizado com sucesso!");
                    break;
                case 2:
                    System.out.println("Nova descricao: ");
                    this.descricao = scannerString.nextLine();
                    System.out.println("Descricao atualizada com sucesso!");
                    break;
                case 3:
                    System.out.println("Nova quantidade: ");
                    this.quantidade = scannerNum.nextInt();
                    System.out.println("Quantidade atualizada com sucesso!");
                    break;
                case 4:
                    System.out.println("Novo valor: ");
                    this.valor = scannerNum.nextFloat();
                    System.out.println("Valor atualizado com sucesso!");
                    break;
                case 5:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
            this.dataDeAtualizacao = LocalDateTime.now();
        } while(opcao != 5);
    }
}