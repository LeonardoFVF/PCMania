package br.inatel.leonardo.pcmania;

public class Cliente {

    private String nome;
    private Computador[] computadoresComprados;
    private int contador; // Para controlar a quantidade de computadores

    public Cliente() {
        // Inicializa o array com um tamanho máximo (exemplo: 10)
        this.computadoresComprados = new Computador[10]; 
        this.contador = 0;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void adicionarProduto(Computador computador) {
        // Adiciona o computador na próxima posição disponível
        if (contador < computadoresComprados.length) {
            computadoresComprados[contador] = computador;
            contador++;
        } else {
            System.out.println("Limite de computadores atingido.");
        }
    }

    public Computador[] getComputadoresComprados() {
        return this.computadoresComprados;
    }

    public int getContador() {
        return this.contador;
    }
    
    @Override
    public String toString() {
        double totalCompra = 0;
        StringBuilder sb = new StringBuilder();
        sb.append("Cliente: ").append(nome).append("\n");
        sb.append("Produtos comprados:\n");
        for (int i = 0; i < contador; i++) {
            sb.append(computadoresComprados[i]).append("\n");
            totalCompra += computadoresComprados[i].getPreco();
        }
        sb.append("Total da compra: R$ ").append(totalCompra);
        return sb.toString();
    }
}