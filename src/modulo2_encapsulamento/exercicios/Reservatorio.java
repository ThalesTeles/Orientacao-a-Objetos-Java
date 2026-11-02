package modulo2_encapsulamento.exercicios;

// Invariante entre dois atributos: 1 <= capacidade e 0 <= nivel <= capacidade, em qualquer momento.
public class Reservatorio {

    private double capacidadeL;
    private double nivelL;

    // um reservatório sem capacidade não existe: a regra do projeto é capacidade mínima de 1 L
    public Reservatorio(double capacidadeL) {
        this.capacidadeL = capacidadeL >= 1 ? capacidadeL : 1;
    }

    public double getCapacidadeL() {
        return capacidadeL;
    }

    public double getNivelL() {
        return nivelL;
    }

    // não existe setNivelL: o nível só muda por encher e retirar
    public boolean encher(double litros) {
        if (litros <= 0 || nivelL + litros > capacidadeL) {
            return false;
        }
        nivelL = nivelL + litros;
        return true;
    }

    public boolean retirar(double litros) {
        if (litros <= 0 || litros > nivelL) {
            return false;
        }
        nivelL = nivelL - litros;
        return true;
    }

    // set que devolve boolean (e não void) para informar a recusa; a nova capacidade tem de comportar o nível atual
    public boolean setCapacidadeL(double novaCapacidadeL) {
        if (novaCapacidadeL < 1 || novaCapacidadeL < nivelL) {
            return false;
        }
        capacidadeL = novaCapacidadeL;
        return true;
    }

    public String descrever() {
        return nivelL + " de " + capacidadeL + " L";
    }
}
