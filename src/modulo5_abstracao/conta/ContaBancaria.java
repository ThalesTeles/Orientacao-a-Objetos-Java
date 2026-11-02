package modulo5_abstracao.conta;

/**
 * Classe base do domínio bancário.
 *
 * Aula 23: a classe é ABSTRACT. Uma "conta bancária" genérica não existe na
 * vida real (toda conta é corrente, especial...), então o Java impede
 * "new ContaBancaria(...)": a classe só serve de base para as filhas.
 *
 * Aula 22: o número da conta é gerado por um contador STATIC compartilhado.
 *
 * Aula 26: a classe implementa Comparable<ContaBancaria>, um contrato do próprio
 * JDK que ensina o Java a ordenar contas (ver compareTo e AppEscolha).
 */
public abstract class ContaBancaria implements Comparable<ContaBancaria> {

    // Atributos STATIC: uma única cópia, compartilhada por todas as contas
    private static int proximoNumero = 1000;
    private static int totalContasCriadas;

    // Atributos de instância
    private float saldo;
    private String titular;
    private final int numero;

    public ContaBancaria(String titular, float saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
        this.numero = proximoNumero;
        proximoNumero++;
        totalContasCriadas++;
    }

    /**
     * Comportamento PADRÃO de saque: só permite sacar até o saldo disponível.
     * As subclasses herdam este comportamento e podem sobrescrevê-lo (@Override).
     */
    public boolean sacar(float valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido.");
            return false;
        }
        if (valor > saldo) {
            System.out.println("Saldo insuficiente para " + titular + ".");
            return false;
        }
        debitar(valor);
        System.out.println(titular + " sacou R$" + valor + ". Saldo atual: R$" + saldo);
        return true;
    }

    public void depositar(float valor) {
        if (valor <= 0) {
            System.out.println("Valor de depósito inválido.");
            return;
        }
        saldo += valor;
        System.out.println(titular + " depositou R$" + valor + ". Saldo atual: R$" + saldo);
    }

    /**
     * protected: as subclasses (como ContaEspecial) podem debitar o saldo, que
     * continua private e protegido de qualquer outra classe.
     */
    protected void debitar(float valor) {
        saldo -= valor;
    }

    public float getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public int getNumero() {
        return numero;
    }

    public static int getTotalContasCriadas() {
        return totalContasCriadas;
    }

    /**
     * Contrato de Comparable: negativo se ESTA conta vem antes da outra,
     * zero se são equivalentes e positivo se vem depois. Aqui, ordem crescente de saldo.
     */
    @Override
    public int compareTo(ContaBancaria outra) {
        return Float.compare(this.saldo, outra.saldo);
    }

    @Override
    public String toString() {
        return String.format("Conta %d | %s | saldo R$ %.2f", numero, titular, saldo);
    }
}
