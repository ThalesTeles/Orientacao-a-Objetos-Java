package modulo2_encapsulamento.pilares;

// herança: Arvore é uma Planta e acrescenta o que é só dela (Guia 9)
public class Arvore extends Planta {

    private double troncoCm;

    public Arvore(String nome, double alturaCm, double troncoCm) {
        super(nome, alturaCm);
        this.troncoCm = troncoCm;
    }

    // polimorfismo: a mesma mensagem, outra resposta (Guia 10)
    @Override
    public String descrever() {
        return super.descrever() + ", tronco de " + troncoCm + " cm";
    }
}
