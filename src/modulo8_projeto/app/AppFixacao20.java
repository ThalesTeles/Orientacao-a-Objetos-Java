import java.time.LocalDate;
import modulo8_projeto.biblioteca.dominio.Biblioteca;
import modulo8_projeto.biblioteca.dominio.BibliotecaException;
import modulo8_projeto.biblioteca.dominio.Dvd;
import modulo8_projeto.biblioteca.dominio.Leitor;
import modulo8_projeto.biblioteca.dominio.Livro;
import modulo8_projeto.biblioteca.dominio.Revista;

// Guia 20: confere a previsão da fixação 4 (multas) e mostra o estado do exemplo do exercício resolvido de leitura.
void main() throws BibliotecaException {
    Biblioteca b = new Biblioteca();
    b.adicionar(new Livro(1, "Dom Casmurro", 1899, "Machado de Assis"));
    b.adicionar(new Revista(2, "Ciência Hoje", 2024, 412));
    b.adicionar(new Dvd(3, "Planeta Terra", 2006, 550));
    b.adicionar(new Leitor(100, "Márcia Ramos"));

    LocalDate retirada = LocalDate.of(2026, 12, 1);
    b.emprestar(1, 100, retirada);
    b.emprestar(2, 100, retirada);
    b.emprestar(3, 100, retirada);

    double livro = b.devolver(1, LocalDate.of(2026, 12, 31));
    double revista = b.devolver(2, LocalDate.of(2026, 12, 12));
    double dvd = b.devolver(3, LocalDate.of(2026, 12, 4));
    System.out.printf("Livro: R$ %.2f | Revista: R$ %.2f | DVD: R$ %.2f | Total: R$ %.2f%n",
            livro, revista, dvd, livro + revista + dvd);
}
