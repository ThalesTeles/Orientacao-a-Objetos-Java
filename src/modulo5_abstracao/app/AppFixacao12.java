import java.util.List;
import modulo5_abstracao.abstrata.exercicios.AmostraDeAgua;
import modulo5_abstracao.abstrata.exercicios.AmostraDeSolo;
import modulo5_abstracao.abstrata.exercicios.Circulo;
import modulo5_abstracao.abstrata.exercicios.ContaPacote;
import modulo5_abstracao.abstrata.exercicios.Forma;
import modulo5_abstracao.abstrata.exercicios.Quadrado;
import modulo5_abstracao.abstrata.exercicios.Retangulo;

// Guia 12, exercícios de fixação 2, 4 e 6.
void main() {
    System.out.println("--- Fixação 2 ---");
    List<Forma> formas = List.of(new Retangulo(3, 4), new Quadrado(5), new Circulo(1));
    for (Forma forma : formas) {
        System.out.println(forma.descrever());
    }

    System.out.println("--- Fixação 4 ---");
    System.out.println(new AmostraDeSolo("S-01", 250.0, 5.4).registro());
    System.out.println(new AmostraDeAgua("A-01", 500.0, 3.2).registro());

    System.out.println("--- Fixação 6 ---");
    ContaPacote pacote = new ContaPacote("Ana Lima", 1500.0f);
    System.out.println("Tarifa: " + pacote.tarifaMensal());
    pacote.cobrarTarifa();
}
