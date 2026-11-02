import java.util.*;

// Guia 7, etapa 2: import sob demanda (*) traz os nomes do pacote, não o seu conteúdo.
public class AppImportsDemanda {

    void main() {
        int[] medidas = {30, 10, 20};
        Arrays.sort(medidas);
        System.out.println(Arrays.toString(medidas));

        Random sorteio = new Random(42);
        System.out.println("sorteio com semente 42: " + sorteio.nextInt(100));
    }
}
