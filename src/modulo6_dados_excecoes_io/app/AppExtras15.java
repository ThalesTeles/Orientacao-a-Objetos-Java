import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Guia 15 (complementar): visões e cópias de listas.
void main() {
    // Arrays.asList: tamanho fixo, e a lista é uma VISÃO do array (set escreve no array)
    String[] vetor = {"a", "b", "c"};
    List<String> visao = Arrays.asList(vetor);
    visao.set(0, "Z");
    System.out.println(Arrays.toString(vetor) + " " + visao);
    try {
        visao.add("d");
    } catch (UnsupportedOperationException e) {
        System.out.println("asList.add: " + e.getClass().getSimpleName());
    }

    // subList: visão de um trecho; mudar a visão muda a lista original
    List<Integer> original = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));
    List<Integer> trecho = original.subList(1, 4);       // índices 1, 2 e 3
    System.out.println(trecho);
    trecho.clear();
    System.out.println(original);

    // new ArrayList<>(outra): cópia independente (rasa: os elementos são os mesmos objetos)
    List<Integer> copia = new ArrayList<>(original);
    copia.add(99);
    System.out.println(original + " " + copia);

    // toArray: de volta para o array
    Integer[] devolta = original.toArray(new Integer[0]);
    System.out.println(devolta.length + " " + devolta[0]);

    // equals de listas compara os elementos, na ordem
    System.out.println(List.of(1, 2).equals(new ArrayList<>(List.of(1, 2))) + " " + List.of(1, 2).equals(List.of(2, 1)));
}
