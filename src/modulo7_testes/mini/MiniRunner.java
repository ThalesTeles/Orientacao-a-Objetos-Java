package modulo7_testes.mini;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;

/**
 * Um executor de testes em miniatura, para mostrar o que o JUnit faz por baixo dos panos:
 * descobre os métodos marcados, cria um objeto NOVO da classe para cada um, executa e
 * classifica o resultado em passou, falhou (AssertionError) ou erro (qualquer outra exceção).
 */
public final class MiniRunner {

    private MiniRunner() {
    }

    /** O "assert" do mini-executor: lança AssertionError quando a condição é falsa. */
    public static void verificar(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new AssertionError(mensagem);
        }
    }

    public static void verificarIgual(Object esperado, Object obtido) {
        if (!esperado.equals(obtido)) {
            throw new AssertionError("esperado <" + esperado + "> mas foi <" + obtido + ">");
        }
    }

    public static void executar(Class<?> classeDeTestes) {
        int passou = 0;
        int falhou = 0;
        int erro = 0;
        // getDeclaredMethods não garante ordem nenhuma: ordenamos por nome para a saída ser sempre a mesma.
        Method[] metodos = classeDeTestes.getDeclaredMethods();
        Arrays.sort(metodos, Comparator.comparing(Method::getName));
        for (Method metodo : metodos) {
            if (!metodo.isAnnotationPresent(MeuTeste.class)) {
                continue;
            }
            try {
                Object instancia = classeDeTestes.getDeclaredConstructor().newInstance();
                metodo.invoke(instancia);
                System.out.println("PASSOU  " + metodo.getName());
                passou++;
            } catch (InvocationTargetException e) {
                Throwable causa = e.getCause();
                if (causa instanceof AssertionError) {
                    System.out.println("FALHOU  " + metodo.getName() + ": " + causa.getMessage());
                    falhou++;
                } else {
                    System.out.println("ERRO    " + metodo.getName() + ": " + causa);
                    erro++;
                }
            } catch (ReflectiveOperationException e) {
                throw new IllegalStateException("não consegui criar " + classeDeTestes.getName(), e);
            }
        }
        System.out.println(passou + " passou, " + falhou + " falhou, " + erro + " com erro");
    }
}
