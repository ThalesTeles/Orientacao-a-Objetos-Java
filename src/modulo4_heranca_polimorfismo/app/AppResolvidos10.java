import modulo4_heranca_polimorfismo.polimorfismo.exercicios.Acido;
import modulo4_heranca_polimorfismo.polimorfismo.exercicios.AcidoForte;
import modulo4_heranca_polimorfismo.polimorfismo.exercicios.Coleta;
import modulo4_heranca_polimorfismo.polimorfismo.exercicios.ColetaDeAgua;
import modulo4_heranca_polimorfismo.polimorfismo.exercicios.ColetaDeSolo;
import modulo4_heranca_polimorfismo.polimorfismo.exercicios.ColetaDeTecido;
import modulo4_heranca_polimorfismo.polimorfismo.exercicios.Planilha;
import modulo4_heranca_polimorfismo.polimorfismo.exercicios.Reagente;

// Guia 10: exercícios resolvidos 1 (teste de mesa) e 3 (modelagem). O 2 é de compilação (erros/ErrosResolvido2.java).
@SuppressWarnings("static")   // o exercício 1 chama métodos static por variáveis de propósito
void main() {
    System.out.println("--- Resolvido 1");
    Reagente r = new AcidoForte();
    Acido a = new AcidoForte();
    System.out.println(r.nome);
    System.out.println(a.nome);
    System.out.println(r.identificar());
    System.out.println(r.relatorio());
    System.out.println(a.relatorio());
    System.out.println(((Reagente) a).nome);
    System.out.println(r.familia());
    System.out.println(a.familia());

    System.out.println("--- Resolvido 3");
    Coleta[] coletas = { new ColetaDeSolo(3), new ColetaDeAgua(true), new Coleta() };
    for (Coleta coleta : coletas) {
        System.out.println(coleta);
    }
    System.out.println("Total: " + Planilha.total(coletas));
    Coleta[] comTecido = { coletas[0], coletas[1], coletas[2], new ColetaDeTecido() };
    System.out.println("Total com tecido: " + Planilha.total(comTecido));
}
