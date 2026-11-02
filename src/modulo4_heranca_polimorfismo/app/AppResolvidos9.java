import modulo4_heranca_polimorfismo.heranca.exercicios.Alfa;
import modulo4_heranca_polimorfismo.heranca.exercicios.Gama;
import modulo4_heranca_polimorfismo.heranca.exercicios.ContaPoupanca;
import modulo4_heranca_polimorfismo.heranca.exercicios.Professor;
import modulo4_heranca_polimorfismo.heranca.exercicios.Servidor;
import modulo4_heranca_polimorfismo.heranca.exercicios.TecnicoAdministrativo;

void main() {
    // Resolvido 1: servidores da universidade
    Servidor[] servidores = {
        new Professor("Márcia Ramos", "P-2041", 9500.0f, "Doutora", 40),
        new TecnicoAdministrativo("Carlos Souza", "T-1187", 4200.0f, "Secretaria")
    };
    for (Servidor s : servidores) {
        System.out.println(s.getMatricula() + " | " + s.getNome() + " | R$ " + s.getSalarioBase());
    }
    Professor prof = (Professor) servidores[0];
    System.out.println(prof.getTitulacao() + ", " + prof.getCargaHoraria() + " h");

    // Resolvido 2: ordem de construção
    System.out.println("new Gama():");
    new Gama();
    System.out.println("new Alfa(5):");
    new Alfa(5);

    // Resolvido 3: a correção do erro do super() implícito
    ContaPoupanca poupanca = new ContaPoupanca("Ana Lima", 3003, 1000.0f, 0.01f);
    poupanca.render();
}
