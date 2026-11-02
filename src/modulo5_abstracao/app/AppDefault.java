import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.Tributavel;
import modulo5_abstracao.exercicios.Boleto;
import modulo5_abstracao.exercicios.Imovel;
import modulo5_abstracao.seguro.SeguroDeVida;

// Guia 14: método default.
void main() {
    // O default é herdado: SeguroDeVida e ContaCorrente não escrevem resumoTributos().
    Tributavel seguro = new SeguroDeVida("Márcia Ramos", 100000.0f);
    Tributavel conta = new ContaCorrente("Thales Teles", 2000.0f);
    System.out.println(seguro.resumoTributos());
    System.out.println(conta.resumoTributos());

    // Imovel SOBRESCREVE o default: a chamada pelo tipo da interface executa a versão da classe.
    Tributavel imovel = new Imovel("Rua das Flores, 10", 250000.0f);
    System.out.println(imovel.resumoTributos());

    // Conflito de defaults resolvido na classe com Interface.super.metodo().
    System.out.println(new Boleto("BL-001").descricao());
}
