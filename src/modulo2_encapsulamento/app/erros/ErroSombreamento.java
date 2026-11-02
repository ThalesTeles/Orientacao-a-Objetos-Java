// ERRO INTENCIONAL (Guia 6): compila sem erro e sem aviso, mas nenhum atributo recebe o valor esperado.
class PlantaComDefeitos {

    private String nome;
    private double alturaCm;

    PlantaComDefeitos(String n, double a) {
        nome = n;
        double alturaCm = a;      // declara uma variável LOCAL nova; o atributo não é tocado
    }

    void setAlturaCm(double alturaCm) {
        alturaCm = alturaCm;      // copia o parâmetro para ele mesmo
    }

    String descrever() {
        return nome + ": " + alturaCm + " cm";
    }
}

void main() {
    PlantaComDefeitos p = new PlantaComDefeitos("Ipê", 100);
    System.out.println(p.descrever());
    p.setAlturaCm(80);
    System.out.println(p.descrever());
}
