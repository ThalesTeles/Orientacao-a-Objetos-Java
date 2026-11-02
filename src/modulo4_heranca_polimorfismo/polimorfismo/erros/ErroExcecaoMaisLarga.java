import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaBancaria;

// ERRO INTENCIONAL (Guia 10): a sobrescrita não pode declarar exceção verificada que o método da mãe não declara.
class ContaQueLancaExcecao extends ContaBancaria {

    ContaQueLancaExcecao() {
        super("Márcia Ramos", 2002, 500.0f);
    }

    @Override
    public boolean sacar(float valor) throws Exception {
        throw new Exception("fora do horário");
    }
}
