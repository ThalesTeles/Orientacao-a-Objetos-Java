import java.util.ArrayList;
import java.util.List;

// ERRO INTENCIONAL (Guia 15): boxing converte int em Integer, e Integer não é Double.
void main() {
    List<Double> precos = new ArrayList<>();
    precos.add(3500);
}
