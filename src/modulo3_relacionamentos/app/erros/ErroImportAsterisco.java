import java.*;

// ERRO INTENCIONAL (Guia 7): o * importa as classes de UM pacote, não os subpacotes.
public class ErroImportAsterisco {

    void main() {
        Object o = new Object();
        System.out.println(o != null);
    }
}
