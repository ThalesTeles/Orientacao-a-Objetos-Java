package aula_26.duplicacao_default;

public interface Interface2 extends Interface1 {
    
    @Override
    default String metodoTeste(){
        return "Testando a partir da subclasse...";
    }
    void executar();
}
