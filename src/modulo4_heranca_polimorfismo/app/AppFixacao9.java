import java.util.ArrayList;
import modulo4_heranca_polimorfismo.heranca.exercicios.Ave;
import modulo4_heranca_polimorfismo.heranca.exercicios.Carro;
import modulo4_heranca_polimorfismo.heranca.exercicios.Garagem;
import modulo4_heranca_polimorfismo.heranca.exercicios.Laranja;
import modulo4_heranca_polimorfismo.heranca.exercicios.Onibus;
import modulo4_heranca_polimorfismo.heranca.exercicios.Veiculo;
import modulo4_heranca_polimorfismo.heranca.objeto.Exemplar;
import modulo4_heranca_polimorfismo.heranca.objeto.ExemplarHerbario;

void cadeia(Class<?> tipo) {
    String linha = tipo.getSimpleName();
    for (Class<?> c = tipo.getSuperclass(); c != null; c = c.getSuperclass()) {
        linha += " -> " + c.getSimpleName();
    }
    System.out.println(linha);
}

void main() {
    // Fixação 2
    System.out.println("new Laranja():");
    new Laranja();

    // Fixação 5
    cadeia(Integer.class);
    cadeia(String.class);
    cadeia(int[].class);
    cadeia(ArrayList.class);
    cadeia(Object.class);

    // Fixação 6
    Exemplar e = new Exemplar("E-1", "Opuntia");
    ExemplarHerbario h = new ExemplarHerbario("E-1", "Opuntia", "UEPB");
    System.out.println(e.equals(h) + " " + h.equals(e) + " " + e.equals(e));

    // Fixação 8
    Garagem garagem = new Garagem(new Veiculo[] {new Carro("ABC-1D23", 4), new Onibus("XYZ-9K87", 42)});
    System.out.println(garagem.getTotalDeVagas());

    // Fixação 9
    Ave arara = new Ave("Arara-azul", 120.0f);
    System.out.println(arara.getNome() + " | " + arara.getPatas() + " patas | " + arara.getEnvergaduraCm() + " cm");
}
