import modulo2_encapsulamento.exercicios.Amostra;

// Guia 4, exercício resolvido 1: modelar uma amostra de laboratório.
void main() {
    Amostra a = new Amostra();
    a.codigo = "A-01";
    a.volumeMl = 10;
    a.concentracaoMgPorMl = 5;

    System.out.println("massa antes: " + a.massaMg() + " mg");
    a.diluir(4);
    System.out.println("volume: " + a.volumeMl + " mL");
    System.out.println("concentração: " + a.concentracaoMgPorMl + " mg/mL");
    System.out.println("massa depois: " + a.massaMg() + " mg");
}
