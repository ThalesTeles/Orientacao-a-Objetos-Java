import modulo3_relacionamentos.aninhadas.Bancada;
import modulo3_relacionamentos.aninhadas.Cultivo;
import modulo3_relacionamentos.aninhadas.Experimento;

// Guia 8, etapas 4 e 5: classes internas, aninhadas static e classe auxiliar no mesmo arquivo.
void main() {
    Experimento exp = new Experimento("Germinação do ipê", "mm", 4);
    exp.registrar(12.5);
    exp.registrar(14.0);
    exp.listar();

    Experimento.Faixa plausivel = new Experimento.Faixa(0, 20);     // static: sem objeto externo
    System.out.println("Todas na faixa 0 a 20? " + exp.todasDentro(plausivel));
    System.out.println("Todas na faixa 13 a 20? " + exp.todasDentro(new Experimento.Faixa(13, 20)));

    Experimento.Rotulo r = exp.new Rotulo();                        // interna: precisa de exp
    System.out.println(r.texto());
    System.out.println(exp.rotulo().texto());

    new Cultivo("Ipê");
    new Cultivo("Aroeira");
    Cultivo.Contagem contagem = new Cultivo.Contagem();
    System.out.println("Cultivos criados: " + contagem.total());

    System.out.println(new Bancada().descrever());
}
