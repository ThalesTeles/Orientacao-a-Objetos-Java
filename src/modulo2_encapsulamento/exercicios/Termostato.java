package modulo2_encapsulamento.exercicios;

// Resposta do exercício resolvido 3 do Guia 6: toda porta de entrada passa pela mesma conferência.
public class Termostato {

    private double alvoC = 20;

    public Termostato(double alvoC) {
        aplicar(alvoC);
    }

    public void setAlvoC(double alvoC) {
        aplicar(alvoC);
    }

    public void aumentar(double graus) {
        aplicar(alvoC + graus);
    }

    public double getAlvoC() {
        return alvoC;
    }

    // a regra do projeto: o alvo fica em [0, 40] °C
    private void aplicar(double novoAlvoC) {
        if (novoAlvoC >= 0 && novoAlvoC <= 40) {
            alvoC = novoAlvoC;
        }
    }
}
