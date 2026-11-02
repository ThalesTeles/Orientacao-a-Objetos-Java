package modulo2_encapsulamento.construtores;

public class Planta {

    private String nome;
    private double alturaCm;
    private double litrosRecebidos;

    // construtor completo: o único que atribui e confere os valores
    public Planta(String nome, double alturaCm, double litrosRecebidos) {
        this.nome = nome;
        this.alturaCm = alturaCm < 0 ? 0 : alturaCm;
        this.litrosRecebidos = litrosRecebidos < 0 ? 0 : litrosRecebidos;
    }

    // os demais apenas completam o que falta e delegam
    public Planta(String nome, double alturaCm) {
        this(nome, alturaCm, 0);
    }

    public Planta(String nome) {
        this(nome, 10);
    }

    public Planta() {
        this("sem nome");
    }

    public void crescer(double cm) {
        if (cm > 0) {
            alturaCm = alturaCm + cm;
        }
    }

    // métodos sobrecarregados: mesmo nome, parâmetros diferentes
    public void regar() {
        regar(1);
    }

    public void regar(double litros) {
        if (litros > 0) {
            litrosRecebidos = litrosRecebidos + litros;
        }
    }

    public String descrever() {
        String rega = litrosRecebidos > 0 ? "regada com " + litrosRecebidos + " L" : "sem regar";
        return nome + ": " + alturaCm + " cm, " + rega;
    }
}
