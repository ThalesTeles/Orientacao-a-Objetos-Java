package modulo2_encapsulamento.exercicios;

// Resposta do exercício 6 do Guia 6: o mesmo aquário, agora encapsulado.
public class Aquario {

    private double temperaturaC = 25;
    private final double volumeL;

    public Aquario(double volumeL, double temperaturaC) {
        this.volumeL = Math.max(volumeL, 1);
        aplicarTemperatura(temperaturaC);
    }

    public double getTemperaturaC() {
        return temperaturaC;
    }

    public double getVolumeL() {
        return volumeL;
    }

    // a faixa [0, 40] °C é a regra do projeto, e só este método a aplica
    public void setTemperaturaC(double temperaturaC) {
        aplicarTemperatura(temperaturaC);
    }

    private void aplicarTemperatura(double temperaturaC) {
        if (temperaturaC >= 0 && temperaturaC <= 40) {
            this.temperaturaC = temperaturaC;
        }
    }
}
