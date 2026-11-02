package modulo2_encapsulamento.classes_e_objetos;

public class Planta {

    // atributos: o que cada planta guarda (public por enquanto; o motivo é o tema do Guia 6)
    public String nome;
    public double alturaCm;
    public boolean regadaHoje;

    // métodos: o que cada planta sabe fazer
    public void crescer(double cm) {
        alturaCm = alturaCm + cm;
    }

    public void regar() {
        regadaHoje = true;
    }

    public String descrever() {
        return nome + ": " + alturaCm + " cm, " + (regadaHoje ? "regada" : "sem regar");
    }
}
