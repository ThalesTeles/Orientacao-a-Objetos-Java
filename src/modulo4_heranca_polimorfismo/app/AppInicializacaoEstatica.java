import modulo4_heranca_polimorfismo.estatico.inicializacao.Carregada;
import modulo4_heranca_polimorfismo.estatico.inicializacao.Derivada;
import modulo4_heranca_polimorfismo.estatico.inicializacao.TabelaPeriodica;
import java.util.Map;

// Guia 11, Etapa 6: quando e em que ordem a classe e o objeto são inicializados.
void main() {
    System.out.println("--- ordem de inicialização (primeiro new)");
    new Derivada();
    System.out.println("--- segundo new");
    new Derivada();

    System.out.println("--- carga sob demanda");
    System.out.println("lendo a constante: " + Carregada.CONSTANTE);
    Class<?> classe = Carregada.class;
    System.out.println("referência à classe: " + classe.getSimpleName());
    System.out.println("lendo a variável static:");
    System.out.println(Carregada.variavel);
    Carregada.metodo();

    System.out.println("--- bloco static que preenche uma tabela");
    double agua = TabelaPeriodica.massaMolar(Map.of("H", 2, "O", 1));
    System.out.printf("H2O: %.3f g/mol%n", agua);
    System.out.printf("NaCl: %.3f g/mol%n", TabelaPeriodica.massaMolar(Map.of("Na", 1, "Cl", 1)));
}
