import modulo5_abstracao.animal.Animal;
import modulo5_abstracao.animal.Cachorro;

// ERRO INTENCIONAL (Guia 12): a variável do tipo abstrato só enxerga o contrato de Animal.
void main() {
    Animal animal = new Cachorro("Poodle");
    animal.caminhar();
}
