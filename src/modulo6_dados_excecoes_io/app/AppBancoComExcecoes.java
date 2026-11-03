import java.util.Scanner;
import modulo6_dados_excecoes_io.excecoes.conta.BancoException;
import modulo6_dados_excecoes_io.excecoes.conta.BancoSeguro;
import modulo6_dados_excecoes_io.excecoes.conta.ContaSegura;
import modulo6_dados_excecoes_io.excecoes.conta.SaldoInsuficienteException;

// Guia 17, objetivo do guia: um laço de comandos que não encerra com entrada inválida e trata cada falha do modo certo.
void executar(BancoSeguro banco, String comando) throws BancoException {
    String[] p = comando.trim().split("\\s+");
    switch (p[0]) {
        case "depositar" -> banco.buscar(Integer.parseInt(p[1])).depositar(Double.parseDouble(p[2]));
        case "sacar" -> banco.buscar(Integer.parseInt(p[1])).sacar(Double.parseDouble(p[2]));
        case "transferir" -> banco.transferir(Integer.parseInt(p[1]), Integer.parseInt(p[2]), Double.parseDouble(p[3]));
        case "saldo" -> System.out.println(banco.buscar(Integer.parseInt(p[1])));
        default -> throw new IllegalArgumentException("comando desconhecido: " + p[0]);
    }
}

void main() {
    BancoSeguro banco = new BancoSeguro();
    ContaSegura ana = new ContaSegura("Ana Lima", 100.0);
    ContaSegura beto = new ContaSegura("Beto Souza", 50.0);
    banco.abrir(ana);
    banco.abrir(beto);

    Scanner entrada = new Scanner("""
        saldo 5000
        sacar 5000 30
        sacar 5000 500
        sacar 5000 abc
        sacar 5000
        depositar 5000 -10
        saldo 9999
        transferir 5000 5001 50
        transferir 5000 9999 10
        pagar 5000 5
        saldo 5000
        saldo 5001
        """);
    while (entrada.hasNextLine()) {
        String comando = entrada.nextLine();
        System.out.println("> " + comando);
        try {
            executar(banco, comando);
        } catch (SaldoInsuficienteException e) {
            System.out.printf("Faltam R$ %.2f para esse saque.%n", e.getFaltante());
        } catch (BancoException e) {
            System.out.println("Operação recusada: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Número inválido: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Faltam argumentos no comando.");
        } catch (IllegalArgumentException e) {
            System.out.println("Pedido inválido: " + e.getMessage());
        }
    }
    System.out.println("Fim.");
}
