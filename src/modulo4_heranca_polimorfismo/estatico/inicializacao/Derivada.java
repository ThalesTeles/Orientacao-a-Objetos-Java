package modulo4_heranca_polimorfismo.estatico.inicializacao;

public class Derivada extends Base {

    static final String CAMPO_ESTATICO = Rastro.dizer("Derivada: campo static");

    static {
        Rastro.dizer("Derivada: bloco static");
    }

    final String campoDeInstancia = Rastro.dizer("Derivada: campo de instância");

    {
        Rastro.dizer("Derivada: bloco de instância");
    }

    public Derivada() {
        Rastro.dizer("Derivada: construtor");
    }
}
