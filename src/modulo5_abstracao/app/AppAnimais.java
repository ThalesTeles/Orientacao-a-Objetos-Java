import java.util.ArrayList;
import java.util.List;
import modulo5_abstracao.animal.Animal;
import modulo5_abstracao.animal.Cachorro;
import modulo5_abstracao.animal.Gato;
import modulo5_abstracao.animal.Papagaio;

// Guia 12, etapa 5: tipo abstrato em variáveis, arrays e listas (versão sem Scanner de animal/Teste.java).
void main() {
    Animal[] vetor = {
        new Cachorro("Marrom", "Poodle", 0.9, 80),
        new Gato("Laranja", "Siamês", 0.8, 80),
        new Papagaio("Verde", "Normal", 0.5, 80)
    };
    for (Animal animal : vetor) {
        System.out.println(animal);
        animal.emitirSom();             // o método executado depende do objeto real
    }

    List<Animal> lista = new ArrayList<>();
    lista.add(new Cachorro("Caramelo"));
    lista.add(new Gato("Persa"));
    for (Animal animal : lista) {
        animal.emitirSom();
        if (animal instanceof Cachorro cachorro) {   // caminhar() existe só em Cachorro
            cachorro.caminhar();
        }
    }
}
