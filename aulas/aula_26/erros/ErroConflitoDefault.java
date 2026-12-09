import modulo5_abstracao.exercicios.Documentavel;
import modulo5_abstracao.exercicios.Identificavel;

// ERRO INTENCIONAL (Guia 14): duas interfaces com default descricao(); a classe precisa sobrescrever.
class Confusa implements Identificavel, Documentavel {
    public String getCodigo() {
        return "X";
    }
}

void main() {
    System.out.println(BoletoInterface);
    Confusa o =  new Confusa();
    o.descricao();
}
