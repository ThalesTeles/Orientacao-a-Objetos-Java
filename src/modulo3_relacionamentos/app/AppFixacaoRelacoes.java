import modulo3_relacionamentos.agregacao.Carro;
import modulo3_relacionamentos.agregacao.Motor;
import modulo3_relacionamentos.exercicios.relacoes.CarroComMotorProprio;
import modulo3_relacionamentos.exercicios.relacoes.Viveiro;

// Guia 8, exercícios de fixação 4, 7 e 8.
void main() {
    // Fixação 4: o que imprime?
    Motor m1 = new Motor("flex", 4);
    Motor m2 = m1;
    Carro a = new Carro("A", m1);
    Carro b = new Carro("B", m2);
    a.ligarCarro();
    b.acelerar(15);
    b.ligarCarro();
    a.acelerar(5);

    // Fixação 7: o carro com motor próprio.
    new CarroComMotorProprio("Gol", "flex", 4).ligar();

    // Fixação 8: o viveiro (veja os .class gerados).
    new Viveiro().plantar();
}
