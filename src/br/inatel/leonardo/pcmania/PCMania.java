package br.inatel.leonardo.pcmania;

import java.util.Scanner;

public class PCMania {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Cliente cliente = new Cliente();
        final double matricula = 356.00;

        System.out.println("Bem-vindo à PCMania!");
        System.out.println("Digite seu nome:");
        cliente.setNome(scanner.nextLine());

        boolean continuar = true;
        while (continuar) {
            System.out.println("Escolha uma promoção de computador:");
            System.out.println("1 - Promoção 1");
            System.out.println("2 - Promoção 2");
            System.out.println("3 - Promoção 3");
            System.out.println("4 - Finalizar compra");
            System.out.print("Opção: ");
            int opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    cliente.adicionarProduto(new Computador("Promoção 1", matricula,
                            new HardwareBasico("Core i3", "4GB", "500GB"),
                            new SistemaOperacional("macOs Sequoia 64 bits"),
                            new MemoriaUSB("8GB")));
                    break;
                case 2:
                    cliente.adicionarProduto(new Computador("Promoção 2", matricula + 1234.00,
                            new HardwareBasico("Core i5", "8GB", "1TB"),
                            new SistemaOperacional("Windows 10 64 bits"),
                            new MemoriaUSB("16GB")));
                    break;
                case 3:
                    cliente.adicionarProduto(new Computador("Promoção 3", matricula + 5678.00,
                            new HardwareBasico("Core i7", "16GB", "2TB"),
                            new SistemaOperacional("Windows 10 64 bits "),
                            new MemoriaUSB("32GB")));
                    break;
                case 4:
                    // Finalizar compra
                    Computador[] computadoresComprados = cliente.getComputadoresComprados();
                    ProcessarPedido.processarPedido(computadoresComprados);
                    continuar = false;
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }

        scanner.close();
    }
}
