import modulo5_abstracao.exercicios.Lampada;
import modulo5_abstracao.exercicios.Ligavel;
import modulo5_abstracao.exercicios.Ventilador;

// Guia 13, exercício resolvido 1.
void ligarTodos(Ligavel[] aparelhos) {
    for (Ligavel aparelho : aparelhos) {
        aparelho.ligar();
    }
}

void main() {
    Ligavel[] sala = {new Lampada(), new Ventilador(), new Lampada()};
    ligarTodos(sala);
    sala[1].desligar();
}
