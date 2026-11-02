import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaBancaria;
import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaDistraida;

// Guia 10, Etapa 2: sem @Override, declarar sacar(double) vira sobrecarga e passa em silêncio.
void main() {
    ContaDistraida distraida = new ContaDistraida("Márcia Ramos", 2002, 500.0f, 1000.0f);
    ContaBancaria comoConta = distraida;

    System.out.println("sacar(600.0f) pela variável ContaDistraida: " + distraida.sacar(600.0f));
    System.out.println("sacar(600.0)  pela variável ContaDistraida: " + distraida.sacar(600.0));
    System.out.println("sacar(600.0f) pela variável ContaBancaria:  " + comoConta.sacar(600.0f));
}
