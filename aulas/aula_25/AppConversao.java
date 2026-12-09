import aula_25.Imprimivel;
import aula_25.SeguroDeVida;
import aula_25.Tributavel;
import aula_25.conta.ContaEspecial;
import modulo5_abstracao.fiscal.NotaFiscal;
import aula_25.conta.ContaBancaria;
import aula_25.conta.ContaCorrente;

void main(){
    ContaCorrente c1 = new ContaCorrente(100);
    ContaEspecial c2 = new ContaEspecial(200);
    SeguroDeVida s1 = new SeguroDeVida(100000000);
    NotaFiscal n1 = new NotaFiscal(1111, 400);

    System.out.println(
        Boolean.toString(c1 instanceof Tributavel) + "\n" +
        Boolean.toString(c1 instanceof ContaBancaria) + "\n" +
        Boolean.toString(c1 instanceof Imprimivel) + "\n"
    );
}
