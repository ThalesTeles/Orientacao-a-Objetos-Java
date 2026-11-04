
### Ementa - Orientação a Objetos com Java

#### Módulo 1: Fundamentos da JVM e Gerenciamento de Memória (Concluído — Aulas 2, 3, 5, 11, 13)

Código: `src/modulo1_fundamentos/`

* Diferença conceitual entre interpretação (estilo Python) e o modelo híbrido do Java (Compilador `javac` gerando Bytecode `.class` para a JVM).
* Sintaxe básica, controle de fluxo e tipagem estática.
* Tipos Primitivos vs. Tipos de Referência (ponteiros na memória Heap vs. alocação na Stack).
* Declaração e manipulação estática de Arrays.

#### Módulo 2: Modelagem de Estado e Encapsulamento (Concluído — Aulas 5, 7, 8, 9, 11, 13)

Código: `src/modulo2_encapsulamento/` (`classes_e_objetos/`, `pilares/`, `construtores/`, `encapsulamento/`, `personagem/`, `exercicios/`, `app/`)

* Os quatro pilares (abstração, encapsulamento, herança e polimorfismo) apresentados como mapa do curso (Guia 4).
* Classes (como moldes estruturais) e Objetos (como instâncias alocadas).
* Construtores (padrão, com parâmetros e sobrecarregados), encadeamento com `this(...)`, sobrecarga de métodos e a mecânica de inicialização de estado: valor padrão, inicializadores, blocos e construtor (Guia 5).
* Uso do ponteiro `this` para autorreferência e resolução de sombreamento (*shadowing*).
* Encapsulamento: Modificadores `public` e `private`, proteção da integridade dos dados, e implementação de *getters* e *setters*. Validação nos setters e invariantes de classe, `this` e sombreamento, imutabilidade simples (`final`) e cópia defensiva (Guia 6).

#### Módulo 3: Estrutura, Relacionamentos e Modularidade (Concluído — Aulas 8, 9, 13, 14)

Código: `src/modulo3_relacionamentos/` (`herbario/`, `visibilidade/`, `exercicios/`, `app/` no Guia 7; `agregacao/`, `composicao/`, `aninhadas/` e `exercicios/` no Guia 8)

* Organização física do projeto (Packages) e resolução de dependências por meio de `import`.
* Modificador `protected` e o controle de visibilidade entre diferentes pacotes.
* Acesso de pacote, nome qualificado, `import` (tipo simples, sob demanda, `java.base` implícito em arquivo compacto), classpath, `javac -d`, `java -cp` e JAR; regra do tipo da referência no `protected` e construtor `protected` (Guia 7).
* Relacionamentos entre instâncias: Agregação e Composição (análise da Relação "todo-parte").
* Classes Aninhadas (Inner Classes) e as regras de visibilidade e declaração por arquivo `.java`.
* Relação tem-um (referência, `null`, compartilhamento), agregação × composição (ciclo de vida da parte, disciplina de código), classes internas e aninhadas `static`, `Experimento.this` e `outer.new Inner()`, classe auxiliar no mesmo arquivo; apêndice de Git e GitHub (Guia 8).

#### Módulo 4: Herança, Comportamento e Polimorfismo (Concluído — Aulas 16, 18–22)

Código: `src/modulo4_heranca_polimorfismo/` (`heranca/`, `estatico/` e `app/`; o Guia 9 cobre a Aula 16: `extends`, `super(...)`, ordem de construção, o que se herda, hierarquia e `Object`; diagrama em `docs/uml/modulo4_heranca`; o Guia 10 cobre as Aulas 18 a 20, em `polimorfismo/`: sobrescrita e `@Override`, tipo estático × dinâmico, despacho dinâmico, `upcast`/`downcast` e `instanceof`; diagrama em `docs/uml/modulo4_polimorfismo`; o Guia 11 cobre as Aulas 21 e 22, em `estatico/`: membros de classe × de instância, contador `static`, métodos `static` e ausência de `this`, constantes `static final` (e a cópia da constante nas classes clientes), `final` em variável, atributo, método e classe, e a inicialização da classe, com blocos `static`)

* Hierarquia genérica versus especializada (relação "É-UM") utilizando `ContaBancaria` e `ContaEspecial`.
* O modificador `static`: Diferenciação entre o contexto da Classe e o contexto da Instância.
* Polimorfismo e a prática da Sobrescrita de métodos (anotação `@Override` e a adaptação do método `sacar`).
* A função `super()` e o reaproveitamento da lógica da superclasse.
* O modificador `final` e os blocos de inicialização `static` (complemento ao `static`, fora da ementa original; número da conta gerado por contador `static`).

#### Módulo 5: Contratos e Abstração (Em andamento — classes abstratas nas Aulas 22–23; interfaces nas Aulas 25–26)

Código: `src/modulo5_abstracao/`

* Classes Abstratas: Modelagem de restrições de instanciação para conceitos genéricos (`ContaBancaria` abstrata) e métodos abstratos como contrato obrigatório para as filhas (`Animal.emitirSom()`). Contrato parcial (`ContaTarifada`: método concreto que usa um abstrato), regras do compilador para `abstract`, construtores e ordem de inicialização em classes abstratas e a armadilha do método abstrato chamado no construtor (Guia 12).
* Interfaces: Definição de contratos de comportamento (transição do *duck typing* do Python para a rigidez do Java): `interface` e `implements`, interface como tipo, constantes de interface, implementação de várias interfaces e a diferença entre interface e herança (`Tributavel` implementada por `ContaCorrente` e por `SeguroDeVida`).
* Classe abstrata × interface: critério de escolha (relação "é-um" com estado compartilhado × capacidade "pode-fazer"), métodos `default` e uma interface do próprio JDK (`Comparable<ContaBancaria>`).

#### Módulo 6: Ecossistema de Dados, Segurança e Persistência (Em andamento — Aulas 27 e 35 nos Guias 15 e 16; Aulas 29 e 30 no Guia 17; Aulas 31 e 32 no Guia 18)

Código: `src/modulo6_dados_excecoes_io/` (`persistencia/{conta,exercicios}/`: o Guia 18 cobre as Aulas 31 e 32, com `Path` e `Files`, codificação UTF-8, escrita com `BufferedWriter` e opções de abertura, formato de registros (`TIPO;campos`), leitura com `BufferedReader.readLine()`, `split` e conversões, exceções de arquivo (`IOException`, `NoSuchFileException`), reconstrução de `ContaCorrente`/`ContaEspecial` em `List<ContaBancaria>`, linha inválida com causa encadeada, arquivo inexistente na primeira execução e gravação tudo ou nada; `excecoes/{pilha,conta,recursos,exercicios}/`: o Guia 17 cobre as Aulas 29 e 30, com a hierarquia `Throwable`/`Error`/`Exception`/`RuntimeException`, exceções verificadas × não verificadas, `try`/`catch`/`finally`, multi-catch, *try-with-resources*, `throw`/`throws`, propagação, exceções personalizadas e encadeadas e boas práticas; `colecoes/estoque/`, `colecoes/banco/`, `colecoes/hash/`, `colecoes/exercicios/` e `app/`; o Guia 16 cobre a Aula 35: `Map` (`HashMap`, `LinkedHashMap`, `TreeMap`), `Set` (`HashSet`, `TreeSet`), `equals`/`hashCode` e tabela de hash, percurso, ordem, comparação com estruturas de busca e escolha da coleção (associação qualificada em UML); o Guia 15 cobre a Aula 27: limite dos arrays, `List`/`ArrayList`, genéricos no nível de uso, wrappers, declarar pela interface, `for-each`, remoção dentro de laço e `Collections.sort` com `Comparable`)

* Java Collections Framework: Substituição de Arrays nativos por estruturas dinâmicas como `List`, `Set` e `Map`.
* Tratamento de Exceções: Hierarquia de erros, blocos `try/catch/finally` e propagação com `throws`.
* Persistência de Dados e I/O: Leitura e escrita de arquivos de texto puro (`.txt`) e gerenciamento de recursos.

#### Módulo 7: Engenharia e Qualidade de Software (Em andamento — UML incorporada aos Módulos 4–6; Aulas 33 e 37 no Guia 19)

Código: `src/modulo7_testes/` (`conta/`, `colecoes/`, `persistencia/`, `ciclo/`, `recursos/`, `apoio/`, `mini/`, `exercicios/`, `app/`: o Guia 19 cobre as Aulas 33 e 37, com `@Test`, o padrão preparar–executar–verificar, as asserções (`assertEquals` com tolerância, `assertThrows`, `assertAll`), o ciclo de vida (`@BeforeEach`, `@AfterEach`, `@BeforeAll`, `@AfterAll`, uma instância por teste), testes parametrizados, `@Nested`, `@TempDir`, testes do domínio bancário, das coleções e da persistência, testes frágeis e mutantes, e como rodar sem IDE com o *Console Launcher* e, opcionalmente, com o Maven (`pom-junit.xml`))

* Noções de UML: Diagramação estrutural básica, introduzida gradualmente a cada conceito novo e consolidada na modelagem do projeto.
* Testes de Unidade: JUnit 5 habilitado pelo suporte nativo do VS Code (sem ferramenta de build) e validação automatizada do comportamento das classes.
* *(Opcional)* Gerenciamento de Dependências: demonstração do Maven e do `pom.xml`, sem exigência prática.

#### Módulo 8: Projeto Prático Aplicado (Apresentado na Aula 28; desenvolvido em paralelo aos Módulos 6–7; Aulas 28, 30, 34 e 36)

* Apresentação dos Requisitos: Escolha de um dos 3 modelos de projeto (sistemas baseados em terminal/CLI com persistência em TXT): **Banco** (contas, a hierarquia do curso), **Estoque** (produtos e movimentações, como no `gerenciamento-estoque`) ou **Caixa** (produtos, vendas e formas de pagamento). Os três modelos não são obrigatórios: a aluna pode propor outro tema, e o escopo é combinado com o professor.
* Modelagem Arquitetural: Desenho de classes em UML e definição dos testes para o projeto.
* Desenvolvimento Iterativo: cada módulo termina com uma tarefa extra-classe aplicando o conteúdo ao projeto.
* Revisão de Código e Mostra Pedagógica Final.

Código: `src/modulo8_projeto/` (`biblioteca/` com `dominio/`, `persistencia/` e `menu/`; `testes/`, `revisao/`, `exercicios/`, `app/`: o Guia 20 cobre as Aulas 28, 30, 34 e 36 com um projeto de referência, a Biblioteca, que mostra o caminho do escopo e dos requisitos ao diagrama de classes, à estrutura em pacotes, à integração, ao *code review* e ao roteiro da demonstração)

O cronograma com as datas está em [Cronograma de Aulas](CRONOGRAMA-AULAS.md) e o conteúdo de cada encontro, em [Plano de Aula](PLANO-DE-AULA.md).

### Referências

**Materiais e Notas de Aula:**
* TELES, Thales H. S. Notas de Aula da disciplina de Linguagem de Programação II (Prof. Kláudio Medeiros). Universidade Estadual da Paraíba (UEPB).

**Bibliografia Base:**
* DEITEL, H. M.; DEITEL, P. J. *Java: como programar*. 8. ed. São Paulo: Pearson Prentice Hall, 2010.
* ECKEL, B., *Thinking in Java*, 4th ed. Prentice Hall, 2006.

**Bibliografia Complementar:**
* HORSTMANN, Cay. *Big Java*. 3. ed. Hoboken: John Wiley & Sons, 2008. (Indicado na ementa da UEPB, destaca-se por ser extremamente didático, com muitos exemplos práticos que conectam a lógica da programação a cenários do mundo real).
