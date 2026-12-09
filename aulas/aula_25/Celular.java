package aula_25;

class Celular implements Gravador, Filmador{
    @Override
    public void iniciar(){
        System.out.println("iniciando...");
    }
}
