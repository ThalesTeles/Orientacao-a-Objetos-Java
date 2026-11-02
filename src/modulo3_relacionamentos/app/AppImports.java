import java.util.Scanner;
import modulo2_encapsulamento.encapsulamento.Planta;

// Guia 7, etapa 2: java.lang implícito, import de tipo simples e nome qualificado.
// Classe comum (e não arquivo compacto): o arquivo compacto já importa o módulo java.base sozinho.
public class AppImports {

    void main() {
        // Math e String estão em java.lang: nenhum import é necessário
        System.out.println("raiz de 2: " + Math.sqrt(2));

        // import de tipo simples: Scanner e Planta (a do pacote encapsulamento)
        Scanner teclado = new Scanner("Ipê 100");
        Planta ipe = new Planta(teclado.next(), teclado.nextDouble());
        System.out.println(ipe.descrever());

        // sem import: o nome qualificado completo
        java.time.LocalDate dia = java.time.LocalDate.of(2026, 11, 2);
        System.out.println(dia.getDayOfWeek());

        // duas classes Planta no mesmo programa: a outra só pelo nome qualificado
        modulo2_encapsulamento.pilares.Planta samambaia =
            new modulo2_encapsulamento.pilares.Planta("Samambaia", 40);
        System.out.println(samambaia.descrever());
    }
}
