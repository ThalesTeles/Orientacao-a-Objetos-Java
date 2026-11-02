import modulo4_heranca_polimorfismo.heranca.construcao.Cactacea;
import modulo4_heranca_polimorfismo.heranca.construcao.Colecao;

void main() {
    System.out.println("new Cactacea(...):");
    Cactacea opuntia = new Cactacea("Opuntia", 40.0f, true);

    System.out.println("\nnew Colecao(...):");
    Colecao cerrado = new Colecao("Cerrado");

    System.out.println("\nDepois da construção: " + opuntia.getNome() + ", "
            + opuntia.getAlturaCm() + " cm, " + opuntia.getHabitat());
}
