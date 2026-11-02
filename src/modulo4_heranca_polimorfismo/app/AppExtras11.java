import static java.lang.Math.sqrt;
import static modulo4_heranca_polimorfismo.estatico.constantes.Fisica.AVOGADRO;
import static modulo4_heranca_polimorfismo.estatico.constantes.Fisica.pressao;

import modulo4_heranca_polimorfismo.estatico.inicializacao.Catalogo;

// Guia 11, extras: import static e inicialização sob demanda.
void main() {
    System.out.println("--- Extra 1: import static");
    double lado1 = 3.0;
    double lado2 = 4.0;
    System.out.println("hipotenusa = " + sqrt(lado1 * lado1 + lado2 * lado2));
    System.out.println("moléculas em 2 mol = " + 2 * AVOGADRO);
    System.out.printf("pressão = %.0f Pa%n", pressao(1.0, 300.0, 0.025));

    System.out.println("--- Extra 2: inicialização sob demanda");
    System.out.println("main começou; nenhum Catalogo existe ainda");
    Catalogo primeiro = Catalogo.obter();
    Catalogo segundo = Catalogo.obter();
    System.out.println(primeiro.nome() + " | mesma instância: " + (primeiro == segundo));
}
