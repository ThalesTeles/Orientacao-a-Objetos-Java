import modulo5_abstracao.animal.Animal;

// ERRO INTENCIONAL (Guia 12): filha concreta que não cumpre o contrato de Animal.
class Peixe extends Animal {
    Peixe(String raca) {
        super(raca);
    }
}
