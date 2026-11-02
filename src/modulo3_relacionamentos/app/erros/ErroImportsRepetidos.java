import java.sql.Date;
import java.util.Date;

// ERRO INTENCIONAL (Guia 7): dois imports de tipo simples com o mesmo nome.
public class ErroImportsRepetidos {

    void main() {
        Date hoje = null;
        System.out.println(hoje);
    }
}
