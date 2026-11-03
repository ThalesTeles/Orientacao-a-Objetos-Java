package modulo7_testes.mini;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Anotação de marcação, no estilo do @Test do JUnit: não faz nada sozinha, só "etiqueta" o método.
 * RUNTIME faz a etiqueta continuar visível quando o programa roda (o MiniRunner a lê por reflexão).
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface MeuTeste {
}
