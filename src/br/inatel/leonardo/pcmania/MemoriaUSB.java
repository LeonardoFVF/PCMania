package br.inatel.leonardo.pcmania;

public class MemoriaUSB {

    private String capacidade;

    public MemoriaUSB(String capacidade) {
        this.capacidade = capacidade;
    }

    @Override
    public String toString() {
        return "Memória USB: " + capacidade;
    }
}
