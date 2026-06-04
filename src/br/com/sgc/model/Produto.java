package br.com.sgc.model;

// Seus atributos aqui (ex: id, nome, preco)
public class Produto {

    private String nome;
    private double preco;
    private int    estoque;

    //Construtor padrão
    public Produto(){

    }

    //Construtor preenchido
    public Produto(String nome, double preco, int estoque){
        this.nome    = nome;
        this.preco   = preco;
        this.estoque = estoque;
    }

    //Getters
    public String getNome(){
        return nome;
    }

    public double getPreco(){
        return preco;
    }

    public int getEstoque(){
        return estoque;
    }

    //Setters
    public void setNome(String nome){
        this.nome = nome;
    }

    public void setPreco(double preco){
        this.preco = preco;
    }

    public void setEstoque(int estoque){
        this.estoque = estoque;
    }
}