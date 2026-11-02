import java.util.Arrays;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.ContaEspecial;
import modulo5_abstracao.conta.Tributavel;
import modulo5_abstracao.seguro.SeguroDeVida;

// Aula 26: classe abstrata × interface, default e Comparable.
void main() {
    // 1) Método default: herdado da interface, sem escrever nada na classe.
    Tributavel seguro = new SeguroDeVida("Márcia Ramos", 100000.0f);
    System.out.println(seguro.resumoTributos());
    System.out.println(new ContaCorrente("Thales Teles", 2000.0f).resumoTributos());

    // 2) Comparable<ContaBancaria>: contrato do JDK que permite ORDENAR contas.
    ContaBancaria[] contas = {
        new ContaCorrente("Thales Teles", 2000.0f),
        new ContaEspecial("Márcia Ramos", 150.0f, 1000.0f),
        new ContaCorrente("Ana Lima", 700.0f)
    };
    Arrays.sort(contas);               // usa compareTo, definido em ContaBancaria
    for (ContaBancaria conta : contas) {
        System.out.println(conta);
    }

    // 3) Quando usar cada um:
    //    classe abstrata: relação "é-um" com estado e código compartilhados (ContaBancaria);
    //    interface: capacidade "pode-fazer" de classes sem parentesco (Tributavel, Comparable).
    //    Uma classe estende UMA classe, mas implementa VÁRIAS interfaces.
    ContaCorrente cc = new ContaCorrente("Beto", 1.0f);
    System.out.println((cc instanceof ContaBancaria) + " " + (cc instanceof Tributavel)
            + " " + (cc instanceof Comparable));
}
