package com.example.miniapi;



public class Produto {
    
    private String nome;
    private double preco;


    public Produto(String nome, double preco){

        this.nome = nome;
        this.preco = preco;

    }


    public String GetNome(){
        return nome;
    }
    

    public double GetPreco(){
        return preco;
    }

}
