package modulo5_abstracao.exercicios;

public class Ventilador implements Ligavel {

    private int velocidade;

    @Override
    public void ligar() {
        velocidade = 1;
        System.out.println("Ventilador na velocidade " + velocidade);
    }

    @Override
    public void desligar() {
        velocidade = 0;
        System.out.println("Ventilador parado");
    }
}
