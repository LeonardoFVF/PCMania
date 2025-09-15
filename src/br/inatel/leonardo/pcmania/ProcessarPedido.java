package br.inatel.leonardo.pcmania;

public class ProcessarPedido {

    public static void processarPedido(Computador[] computadores) {
 
        System.out.println("Pedido enviado...");
 
        System.out.println("Detalhes do pedido:");
        for (Computador computador : computadores) {
            if (computador != null) {
                System.out.println(computador);  
            }
        }
    }
}