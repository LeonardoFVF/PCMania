package br.inatel.leonardo.pcmania;

public class Computador {

    private String nome;
    private double preco;
    private HardwareBasico hardware;
    private SistemaOperacional sistemaOperacional;
    private MemoriaUSB memoriaUSB;

    public Computador(String nome, double preco, HardwareBasico hardware, SistemaOperacional sistemaOperacional, MemoriaUSB memoriaUSB) {
        this.nome = nome;
        this.preco = preco;
        this.hardware = hardware;
        this.sistemaOperacional = sistemaOperacional;
        this.memoriaUSB = memoriaUSB;
    }

    public double getPreco() {
        return preco;
    }

    @Override
    public String toString() {
        return nome + " - Preço: R$ " + preco + "\n" + hardware + "\n" + sistemaOperacional + "\n" + memoriaUSB;
    }
}
