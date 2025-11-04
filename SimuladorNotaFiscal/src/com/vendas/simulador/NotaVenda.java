package com.vendas.simulador; 

import java.util.ArrayList;
import java.util.List;

public class NotaVenda {
    
    private List<ItemVenda> itensVenda;

    public NotaVenda() {
        this.itensVenda = new ArrayList<>();
    }

    public void adicionarItem(String nomeProduto, double precoUnitario, int quantidade) {
        ItemVenda novoItem = new ItemVenda(nomeProduto, precoUnitario, quantidade);
        this.itensVenda.add(novoItem);
    }
    
    public double calcularValorTotal() {
        double valorTotal = 0.0;
        for (ItemVenda item : itensVenda) {
            valorTotal += item.calcularSubtotal(); 
        }
        return valorTotal;
    }

    public List<ItemVenda> getItensVenda() {
        return itensVenda;
    }
}