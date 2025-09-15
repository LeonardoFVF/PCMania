package br.inatel.leonardo.pcmania;

public class HardwareBasico {

    private String processador;
    private String memoriaRam;
    private String hd;

    public HardwareBasico(String processador, String memoriaRam, String hd) {
        this.processador = processador;
        this.memoriaRam = memoriaRam;
        this.hd = hd;
    }

    @Override
    public String toString() {
        return "Processador: " + processador + ", Memória RAM: " + memoriaRam + ", HD: " + hd;
    }
}
