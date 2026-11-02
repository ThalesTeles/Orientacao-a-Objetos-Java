package modulo2_encapsulamento.pilares;

public class Planta {

    private String nome;
    private double alturaCm;

    // construtor: bloco executado pelo new (Guia 5)
    public Planta(String nome, double alturaCm) {
        this.nome = nome;
        this.alturaCm = alturaCm;
    }

    public String getNome() {
        return nome;
    }

    public double getAlturaCm() {
        return alturaCm;
    }

    // encapsulamento: a regra "só cresce" fica dentro da classe
    public boolean crescer(double cm) {
        if (cm <= 0) {
            return false;
        }
        alturaCm = alturaCm + cm;
        return true;
    }

    public String descrever() {
        return nome + ": " + alturaCm + " cm";
    }
}
