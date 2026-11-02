package modulo4_heranca_polimorfismo.estatico.inicializacao;

/** Ordem de inicialização (Guia 11, Etapa 6): campos e blocos na ordem do texto. */
public class Base {

    static final String CAMPO_ESTATICO = Rastro.dizer("Base: campo static");

    static {
        Rastro.dizer("Base: bloco static");
    }

    final String campoDeInstancia = Rastro.dizer("Base: campo de instância");

    {
        Rastro.dizer("Base: bloco de instância");
    }

    public Base() {
        Rastro.dizer("Base: construtor");
    }
}
