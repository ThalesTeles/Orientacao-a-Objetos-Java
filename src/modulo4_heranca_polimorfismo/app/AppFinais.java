import modulo4_heranca_polimorfismo.estatico.finais.Amostra;
import modulo4_heranca_polimorfismo.estatico.finais.ProtocoloDeCampo;
import modulo4_heranca_polimorfismo.estatico.finais.Registro;
import modulo4_heranca_polimorfismo.estatico.finais.Sigla;

// Guia 11, Etapa 5: final em atributo, variável, método e classe.
void main() {
    Amostra a = new Amostra("AM-001", "Opuntia ficus-indica", 12.5);
    System.out.println(a.especie + " (" + a.getCodigo() + ")");
    a.pesarNovamente(11.8);

    System.out.println("--- final com objeto mutável");
    Registro r = new Registro("Márcia Ramos");
    r.anotacoes.append("coleta às 7h");
    r.anotacoes.append("; solo úmido");
    System.out.println(r.getResponsavel() + ": " + r.anotacoes);

    System.out.println("--- classe e método final");
    System.out.println(new Sigla("ufpb").getTexto());
    System.out.println(new ProtocoloDeCampo().executar());
}
