import modulo3_relacionamentos.agregacao.Laboratorio;
import modulo3_relacionamentos.agregacao.Microscopio;
import modulo3_relacionamentos.exercicios.estufa.Estufa;
import modulo3_relacionamentos.exercicios.projeto.Pesquisador;
import modulo3_relacionamentos.exercicios.projeto.Projeto;

// Guia 8, exercícios resolvidos 1 a 3.
void main() {
    // Resolvido 1: pesquisadores (agregação) e etapas (composição).
    Pesquisador marcia = new Pesquisador("Márcia");
    Pesquisador joao = new Pesquisador("João");
    Projeto cerrado = new Projeto("Regeneração no cerrado");
    Projeto caatinga = new Projeto("Sementes da caatinga");
    cerrado.adicionarPesquisador(marcia);
    cerrado.adicionarPesquisador(joao);
    caatinga.adicionarPesquisador(marcia);       // a mesma pesquisadora em dois projetos
    cerrado.planejarEtapa("Coleta", 6);
    cerrado.planejarEtapa("Germinação", 10);
    cerrado.resumir();
    caatinga.resumir();

    // Resolvido 2: quem guarda o quê depois de mover um microscópio.
    Microscopio m = new Microscopio("A");
    Laboratorio x = new Laboratorio("X", 2);
    Laboratorio y = new Laboratorio("Y", 2);
    x.instalar(m);
    y.instalar(x.retirar("A"));
    m.ligar();
    x.listar();
    y.listar();
    System.out.println("Retirar Z de Y: " + y.retirar("Z"));

    // Resolvido 3: Alarme (interna) lê o limite; Leitura (static) é só dado.
    Estufa estufa = new Estufa("Estufa 1", 30.0);
    estufa.registrar(28.5);
    estufa.registrar(31.2);
}
