import java.util.ArrayList;
import java.util.List;

// ERRO INTENCIONAL (Guia 15): o mesmo tipo bruto, SEM @SuppressWarnings, para ler os avisos de -Xlint:all.
void main() {
    List lista = new ArrayList();
    lista.add("Ana");
    lista.add(42);
    String segundo = (String) lista.get(1);
    System.out.println(segundo);
}
