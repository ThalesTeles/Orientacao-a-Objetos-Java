import modulo5_abstracao.exercicios.Boleto;
import modulo5_abstracao.exercicios.Documentavel;
import modulo5_abstracao.exercicios.Identificavel;

// Guia 14: o mesmo objeto visto por duas interfaces; o resultado vem sempre da classe.
void main() {
    Boleto boleto = new Boleto("BL-001");
    Identificavel i = boleto;
    Documentavel d = boleto;
    System.out.println(i.descricao());
    System.out.println(d.descricao());
}
