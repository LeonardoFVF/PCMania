package br.inatel.leonardo.pcmania;

public class SistemaOperacional {

    private String nome;

    public SistemaOperacional(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Sistema Operacional: " + nome;
    }
}
