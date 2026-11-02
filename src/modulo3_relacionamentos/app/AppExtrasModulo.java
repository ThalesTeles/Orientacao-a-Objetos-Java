import module java.base;

// Guia 7, extras: import module traz de uma vez os pacotes exportados por um módulo (JLS 7.5.5).
// Classe comum: o arquivo compacto já faz esse import sozinho.
public class AppExtrasModulo {

    void main() {
        int[] medidas = {30, 10, 20};
        Arrays.sort(medidas);
        System.out.println(Arrays.toString(medidas));
        System.out.println(LocalDate.of(2026, 11, 2).getDayOfWeek());
    }
}
