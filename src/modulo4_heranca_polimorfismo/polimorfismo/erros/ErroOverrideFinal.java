import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaBancaria;

// ERRO INTENCIONAL (Guia 10): getNumero() é final em ContaBancaria e não pode ser sobrescrito.
class ContaQueMudaONumero extends ContaBancaria {

    ContaQueMudaONumero() {
        super("Márcia Ramos", 2002, 500.0f);
    }

    @Override
    public int getNumero() {
        return 0;
    }
}
