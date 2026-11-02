import modulo2_encapsulamento.classes_e_objetos.Planta;
import modulo2_encapsulamento.exercicios.Amostra;
import modulo2_encapsulamento.exercicios.Ponto;

// Guia 4, exercícios de fixação 2, 4, 7 e 8 (as respostas estão no Apêndice B do guia).
void main() {
    // Exercício 2: teste de mesa
    Planta x = new Planta();
    x.nome = "Boldo";
    x.alturaCm = 30;
    Planta y = new Planta();
    y.nome = "Hortelã";
    y.alturaCm = 20;
    Planta z = x;
    x = y;
    z.crescer(5);
    y.crescer(1);
    System.out.println(x.nome + " " + x.alturaCm);
    System.out.println(y.nome + " " + y.alturaCm);
    System.out.println(z.nome + " " + z.alturaCm);
    System.out.println((x == y) + " " + (x == z));

    // Exercício 4: distância entre dois pontos
    Ponto p = new Ponto();
    Ponto q = new Ponto();
    q.x = 3;
    q.y = 4;
    System.out.println(p.distanciaAte(q));

    // Exercício 7: valores iniciais de arrays
    Planta[] vaso = new Planta[3];
    double[] alturas = new double[3];
    System.out.println(vaso[1] + " " + alturas[1] + " " + vaso.length);

    // Exercício 8: diluição em série
    Amostra a = new Amostra();
    a.volumeMl = 1;
    a.concentracaoMgPorMl = 100;
    for (int i = 0; i < 3; i++) {
        a.diluir(2);
    }
    System.out.println(a.volumeMl + " " + a.concentracaoMgPorMl + " " + a.massaMg());
}
