import modulo4_heranca_polimorfismo.heranca.seres.Cactacea;
import modulo4_heranca_polimorfismo.heranca.seres.Planta;

// ERRO INTENCIONAL (Guia 9): compila, porque o cast é explícito, mas falha em execução (ClassCastException),
// pois o objeto criado é uma Planta, e não uma Cactacea.
void main() {
    Planta planta = new Planta("Samambaia", 60.0f);
    Cactacea cacto = (Cactacea) planta;
    System.out.println(cacto.temEspinhos());
}
