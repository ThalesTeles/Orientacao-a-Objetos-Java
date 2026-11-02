import java.util.ArrayList;
import java.util.List;

// ERRO INTENCIONAL (Guia 15): List<String> NÃO é um List<Object>, embora String seja um Object.
void main() {
    List<Object> objetos = new ArrayList<String>();
}
