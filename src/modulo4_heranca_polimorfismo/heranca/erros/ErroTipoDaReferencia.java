import modulo4_heranca_polimorfismo.heranca.seres.Cactacea;
import modulo4_heranca_polimorfismo.heranca.seres.Organismo;

// ERRO INTENCIONAL (Guia 9): o tipo da VARIÁVEL decide o que pode ser chamado, mesmo que o objeto seja uma Cactacea.
void main() {
    Organismo organismo = new Cactacea("Opuntia", 40.0f, true);
    System.out.println(organismo.temEspinhos());
}
