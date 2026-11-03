package modulo8_projeto.erros;

import modulo8_projeto.revisao.EmprestimoRascunho;

// ERRO INTENCIONAL (em tempo de execução, o arquivo compila): o rascunho confia no índice que recebe.
// Fica em erros/ por seguir a convenção do repositório; não entra na compilação de verificação.
public class ErroRascunhoIndiceFora {
    public static void main(String[] args) {
        EmprestimoRascunho r = new EmprestimoRascunho();
        r.emprestar(3, 7); // lista vazia: IndexOutOfBoundsException
    }
}
