import modulo2_encapsulamento.exercicios.Aquario;
import modulo2_encapsulamento.exercicios.AquarioAberto;
import modulo2_encapsulamento.exercicios.Reservatorio;
import modulo2_encapsulamento.exercicios.Vetor2D;

// Guia 6, exercícios de fixação 2, 4, 6 e 8 (as respostas estão no Apêndice B do guia).
void main() {
    // Exercício 2: teste de mesa do Reservatorio
    Reservatorio r = new Reservatorio(50);
    System.out.println("novo(50)          -> " + r.descrever());
    System.out.println("encher(30)  " + r.encher(30) + " -> " + r.descrever());
    System.out.println("encher(30)  " + r.encher(30) + " -> " + r.descrever());
    System.out.println("retirar(10) " + r.retirar(10) + " -> " + r.descrever());
    System.out.println("capac(25)   " + r.setCapacidadeL(25) + " -> " + r.descrever());
    System.out.println("capac(20)   " + r.setCapacidadeL(20) + " -> " + r.descrever());
    System.out.println("retirar(25) " + r.retirar(25) + " -> " + r.descrever());
    System.out.println("encher(0)   " + r.encher(0) + " -> " + r.descrever());

    // Exercício 4: Vetor2D imutável
    Vetor2D v = new Vetor2D(3, 4);
    Vetor2D w = new Vetor2D(1, 2);
    System.out.println("v = " + v.descrever() + ", |v| = " + v.modulo());
    System.out.println("v + w = " + v.somar(w).descrever());
    System.out.println("2v = " + v.multiplicar(2).descrever());
    System.out.println("v depois das operações = " + v.descrever());

    // Exercício 6: o aquário antes e depois de encapsular
    AquarioAberto antes = new AquarioAberto();
    antes.temperaturaC = 200;
    System.out.println("antes:  " + antes.temperaturaC + " °C");
    Aquario depois = new Aquario(80, 200);
    System.out.println("depois: " + depois.getTemperaturaC() + " °C");
    depois.setTemperaturaC(28);
    depois.setTemperaturaC(-5);
    System.out.println("depois de 28 e -5: " + depois.getTemperaturaC() + " °C");

    // Exercício 8: pares (min, max) com 0 <= min <= max <= n, contados por força bruta
    for (int n : new int[] {3, 10, 100}) {
        int todos = 0;
        int validos = 0;
        for (int min = 0; min <= n; min++) {
            for (int max = 0; max <= n; max++) {
                todos++;
                if (min <= max) {
                    validos++;
                }
            }
        }
        System.out.println("n = " + n + ": " + todos + " pares, " + validos + " válidos, " + (todos - validos) + " inválidos");
    }
}
