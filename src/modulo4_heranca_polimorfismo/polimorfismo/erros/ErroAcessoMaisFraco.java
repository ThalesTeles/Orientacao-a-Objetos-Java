import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaBancaria;

// ERRO INTENCIONAL (Guia 10): a sobrescrita não pode ter acesso mais restrito que o método da mãe.
class ContaComAcessoFraco extends ContaBancaria {

    ContaComAcessoFraco() {
        super("Márcia Ramos", 2002, 500.0f);
    }

    @Override
    boolean sacar(float valor) {
        return false;
    }
}
