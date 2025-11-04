package com.vendas.simulador; 

public class ItemVenda {
    private String nomeProduto;
    private double precoUnitario;
    private int quantidade;
    
    public ItemVenda(String nomeProduto, double precoUnitario, int quantidade) {
        this.nomeProduto = nomeProduto;
        this.precoUnitario = precoUnitario;
        this.quantidade = quantidade;
    }
    
    public double calcularSubtotal() {
        return precoUnitario * quantidade;
    }
    
    public String getNomeProduto() {
        return nomeProduto;
    }
    
    public double getPrecoUnitario() {
        return precoUnitario;
    }
    
    public int getQuantidade() {
        return quantidade;
    }
}