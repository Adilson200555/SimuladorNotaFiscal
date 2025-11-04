package com.vendas.simulador; 

import java.util.List;
import java.util.Scanner;

public class ControladorVendas {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        NotaVenda nota = new NotaVenda();
        boolean continuar = true;
        
        System.out.println("==================================================");
        System.out.println("  INÍCIO DA VENDA: DIGITE OS PRODUTOS (ou 'fim')  ");
        System.out.println("==================================================");

        while (continuar) {
            System.out.print("\nNome do Produto (ou 'fim' para encerrar): ");
            String nome = scanner.nextLine();
            
            if (nome.equalsIgnoreCase("fim")) {
                continuar = false;
                break;
            }

            try {
                System.out.print("Preço Unitário (ex: 4.99): R$ ");
                double preco = scanner.nextDouble();
                
                System.out.print("Quantidade: ");
                int qtd = scanner.nextInt();
                
                nota.adicionarItem(nome, preco, qtd);
                
            } catch (java.util.InputMismatchException e) {
                System.err.println("\nERRO: Entrada inválida para Preço ou Quantidade. Tente novamente.");
            } finally {
                scanner.nextLine(); 
            }
        }
        
        exibirNota(nota);
        scanner.close();
    }
    
    private static void exibirNota(NotaVenda nota) {
        List<ItemVenda> itens = nota.getItensVenda();
        double valorTotalVenda = nota.calcularValorTotal();
        
        if (itens.isEmpty()) {
            System.out.println("\nNenhum item foi registrado na venda.");
            return;
        }
        
        System.out.println("\n==================================================");
        System.out.println("            SUPERMERCADO GRASP EXPRESS            ");
        System.out.println("               CUPOM FISCAL SIMULADO              ");
        System.out.println("--------------------------------------------------");
        System.out.printf("%-5s %-25s %8s %8s%n", "QTD", "PRODUTO", "UNID.", "TOTAL");
        System.out.println("--------------------------------------------------");

        for (ItemVenda item : itens) {
            System.out.printf("%-5d %-25s R$ %5.2f R$ %6.2f%n", 
                item.getQuantidade(), 
                item.getNomeProduto(), 
                item.getPrecoUnitario(), 
                item.calcularSubtotal());
        }

        System.out.println("--------------------------------------------------");
        System.out.printf("%-39s R$ %7.2f%n", "VALOR TOTAL DA VENDA:", valorTotalVenda);
        System.out.println("==================================================");
        System.out.println("        OBRIGADO PELA COMPRA E VOLTE SEMPRE!      ");
    }
}