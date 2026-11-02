import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaBancaria;

// ERRO INTENCIONAL (Guia 10): a sobrescrita precisa devolver o mesmo tipo (ou um subtipo) do método da mãe.
class ContaSemRetorno extends ContaBancaria {

    ContaSemRetorno() {
        super("Márcia Ramos", 2002, 500.0f);
    }

    @Override
    public void sacar(float valor) {
    }
}
