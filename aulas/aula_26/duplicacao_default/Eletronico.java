package aula_26.duplicacao_default;

public class Eletronico implements Interface1, Interface2{

    public static void main(String[] args){
        Eletronico ele = new Eletronico();
        System.out.println(ele.metodoTeste());
    }

    @Override
    public void executar() {
        System.out.println("Executando...");
    }
}
