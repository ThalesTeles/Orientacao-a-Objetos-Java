package modulo2_encapsulamento.construtores;

public class Estufa {

    private String nome;
    private double temperaturaAlvoC = 25.0;   // inicializador na declaração
    private double[] leituras = new double[3]; // um array novo para cada Estufa
    private int quantidadeLeituras;

    public Estufa(String nome) {
        this.nome = nome;
    }

    public Estufa(String nome, double temperaturaAlvoC) {
        this(nome);
        this.temperaturaAlvoC = temperaturaAlvoC;
    }

    public void registrar(double temperaturaC) {
        if (quantidadeLeituras < leituras.length) {
            leituras[quantidadeLeituras] = temperaturaC;
            quantidadeLeituras++;
        }
    }

    public String descrever() {
        return nome + ": alvo " + temperaturaAlvoC + " °C, " + quantidadeLeituras + " de " + leituras.length + " leituras";
    }
}
