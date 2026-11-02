import modulo3_relacionamentos.agregacao.Laboratorio;
import modulo3_relacionamentos.agregacao.Microscopio;

// Guia 8, etapa 2: agregação. A parte nasce fora do todo, é compartilhável e sobrevive a ele.
void main() {
    Microscopio zeiss = new Microscopio("MIC-01");
    Laboratorio botanica = new Laboratorio("Botânica", 3);
    Laboratorio ecologia = new Laboratorio("Ecologia", 2);

    botanica.instalar(zeiss);
    ecologia.instalar(zeiss);            // a mesma parte em dois todos
    zeiss.ligar();                       // alteramos a parte por uma referência...
    botanica.listar();                   // ...e os dois todos enxergam
    ecologia.listar();

    botanica = null;                     // o todo deixa de ser alcançável
    System.out.println("Depois de descartar a Botânica: " + zeiss.descrever());

    Microscopio devolvido = ecologia.retirar("MIC-01");
    System.out.println("Retirado da Ecologia: " + devolvido.descrever());
    ecologia.listar();
}
