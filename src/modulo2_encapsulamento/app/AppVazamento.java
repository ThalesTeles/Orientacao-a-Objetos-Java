import modulo2_encapsulamento.encapsulamento.Coordenada;
import modulo2_encapsulamento.encapsulamento.Parcela;
import modulo2_encapsulamento.encapsulamento.ParcelaVulneravel;

// Guia 6, etapa 5 e exercício resolvido 3: imutabilidade e vazamento de referências mutáveis.
void main() {
    Coordenada sede = new Coordenada(-7.5, -35.5);
    Coordenada ponto = sede.deslocar(0.5, -0.5);
    System.out.println("sede:  " + sede.descrever());
    System.out.println("ponto: " + ponto.descrever());

    System.out.println();
    double[] medidas = {10, 20, 30};

    ParcelaVulneravel v = new ParcelaVulneravel("P-1", medidas);
    System.out.println("vulnerável, média: " + v.media());
    medidas[0] = 100;
    System.out.println("depois de medidas[0] = 100, média: " + v.media());
    v.getAlturasCm()[1] = 0;
    System.out.println("depois de getAlturasCm()[1] = 0, média: " + v.media());

    System.out.println();
    double[] outras = {10, 20, 30};
    Parcela p = new Parcela("P-2", outras);
    outras[0] = 100;
    p.getAlturasCm()[1] = 0;
    System.out.println("com cópias, média: " + p.media());
}
