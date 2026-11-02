package modulo5_abstracao.abstrata.exercicios;

/** Guia 12, resolvido 1: o construtor da superclasse chama texto(), sobrescrito pelas filhas. */
public abstract class AvisoA {

    @SuppressWarnings("this-escape")    // chamada a método sobrescrevível no construtor: é o assunto do exercício
    protected AvisoA() {
        System.out.println("Aviso: " + texto());
    }

    protected abstract String texto();
}
