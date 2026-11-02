import java.sql.*;
import java.util.*;

// ERRO INTENCIONAL (Guia 7): Date existe em java.util e em java.sql; os dois * trazem o nome.
public class ErroImportAmbiguo {

    void main() {
        Date hoje = null;
        System.out.println(hoje);
    }
}
