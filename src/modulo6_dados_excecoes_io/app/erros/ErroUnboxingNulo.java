import java.util.ArrayList;
import java.util.List;

// ERRO INTENCIONAL (Guia 15): unboxing de null lança NullPointerException.
void main() {
    List<Integer> notas = new ArrayList<>();
    notas.add(null);
    int nota = notas.get(0);
    System.out.println(nota);
}
