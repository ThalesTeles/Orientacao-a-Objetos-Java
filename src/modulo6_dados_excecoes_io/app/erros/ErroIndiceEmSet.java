import java.util.HashSet;
import java.util.Set;

// ERRO INTENCIONAL (Guia 16): Set não tem posição, então não existe get(int).
void main() {
    Set<String> especies = new HashSet<>();
    especies.add("Ipê");
    String primeira = especies.get(0);
    System.out.println(primeira);
}
