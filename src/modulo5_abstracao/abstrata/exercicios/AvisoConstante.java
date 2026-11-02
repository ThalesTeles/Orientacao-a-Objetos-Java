package modulo5_abstracao.abstrata.exercicios;

/** Atributo final inicializado com literal: é uma variável constante (JLS 4.12.4). */
public class AvisoConstante extends AvisoA {

    private final String prefixo = "ATENÇÃO";

    @SuppressWarnings("this-escape")    // texto() é sobrescrevível e é chamado no construtor, de propósito
    public AvisoConstante() {
        System.out.println("AvisoConstante pronto: " + texto());
    }

    @Override
    protected String texto() {
        return prefixo + "!";
    }
}
