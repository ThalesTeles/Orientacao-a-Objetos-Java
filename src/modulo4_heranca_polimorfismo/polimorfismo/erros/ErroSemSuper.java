import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaBancaria;

// ERRO INTENCIONAL (Guia 10): sem "super.", sacar(...) chama a própria versão da filha, e a recursão nunca termina.
class ContaSemSuper extends ContaBancaria {

    ContaSemSuper() {
        super("Márcia Ramos", 2002, 500.0f);
    }

    @Override
    public boolean sacar(float valor) {
        return sacar(valor + 0.5f);
    }

    public static void main(String[] args) {
        new ContaSemSuper().sacar(10.0f);
    }
}
