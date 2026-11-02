package modulo5_abstracao.abstrata.exercicios;

/** Atributo final atribuído no construtor: ainda não vale nada quando a superclasse o usa. */
public class AvisoAtribuido extends AvisoA {

    private final String prefixo;

    @SuppressWarnings("this-escape")    // texto() é sobrescrevível e é chamado no construtor, de propósito
    public AvisoAtribuido(String prefixo) {
        this.prefixo = prefixo;
        System.out.println("AvisoAtribuido pronto: " + texto());
    }

    @Override
    protected String texto() {
        return prefixo + "!";
    }
}
