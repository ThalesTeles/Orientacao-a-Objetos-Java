import modulo5_abstracao.animal.Animal;

// ERRO INTENCIONAL (Guia 12): super.metodoAbstrato() não tem código para executar.
class Leao extends Animal {
    Leao(String raca) {
        super(raca);
    }

    @Override
    public void emitirSom() {
        super.emitirSom();
        System.out.println("Roarrr");
    }
}
