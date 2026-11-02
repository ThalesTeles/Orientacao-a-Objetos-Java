package modulo2_encapsulamento.encapsulamento;

// Quatro maneiras de reagir a um valor inválido, todas sobre o mesmo atributo.
public class PoliticasDeAltura {

    private double alturaCm = 10;

    // 1. ignorar: o estado anterior permanece
    public void ignorar(double cm) {
        if (cm >= 0) {
            alturaCm = cm;
        }
    }

    // 2. corrigir: o valor inválido vira um valor aceitável
    public void corrigir(double cm) {
        alturaCm = Math.max(cm, 0);
    }

    // 3. sinalizar: quem chamou fica sabendo se deu certo
    public boolean sinalizar(double cm) {
        if (cm < 0) {
            return false;
        }
        alturaCm = cm;
        return true;
    }

    // 4. recusar com exceção (Guia 17): o programa não continua como se nada tivesse acontecido
    public void recusar(double cm) {
        if (cm < 0) {
            throw new IllegalArgumentException("altura negativa: " + cm);
        }
        alturaCm = cm;
    }

    public double getAlturaCm() {
        return alturaCm;
    }
}
