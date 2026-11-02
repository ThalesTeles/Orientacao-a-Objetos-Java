import modulo4_heranca_polimorfismo.estatico.exercicios.Alarme;
import modulo4_heranca_polimorfismo.estatico.exercicios.Calibrador;
import modulo4_heranca_polimorfismo.estatico.exercicios.ContaEmPassos;
import modulo4_heranca_polimorfismo.estatico.exercicios.ExperimentoDerivado;
import modulo4_heranca_polimorfismo.estatico.exercicios.Medidas;
import modulo4_heranca_polimorfismo.estatico.exercicios.Painel;
import modulo4_heranca_polimorfismo.estatico.exercicios.Placa;

// Guia 11, exercícios de fixação (conferência das respostas).
@SuppressWarnings("static")
void main() {
    System.out.println("--- Fixação 1");
    Placa p1 = new Placa();
    Placa p2 = new Placa();
    p1.duplicar();
    Placa p3 = new Placa();
    System.out.println(p1.info() + " " + p2.info() + " " + p3.info());

    System.out.println("--- Fixação 2");
    Placa nula = null;
    System.out.println(nula.totalEmitidas());
    try {
        System.out.println(nula.info());
    } catch (NullPointerException e) {
        System.out.println("info(): NullPointerException");
    }

    System.out.println("--- Fixação 3");
    System.out.println(Alarme.pelaConstante(8.8) + " | " + Alarme.pelaLeitura(8.8));

    System.out.println("--- Fixação 4");
    int ultimo = 0;
    int n = 0;
    while (ultimo <= 1000) {
        ultimo = new ContaEmPassos().getNumero();
        n++;
    }
    System.out.println("primeiro número acima de 1000: " + ultimo + " na conta de ordem " + n);

    System.out.println("--- Fixação 5");
    Painel a = new Painel("A");
    Painel b = new Painel("B");
    a.registrar(5);
    b.registrar(7);
    a.registrar(9);
    b.registrar(11);
    System.out.println(Painel.todas());

    System.out.println("--- Fixação 6");
    new ExperimentoDerivado();

    System.out.println("--- Fixação 7");
    Calibrador c1 = Calibrador.getInstancia();
    Calibrador c2 = Calibrador.getInstancia();
    c1.calibrar();
    c2.calibrar();
    System.out.println((c1 == c2) + " " + c1.calibrar());

    System.out.println("--- Fixação 8");
    Medidas m = new Medidas(750);
    System.out.println(m.rotulo() + " = " + m.emLitros() + " L");
    System.out.println(Medidas.mlParaL(2500) + " L; válido(6000): " + Medidas.volumeValido(6000));
    System.out.println("criadas: " + Medidas.totalCriadas());
}
