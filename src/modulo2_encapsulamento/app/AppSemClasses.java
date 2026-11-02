// Guia 4, etapa 1: o que fazíamos antes das classes (arrays paralelos).
String[] nomes = new String[2];
double[] alturas = new double[2];

void crescer(double[] alturas, int i, double cm) {
    alturas[i] = alturas[i] + cm;
}

void main() {
    nomes[0] = "Ipê";
    alturas[0] = 100;
    nomes[1] = "Samambaia";
    alturas[1] = 40;

    crescer(alturas, 0, 20);

    for (int i = 0; i < nomes.length; i++) {
        System.out.println(nomes[i] + ": " + alturas[i] + " cm");
    }
}
