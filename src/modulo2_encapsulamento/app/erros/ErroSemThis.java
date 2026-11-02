// ERRO INTENCIONAL (Guia 5): compila, mas sem this o parâmetro "sombreia" o atributo e o atributo nunca é atribuído.
class PlantaSemThis {

    String nome;
    double alturaCm;

    PlantaSemThis(String nome, double alturaCm) {
        nome = nome;
        alturaCm = alturaCm;
    }
}

void main() {
    PlantaSemThis p = new PlantaSemThis("Ipê", 100);
    System.out.println(p.nome + " " + p.alturaCm);
}
