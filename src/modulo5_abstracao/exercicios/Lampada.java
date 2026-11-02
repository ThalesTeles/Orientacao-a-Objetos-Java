package modulo5_abstracao.exercicios;

public class Lampada implements Ligavel {

    private boolean acesa;

    @Override
    public void ligar() {
        acesa = true;
        System.out.println("Lâmpada acesa");
    }

    @Override
    public void desligar() {
        acesa = false;
        System.out.println("Lâmpada apagada");
    }

    public boolean isAcesa() {
        return acesa;
    }
}
