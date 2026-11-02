import modulo4_heranca_polimorfismo.heranca.seres.Cactacea;
import modulo4_heranca_polimorfismo.heranca.seres.Planta;

// ERRO INTENCIONAL (Guia 9): nem toda Planta é uma Cactacea; a atribuição no sentido contrário exige conversão explícita.
void main() {
    Planta planta = new Planta("Samambaia", 60.0f);
    Cactacea cacto = planta;
}
