import java.util.ArrayList;
import java.util.List;

// ERRO INTENCIONAL (Guia 15): tipo bruto (raw type), sem <T>. Compila com avisos e falha na execução.
@SuppressWarnings({"rawtypes", "unchecked"})
void main() {
    List lista = new ArrayList();
    lista.add("Ana");
    lista.add(42);                                        // o compilador aceita qualquer coisa
    String segundo = (String) lista.get(1);               // ClassCastException
    System.out.println(segundo);
}
