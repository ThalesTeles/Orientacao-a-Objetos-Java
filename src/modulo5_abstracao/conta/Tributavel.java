package modulo5_abstracao.conta;

/**
 * INTERFACE: um contrato de comportamento ("quem é Tributavel sabe calcular tributos"),
 * sem dizer COMO. Qualquer classe pode assumir o contrato com "implements", tenha ou
 * não parentesco com as demais (ContaCorrente e SeguroDeVida não têm).
 *
 * No Python, o duck typing aceitaria qualquer objeto com calcular_tributos().
 * Em Java, "se anda como pato" precisa estar ESCRITO no contrato.
 */
public interface Tributavel {

    // Constante: em interface, todo atributo é implicitamente public static final (Aula 22).
    float ALIQUOTA_PADRAO = 0.01f;

    // Método abstrato: implicitamente public abstract. Quem implementa é OBRIGADO a escrevê-lo.
    float calcularTributos();

    // Aula 26: método default (Java 8). Tem corpo e é herdado por quem implementa,
    // que pode usá-lo ou sobrescrevê-lo. Chama o método abstrato acima.
    default String resumoTributos() {
        return String.format("Tributos devidos: R$ %.2f", calcularTributos());
    }
}
