import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.ContaEspecial;
import modulo5_abstracao.conta.Tributavel;
import modulo5_abstracao.seguro.SeguroDeVida;

// Aula 25: interface como contrato e como TIPO.
float somarTributos(Tributavel[] itens) {
    float total = 0;
    for (Tributavel item : itens) {
        total += item.calcularTributos();   // não importa a classe real, só o contrato
    }
    return total;
}

void main() {
    ContaCorrente conta = new ContaCorrente("Thales Teles", 2000.0f);
    SeguroDeVida seguro = new SeguroDeVida("Márcia Ramos", 100000.0f);

    // Uma variável do tipo da INTERFACE aceita objetos de classes sem parentesco.
    Tributavel t1 = conta;
    Tributavel t2 = seguro;
    System.out.println("Conta:  R$ " + t1.calcularTributos());
    System.out.println("Seguro: R$ " + t2.calcularTributos());

    Tributavel[] itens = {conta, seguro, new ContaCorrente("Ana Lima", 500.0f)};
    System.out.printf("Total de tributos: R$ %.2f%n", somarTributos(itens));

    System.out.println("Alíquota padrão: " + Tributavel.ALIQUOTA_PADRAO);   // constante da interface

    // Pelo tipo da interface, só enxergamos o que o CONTRATO oferece.
    // t1.getSaldo();                          // não compila: Tributavel não tem getSaldo()
    if (t1 instanceof ContaCorrente cc) {      // para usar o resto, testamos o tipo real
        System.out.println("Titular: " + cc.getTitular());
    }

    // ContaEspecial NÃO implementa Tributavel: não cabe no array acima.
    // Tributavel t3 = new ContaEspecial("Beto", 0, 100);   // não compila
}
