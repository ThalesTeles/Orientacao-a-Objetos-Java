import aula_25.ContaCorrente;
import aula_25.SeguroDeVida;
import aula_25.Tributavel;

// OBJETIVO: Criar um método que receba uma lista de coisas que calculam tributos e retorne o total

// TENTIVA 1: Um método por classe
float tributosDasContas(ContaCorrente[] contas){
    // Somar o total de tributos em TODAS as contas em contas
        // 1. Inicializar a variável acumuladora
        // 2. Percorrer o vetor de Contas
        // 3. Para cada conta calcular o seu atributos e incrementar numa variável acumuladora

    float total = 0;
    // For tradicional -> (Inicializaçao;Condição;Passo)
    for(int i = 0; i < contas.length; i++){
        total += contas[i].calcularTributos();
    }
    /*

    // For...each -> (tipo variavel: vetor)
    // A variável irá assumir, em cada iteração, o valor de um elemento do vetor, em ordem.
    // É um forma útil de percorrer um vetor quando não precisamos dos seus índices.
    for(ContaBancaria c: contas){
        total += c.calcularTributos();
    }

    */

   return total;
}
float tributosDosSeguros(SeguroDeVida[] seguros){
    float total = 0;
    for (SeguroDeVida s: seguros){
        total += s.calcularTributos();
    }
    return total;
}
// Cada objeto novo que precisa calcular tributos precisa de um método novo para isso

// TENTATIVA 2: Superclasse Object com instanceof
float tributosDeTudo(Object[] itens){
    float total = 0;

    // Forma explicita de downcasting
    for (Object elemento : itens){
        if (elemento instanceof ContaCorrente){
            ContaCorrente conta = (ContaCorrente) elemento;
            total += conta.calcularTributos();
        } else if (elemento instanceof SeguroDeVida){
            SeguroDeVida seguro = (SeguroDeVida) elemento;
            total += seguro.calcularTributos();
        }
    }

    // // Forma compacta de realizar o downcasting. conta = (ContaBancaria) elemento
    // for (Object elemento: itens){
    //     if (elemento instanceof ContaCorrente conta){
    //         total += conta.calcularTributos();
    //     } else if (elemento instanceof SeguroDeVida seguro){
    //         total += seguro.calcularTributos();
    //     }
    // }

    return total;
}
// Cada objeto novo que tenha o método calcularTributos vira uma nova condição
// Objetos que não sejam SeguroDeVida ou ContaCorrente não são somados ao total
    // Ao receber um objeto sem ".calcularTributos()" ele não entra no total, passa despercebido

// RESOLUÇÃO: Utilizar um Interface para relacionar as classes que possuem ".calcularTributos()"
float somarTributos(Tributavel[] tributaveis){
    float total = 0;
    for (Tributavel t : tributaveis){
        total += t.calcularTributos();
    }
    return total;
}

void main(){
    ContaCorrente[] contas = {
        new ContaCorrente(1000),
        new ContaCorrente(300),
        new ContaCorrente(2000)
    };
    SeguroDeVida[] seguros = {
        new SeguroDeVida(10_000),
        new SeguroDeVida(20_000),
        new SeguroDeVida(50_100)
    };
    Object[] objetos = {
        contas[0],
        seguros[0],
        "Uma instância de String não possui o método .calcularTributos()"
    };

    Tributavel t1 = contas[0];
    Tributavel t2 = seguros[0];
    System.out.println(Tributavel.ALIQUOTA_PADRAO);

    System.out.println(
        "TotalContas: " + tributosDasContas(contas) + "\n" +
        "TotalSeguros: " + tributosDosSeguros(seguros) + "\n" +
        "TotalObjetos: " + tributosDeTudo(objetos) + "\n" +
        "TotalTributáveis: " + somarTributos(new Tributavel[]{t1,t2})
    );
}
