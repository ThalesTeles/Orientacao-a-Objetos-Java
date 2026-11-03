// ERRO INTENCIONAL (Guia 17): a sobrescrita não pode declarar exceção verificada mais ampla que a do método herdado.
// Não compila: sacar() in Especial cannot override sacar() in Basica; overridden method does not throw Exception.
class Basica {
    void sacar() {
        System.out.println("saque básico");
    }
}

class Especial extends Basica {
    @Override
    void sacar() throws Exception {
        throw new Exception("limite");
    }
}

void main() {
    new Especial();
}
