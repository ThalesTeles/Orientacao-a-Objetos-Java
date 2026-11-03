import modulo6_dados_excecoes_io.excecoes.exercicios.LeituraForaDaFaixaException;
import modulo6_dados_excecoes_io.excecoes.exercicios.SensorDeEstufa;

// Guia 17: exercícios resolvidos.

// Resolvido 1: sensor de estufa com exceção personalizada.
void resolvido1() {
    SensorDeEstufa sensor = new SensorDeEstufa();
    double[] leituras = {22.5, 24.0, 85.3, 23.1, -40.0, 25.4};
    for (double leitura : leituras) {
        try {
            sensor.registrar(leitura);
        } catch (LeituraForaDaFaixaException e) {
            System.out.println("descartada: " + e.getMessage());
        }
    }
    System.out.printf("%d leituras válidas, média %.2f °C%n", sensor.getQuantidade(), sensor.media());
    try {
        new SensorDeEstufa().media();
    } catch (IllegalStateException e) {
        System.out.println("sem leituras: " + e.getMessage());
    }
}

// Resolvido 2: prever a saída (finally também roda com continue e break).
String percorrer(String[] entradas) {
    StringBuilder sb = new StringBuilder();
    for (String entrada : entradas) {
        try {
            int v = Integer.parseInt(entrada);
            if (v == 0) {
                break;
            }
            if (v < 0) {
                continue;
            }
            sb.append(100 / v).append(' ');
        } catch (NumberFormatException e) {
            sb.append("? ");
        } finally {
            sb.append("| ");
        }
    }
    return sb.toString();
}

// Resolvido 3: tradução de um try/except/else/finally de outra linguagem (o else vira o código depois do try interno).
Integer lerIdade(String texto) {
    try {
        int idade;
        try {
            idade = Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            System.out.println("não é número");
            return null;
        }
        if (idade < 0) {
            throw new IllegalArgumentException("idade negativa");
        }
        return idade;
    } finally {
        System.out.println("fim da leitura");
    }
}

void main() {
    System.out.println("--- Resolvido 1");
    resolvido1();
    System.out.println("--- Resolvido 2");
    System.out.println(percorrer(new String[] {"4", "x", "-3", "20", "0", "5"}));
    System.out.println("--- Resolvido 3");
    System.out.println(lerIdade("42"));
    System.out.println(lerIdade("abc"));
    try {
        lerIdade("-5");
    } catch (IllegalArgumentException e) {
        System.out.println("main: " + e.getMessage());
    }
}
