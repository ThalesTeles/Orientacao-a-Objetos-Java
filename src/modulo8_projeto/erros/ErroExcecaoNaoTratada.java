package modulo8_projeto.erros;

import java.time.LocalDate;
import modulo8_projeto.biblioteca.dominio.Biblioteca;

// ERRO INTENCIONAL (não compila): emprestar() declara BibliotecaException, que é verificada.
public class ErroExcecaoNaoTratada {
    public static void main(String[] args) {
        new Biblioteca().emprestar(1, 100, LocalDate.now());
    }
}
