import java.util.ArrayList;
import java.util.List;

// Guia 15, etapa 4: tipos primitivos não entram em coleção; entram os wrappers (boxing automático).
void main() {
    List<Integer> idades = new ArrayList<>();
    idades.add(44);                  // autoboxing: int -> Integer
    idades.add(Integer.valueOf(12)); // o que o compilador gera por trás
    int primeira = idades.get(0);    // unboxing: Integer -> int
    System.out.println(idades + " | primeira + 1 = " + (primeira + 1));

    // Armadilha 1: == entre Integer compara referências
    Integer a = 127, b = 127;
    Integer c = 128, d = 128;
    System.out.println("127 == 127: " + (a == b) + " | 128 == 128: " + (c == d));
    System.out.println("128 equals 128: " + c.equals(d));

    // Armadilha 2: List<Integer> tem remove(int indice) e remove(Object elemento)
    List<Integer> valores = new ArrayList<>(List.of(10, 20, 30, 1));
    valores.remove(1);                          // índice 1: remove o 20
    System.out.println(valores);
    valores.remove(Integer.valueOf(1));         // elemento 1
    System.out.println(valores);

    // Armadilha 3: unboxing de null
    List<Integer> notas = new ArrayList<>();
    notas.add(null);
    System.out.println("lista com null: " + notas);
    // int n = notas.get(0);                    // NullPointerException (veja app/erros/ErroUnboxingNulo.java)

    List<Double> precos = new ArrayList<>();
    precos.add(3500.0);              // 3500.0 é double: vira Double
    // precos.add(3500);             // não compila: int NÃO vira Double (veja app/erros/ErroWrapperErrado.java)
    precos.add((double) 3500);
    System.out.println(precos);
}
