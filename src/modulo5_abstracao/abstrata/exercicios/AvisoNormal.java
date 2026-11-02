package modulo5_abstracao.abstrata.exercicios;

/** Atributo de instância comum, com inicializador. */
public class AvisoNormal extends AvisoA {

    private String prefixo = "ATENÇÃO";

    @SuppressWarnings("this-escape")    // texto() é sobrescrevível e é chamado no construtor, de propósito
    public AvisoNormal() {
        System.out.println("AvisoNormal pronto: " + texto());
    }

    @Override
    protected String texto() {
        return prefixo + "!";
    }
}
