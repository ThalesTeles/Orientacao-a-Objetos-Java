import modulo5_abstracao.exercicios.Ligavel;

// ERRO INTENCIONAL (Guia 14, etapa 5): Ligavel tem DOIS métodos abstratos (ligar e desligar),
// então não é uma interface funcional e não aceita uma lambda.
void main() {
    Ligavel lampada = () -> System.out.println("ligou");
    lampada.ligar();
}
