# Orientação a Objetos com Java (TC44E)

Este repositório armazena os códigos-fonte, exemplos práticos e exercícios desenvolvidos durante os encontros da disciplina TC44E na escola de programação PROFiA.

Embora o curso esteja registrado institucionalmente como "Estrutura de Dados", o currículo foi integralmente adaptado para focar na transição de paradigma e no aprofundamento em Programação Orientada a Objetos (POO) utilizando a linguagem Java. As aulas possuem duração de 1h30 e ocorrem semanalmente às quartas-feiras; as reposições têm 1h e acontecem às segundas.

## Documentação do Curso

Para acompanhamento do progresso, cronograma e diretrizes teóricas, consulte os documentos oficiais do repositório:

* **[Ementa](/EMENTA.md):** Contém a divisão em módulos, desde os fundamentos da JVM até a construção do projeto final.
* **Registros de Aulas:** histórico de cada encontro, no portal da PROFiA.
* **[Cronograma de Aulas](/CRONOGRAMA-AULAS.md):** Datas das próximas aulas, incluindo as reposições.

## Como achar o código

O repositório tem duas partes:

* **`src/`: código dos guias.** Exemplos, programas, exercícios resolvidos e erros de propósito, como os guias mostram.
* **`aulas/`: código que escrevemos ao vivo nas aulas**, uma pasta por aula (`aulas/aula_25/`), do jeito que ficou no fim do encontro. Veja o [`aulas/README.md`](/aulas/README.md).

Para achar as classes de um guia, abra o **[GUIAS.md](/GUIAS.md)**: para cada guia, a lista de arquivos com link, separada em programas, classes, exercícios, testes e erros de propósito, com uma descrição curta de cada um.

## Estrutura do Repositório

O projeto é um diretório Java não gerenciado (sem Maven/Gradle; o `pom-junit.xml` é só uma demonstração opcional do Módulo 7), focado na compreensão pura da linguagem. O código está organizado **por módulo e conteúdo** dentro de `src/`, seguindo a [Ementa](/EMENTA.md). Cada pasta de módulo é também um pacote Java:

```
src/
├── modulo1_fundamentos/
│   ├── jvm/, tipos/, operadores/, decisao/, repeticao/, entrada_saida/   exemplos do Guia 1 (sem classes)
│   ├── arrays/, metodos/                                                 exemplos do Guia 2
│   ├── referencias/, strings/, empacotamento/                            exemplos do Guia 3
│   ├── exercicios/           exercícios resolvidos dos guias
│   ├── app/                  Ficha, Boletim e Lista (programas dos guias)
│   └── erros/                exemplos que não compilam de propósito
├── modulo2_encapsulamento/
│   ├── classes_e_objetos/    Planta: atributos, métodos e objetos (Guia 4)
│   ├── pilares/              Planta (private), Arvore, Flor: mapa dos quatro pilares (Guia 4)
│   ├── construtores/         Planta (4 construtores), Estufa, Lote, Muda: construtores, this(...), sobrecarga e inicialização (Guia 5)
│   ├── encapsulamento/       Planta (get/set, validação, this), Temperatura*, PoliticasDeAltura, Sombreamento, Coordenada, Parcela (Guia 6)
│   ├── exercicios/           Amostra, Ponto, Canteiro (Guia 4); Solucao, Intervalo, Semente, ClassesDoExercicio1 (Guia 5); Reservatorio, Termostato, Aquario, Vetor2D (Guia 6)
│   └── app/                  AppPlanta, AppPilares e demais programas dos Guias 4 e 5 (erros/ fora da compilação)
├── modulo3_relacionamentos/
│   ├── herbario/             Exsicata, Curadoria, Etiqueta, Duplicata: acesso de pacote e protected (Guia 7)
│   │   └── analise/          ExsicataComDna, DuplicataEnviada: subclasses em outro pacote
│   ├── visibilidade/         Niveis, Vizinha, externo/{Estranha,Derivada}: matriz dos quatro níveis de acesso (Guia 7)
│   ├── exercicios/           estacao/{coleta,relatorio} (Guia 7); projeto, estufa, relacoes (Guia 8)
│   ├── app/                  programas do Guia 7 (imports, níveis, protected); erros/ fora da compilação
│   ├── agregacao/            Carro, Motor, Laboratorio, Microscopio: relação tem-um e agregação (Guia 8)
│   ├── composicao/           Experimento, Medicao, ExperimentoAberto, ExperimentoCopiavel: composição (Guia 8)
│   └── aninhadas/            Experimento (classe interna), Cultivo (static), Bancada (classe auxiliar no arquivo) (Guia 8)
└── modulo4_heranca_polimorfismo/
    ├── heranca/
    │   ├── conta/            ContaBancaria, ContaEspecial (extends, super, @Override)
    │   ├── seres/            Organismo, Planta, Cactacea, Animal: hierarquia, super(...) e this(...) (Guia 9)
    │   ├── construcao/       Organismo, Planta, Cactacea, Colecao com rastros: ordem de construção (Guia 9)
    │   ├── objeto/           Amostra, Exemplar, ExemplarHerbario: Object, toString, equals e super.toString() (Guia 9)
    │   ├── exercicios/       Servidor, Professor, Alfa/Beta/Gama, ContaPoupanca, Semente/Fruto/Laranja, Sensor, Epifita... (Guia 9)
    │   └── erros/            exemplos que não compilam de propósito (fora da compilação)
    ├── polimorfismo/         conta/ (ContaBancaria, ContaEspecial, ContaPoupanca, ContaDistraida), despacho/ (Organismo, Planta, Cactacea, Impressora, Chamadas, Cadeia), exercicios/, erros/ (Guia 10)
    ├── app/                  AppSobrescrita, AppOverrideSilencioso, AppSuperMetodo, AppContasPolimorficas, AppDespacho, AppConversoes, AppResolvidos10, AppFixacao10, AppExtras10 (Guia 10); AppHerancaContas, AppCampos, AppHierarquia, AppConstrucao, AppObject, AppResolvidos9, AppFixacao9, AppExtras9, AppAlternativas (Guia 9); AppContador, AppMetodosStatic, AppConstantes, AppFinais, AppInicializacaoEstatica, AppResolvidos11, AppFixacao11, AppExtras11 (Guia 11)
    └── estatico/
        ├── contador/         ContaComContadorErrado, ContaNumerada: contador de instância × contador de classe (Guia 11)
        ├── metodos/          Temperatura, Termometro, Instrumento, Microscopio: método static, sem this, ocultação (Guia 11)
        ├── constantes/       Fisica, Versao, ClienteDaVersao, Faixas: static final, constante de compilação, final e objeto mutável (Guia 11)
        ├── finais/           Amostra, Registro, Sigla, Protocolo, ProtocoloDeCampo: final em atributo, variável, classe e método (Guia 11)
        ├── inicializacao/    Rastro, Base, Derivada, Carregada, TabelaPeriodica, Catalogo: ordem e momento da inicialização (Guia 11)
        ├── exercicios/       Lote, Laboratorio, Placa, Parametros, Alarme, ContaEmPassos, Painel, ExperimentoBase/Derivado, Calibrador, Medidas (Guia 11)
        └── erros/            exemplos que não compilam (ou falham na inicialização) de propósito, fora da compilação
└── modulo5_abstracao/
    ├── animal/               Animal (abstract) e filhas: método abstrato emitirSom()
    ├── conta/                ContaBancaria (abstract, Comparable), ContaCorrente, ContaEspecial, Tributavel (interface); ContaTarifada (abstract), ContaTarifaFixa, ContaTarifaPercentual (Guia 12)
    ├── abstrata/             medicao/ (Medidor, Pluviometro, MedidorSeguro, Equipamento, Sensor: construtores em abstratas), silencio/ (sem abstract), exercicios/ (Guia 12)
    ├── seguro/               SeguroDeVida: implements Tributavel sem herdar de ContaBancaria
    └── app/                  AppAbstrata, AppContaGenerica, AppContasTarifadas, AppEsquecimentoSilencioso, AppConstrucaoAbstrata, AppAnimais, AppResolvidos12, AppFixacao12, AppExtras12 (Guia 12); AppInterface (Guia 13); AppEscolha, AppLambda (Guia 14)
└── modulo6_dados_excecoes_io/
    ├── colecoes/
    │   ├── estoque/          Produto (equals/hashCode por código), Estoque (lista encapsulada), EstoqueVazando (Guia 15)
    │   ├── banco/            Banco (Map<número, conta>), BancoEmLista (busca linear para comparar) (Guia 16)
    │   ├── hash/             ProdutoSemHash, ProdutoMutavel, ChaveContada, TabelaHashDidatica: equals/hashCode e tabela de hash (Guia 16)
    │   └── exercicios/       ListaDeInteiros (Guia 15); ChaveColidente, PontoHashParcial, PontoHashViolado (Guia 16)
    ├── excecoes/
    │   ├── pilha/            Cadeia: três métodos encadeados para ler uma pilha de chamadas (Guia 17)
    │   ├── conta/            BancoException (raiz verificada), SaldoInsuficienteException, ContaInexistenteException, ContaSegura, BancoSeguro (List com busca por laço) (Guia 17)
    │   ├── recursos/         Recurso (AutoCloseable): try-with-resources e exceções suprimidas (Guia 17)
    │   └── exercicios/       LeituraForaDaFaixaException, SensorDeEstufa, Entrada, Matematica, LeitorRuim; almoxarifado/ (Guia 17)
    ├── persistencia/
    │   ├── conta/            FormatoDeConta (uma conta = uma linha `TIPO;titular;saldo[;limite]`), RepositorioDeContas (carregar/salvar com `Files` e `BufferedReader`/`BufferedWriter`), ArquivoInvalidoException (linha, texto e causa), RepositorioIngenuo (salvar com defeito, de propósito) (Guia 18)
    │   └── exercicios/       ArquivoDeProdutos, NotasDaTurma, LeitorDeNotasRuim, LeitorDeNotas, ResumoDeTemperaturas (Guia 18)
    └── app/                  AppLimiteArray, AppCapacidade, AppArrayList, AppGenericos, AppWrappers, AppInterfaceList, AppPolimorfismoLista, AppRemocao, AppOrdenacaoLista, AppBancoEmLista, AppResolvidos15, AppFixacao15, AppExtras15, AppEncapsulamentoLista (Guia 15); AppBuscaLinear, AppMapa, AppPercurso, AppConjuntos, AppHash, AppOrdem, AppBancoEmMapa, AppResolvidos16, AppFixacao16, AppExtras16 (Guia 16); AppHierarquiaExcecoes, AppMetodosThrowable, AppMenu, AppMultiCatch, AppFinally, AppRecursos, AppSaqueIgnorado, AppSaque, AppPropagacao, AppEncadeamento, AppBancoComExcecoes, AppPraticas, AppResolvidos17, AppFixacao17, AppExtras17 (Guia 17); AppSemPersistencia, AppCaminhos, AppCodificacao, AppEscritaSimples, AppEscritaBuffer, AppAberturaDoArquivo, AppModoAntigo, AppLocale, AppFormato, AppLeituraSimples, AppLeituraComBuffer, AppSplit, AppExcecoesDeArquivo, AppReconstrucao, AppArquivoCorrompido, AppSalvarIngenuo, AppBancoPersistente, AppResolvidos18, AppFixacao18, AppExtras18 (Guia 18; os arquivos de teste saem em `dados/`, ignorada pelo Git); erros/ fora da compilação
```

```
└── modulo7_testes/
    ├── conta/                ContaBancariaTest, ContaEspecialTest, ContaSeguraTest, BancoSeguroTest: testes do domínio bancário (Guia 19)
    ├── colecoes/             EstoqueTest, ProdutoTest, BancoTest: testes de List, Map e equals/hashCode (Guia 19)
    ├── persistencia/         RepositorioDeContasTest: arquivo de verdade em pasta temporária, @TempDir (Guia 19)
    ├── ciclo/                CicloDeVidaTest, CicloPorClasseTest: @BeforeAll, @BeforeEach, @AfterEach, @AfterAll e @TestInstance (Guia 19)
    ├── recursos/             AssercoesTest, RecursosDoJUnitTest: catálogo de asserções, @Nested, @DisplayName, @Disabled, @Tag, suposições (Guia 19)
    ├── apoio/                CapturaDeSaida: lê o que o código imprimiu e devolve o System.out no fim
    ├── mini/                 MeuTeste, MiniRunner, ContaDoMiniTest: um executor de testes de 60 linhas, para ver o que o JUnit faz por dentro
    ├── exercicios/           AlmoxarifadoTest, PrevisaoDeCicloTest, ContaSeguraComDefeitosTest e Corrigida (resolvidos); MatematicaTest, ArquivoDeProdutosTest, ContaSeguraDepositoTest, Vencimento*, TraducaoDoPytestTest (fixação); ExtrasTest
    ├── app/                  AppTesteManual (o "teste" de quem roda o main), AppMiniRunner
    └── erros/                testes que reprovam de propósito (fora da compilação): TestesQueFalham, TesteFragil, TesteQueNaoTestaNada, ClassificacaoDosResultados, ToleranciaDoDelta, TributosDeSaldoNegativo
```

O código das aulas fica fora de `src/`, em `aulas/` (detalhes em [`aulas/README.md`](/aulas/README.md)):

```
aulas/
├── aula_02/   SintaxeBasica: tipos, Scanner, if/switch, laços
├── aula_03/   EscopoArraysMetodos: escopo, arrays, métodos, recursão
├── aula_07/   Personagem: construtor, this, private, getters/setters
├── aula_18/   AppHeranca, AppPolimorfismo (usam as contas do Guia 9)
├── aula_22/   ContaBancaria, StaticClass e AppStatic: atributos, métodos e bloco static
├── aula_25/   interfaces: Tributavel, Imprimivel, Gravador/Filmador, Celular; conta/ (ContaBancaria abstrata)
├── aula_26/   Vazia/Gaveta/Cofre, Operadores, default duplicado, classe auxiliar, exercício 2 (Amostra/Solo)
└── aula_27/   Comparable e Comparator: Estudante, PorMatricula, PorMedia
```

### Como compilar e rodar os testes (Módulo 7)

Os testes usam o JUnit 5, que não vem no JDK. Sem IDE e sem ferramenta de build, basta um único arquivo `.jar` (o *Console Launcher*), baixado uma vez para a pasta `lib/` (ignorada pelo Git):

```
mkdir -p lib
curl -fL -o lib/junit-platform-console-standalone-1.14.4.jar \
  https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-console-standalone/1.14.4/junit-platform-console-standalone-1.14.4.jar

# compila o projeto inteiro (os testes precisam do jar no classpath)
javac -g -Xlint:all -cp lib/junit-platform-console-standalone-1.14.4.jar -d out \
  $(find src -name '*.java' -not -path '*/erros/*' -not -path '*/app/*')

# roda todos os testes
java -jar lib/junit-platform-console-standalone-1.14.4.jar execute --class-path out --scan-class-path
```

Também há o `pom-junit.xml`, **opcional**, só para demonstrar o Maven sem transformar o repositório em projeto Maven (`mvn -f pom-junit.xml test`). Ele não se chama `pom.xml` de propósito: assim o VS Code não troca o modo do projeto.

| Módulo | Pasta | Aulas |
|--------|-------|-------|
| 1. Fundamentos da JVM e Memória | `modulo1_fundamentos/` | 2, 3, 5, 11, 13 |
| 2. Estado e Encapsulamento | `modulo2_encapsulamento/` | 5, 7, 8, 9, 11, 13 |
| 3. Relacionamentos e Modularidade | `modulo3_relacionamentos/` | 8, 9, 13, 14 |
| 4. Herança e Polimorfismo | `modulo4_heranca_polimorfismo/` | 16, 18–22 |
| 5. Contratos e Abstração | `modulo5_abstracao/` | 22–23, 25–26 |
| 6. Dados, Exceções e Persistência | `modulo6_dados_excecoes_io/` | 27, 29–32, 35 |
| 7. Engenharia e Qualidade | `modulo7_testes/` | 26, 30, 33, 37 |
| 8. Projeto Prático Aplicado | `modulo8_projeto/` | 28, 30, 34, 36, 37 |

### Módulo 8: o projeto de referência (Guia 20)

`src/modulo8_projeto/` traz um sistema completo de **biblioteca** (terminal, persistência em `.txt`), usado como exemplo de como estruturar o projeto final. Ele **não** é um dos três modelos que a aluna pode escolher (Banco, Estoque e Caixa): serve de referência de organização, de diagrama, de testes e de roteiro de demonstração.

```
modulo8_projeto/
├── biblioteca/
│   ├── dominio/          ItemDoAcervo (abstrata), Livro, Revista, Dvd, Emprestavel (interface), Leitor, Emprestimo, Biblioteca (coleções), exceções
│   ├── persistencia/     RepositorioDaBiblioteca, FormatoDeLinha (só ele conhece o formato), ArquivoInvalidoException
│   └── menu/             Menu: lê, chama o domínio e imprime (relógio e fluxos recebidos prontos)
├── testes/               BibliotecaTest, RepositorioDaBibliotecaTest, MenuTest (34 testes)
├── revisao/              EmprestimoRascunho: a primeira versão, com os defeitos achados no code review
├── exercicios/           PedidoSuspeito e PedidoRevisado (resolvido 2), LimiteDoAnoTest (fixação 4)
├── app/                  AppBiblioteca (o programa), AppDemonstracaoBiblioteca (roteiro reproduzível), AppFixacao20, AppResolvidos20
└── erros/                não compilam (ou falham) de propósito: ErroItemSemImplementar, ErroNewDeClasseAbstrata, ErroExcecaoNaoTratada, ErroRascunhoIndiceFora
```

Para usar o programa de verdade (os dados ficam em `dados/biblioteca/`, ignorada pelo Git), com as classes já compiladas em `out/`:

```
java -cp out src/modulo8_projeto/app/AppBiblioteca.java
java -cp out src/modulo8_projeto/app/AppDemonstracaoBiblioteca.java
```

## Objetivo Final

A disciplina culminará na construção de um projeto prático estruturado 100% em Java. O sistema exigirá a aplicação rigorosa de classes abstratas, interfaces, tratamento de exceções e persistência de dados em arquivos de texto, garantindo a consolidação arquitetural da Orientação a Objetos sem a abstração de frameworks externos.

## Referências Bibliográficas Base

O conteúdo teórico e as decisões de design de software deste curso baseiam-se na ementa acadêmica tradicional de Linguagem de Programação II:

* DEITEL, H. M.; DEITEL, P. J. *Java: como programar*. 8. ed. São Paulo: Pearson Prentice Hall, 2010.
* ECKEL, B., *Thinking in Java*, 4th ed. Prentice Hall, 2006.
