import java.util.List;

// ERRO INTENCIONAL (Guia 15): List é uma interface; não se instancia com new.
void main() {
    List<String> nomes = new List<>();
}
