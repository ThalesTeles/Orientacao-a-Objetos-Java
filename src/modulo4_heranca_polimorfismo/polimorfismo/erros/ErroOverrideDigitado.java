import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaBancaria;

// ERRO INTENCIONAL (Guia 10): com @Override, o parâmetro double deixa de passar despercebido.
class ContaComPrecisaoErrada extends ContaBancaria {

    ContaComPrecisaoErrada() {
        super("Márcia Ramos", 2002, 500.0f);
    }

    @Override
    public boolean sacar(double valor) {
        return false;
    }
}
