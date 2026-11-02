import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaBancaria;
import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaEspecial;
import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaPoupanca;

// Guia 10, Etapa 6: upcast, downcast e instanceof (com e sem variável de padrão).
void main() {
    ContaBancaria[] contas = {
        new ContaBancaria("Thales Teles", 1001, 500.0f),
        new ContaEspecial("Márcia Ramos", 2002, 500.0f, 1000.0f),
        new ContaPoupanca("Ana Souza", 3003, 500.0f)
    };

    ContaBancaria generica = new ContaEspecial("Márcia Ramos", 2002, 500.0f, 1000.0f);   // upcast: implícito
    ContaEspecial especifica = (ContaEspecial) generica;                                 // downcast: explícito
    System.out.println("limite pelo downcast: " + especifica.getLimiteCredito());

    for (ContaBancaria conta : contas) {
        if (conta instanceof ContaPoupanca poupanca) {          // testa e já declara a variável
            poupanca.render(0.01f);
            System.out.println("rendeu: " + poupanca);
        } else if (conta instanceof ContaEspecial) {            // só testa
            System.out.println("especial: " + conta.getNumero());
        } else {
            System.out.println("comum: " + conta.getNumero());
        }
    }

    ContaBancaria nula = null;
    System.out.println("null instanceof ContaBancaria: " + (nula instanceof ContaBancaria));
    System.out.println("especial instanceof ContaBancaria: " + (generica instanceof ContaBancaria));
    System.out.println("comum instanceof ContaEspecial: " + (contas[0] instanceof ContaEspecial));
}
