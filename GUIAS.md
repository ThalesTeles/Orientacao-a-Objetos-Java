# Código de cada guia

Tudo que está em `src/` é código **dos guias** (exemplos, programas, exercícios e erros de propósito). O código que escrevemos **ao vivo nas aulas** fica em [`aulas/`](aulas/README.md).

No VS Code, `Ctrl+P` e o nome da classe abrem o arquivo; quando o mesmo nome existe em vários guias, confira a tabela [Nomes repetidos](#nomes-repetidos).

| Guia | Tema | Módulo | Pastas em `src/` | Arquivos |
|-----:|------|:------:|------------------|---------:|
| [1](#guia-1) | JVM, compilação, sintaxe, tipos, operadores e fluxo (sem classes) | 1 | `operadores/`, `repeticao/`, `tipos/`, … | 31 |
| [2](#guia-2) | Arrays, métodos e escopo (sem classes) | 1 | `arrays/`, `erros/`, `metodos/`, … | 21 |
| [3](#guia-3) | Tipos primitivos × referência, Stack × Heap e `null` | 1 | `exercicios/`, `referencias/`, `strings/`, … | 15 |
| [4](#guia-4) | Classes e objetos; os quatro pilares | 2 | `app/`, `exercicios/`, `pilares/`, … | 21 |
| [5](#guia-5) | Construtores e sobrecarga | 2 | `app/`, `construtores/`, `exercicios/` | 28 |
| [6](#guia-6) | Encapsulamento: acesso, getters e setters, `this`, shadowing | 2 | `app/`, `encapsulamento/`, `exercicios/` | 33 |
| [7](#guia-7) | Pacotes, `import` e `protected` | 3 | `app/`, `herbario/`, `visibilidade/`, … | 43 |
| [8](#guia-8) | Agregação, composição e classes aninhadas (Git como apêndice) | 3 | `aninhadas/`, `app/`, `exercicios/`, … | 34 |
| [9](#guia-9) | Herança e `super` | 4 | `modulo2_encapsulamento/pilares/`, `app/`, `heranca/`, … | 58 |
| [10](#guia-10) | Sobrescrita, polimorfismo e despacho dinâmico | 4 | `app/`, `polimorfismo/` | 54 |
| [11](#guia-11) | `static` e `final` | 4 | `app/`, `estatico/` | 52 |
| [12](#guia-12) | Classes e métodos abstratos | 5 | `abstrata/`, `animal/`, `app/`, … | 61 |
| [13](#guia-13) | Interfaces | 5 | `app/`, `conta/`, `fiscal/`, … | 17 |
| [14](#guia-14) | Classe abstrata × interface e UML | 5/7 | `app/`, `exercicios/` | 22 |
| [15](#guia-15) | Collections I: `List`, `ArrayList` e genéricos | 6 | `app/`, `colecoes/`, `excecoes/` | 33 |
| [16](#guia-16) | Collections II: `Map` e `Set` | 6 | `app/`, `colecoes/`, `modulo7_testes/colecoes/` | 28 |
| [17](#guia-17) | Exceções | 6 | `app/`, `excecoes/`, `persistencia/`, … | 48 |
| [18](#guia-18) | Persistência em `.txt` | 6 | `app/`, `persistencia/` | 35 |
| [19](#guia-19) | Testes de unidade com JUnit 5 | 7 | `conta/`, `erros/`, `exercicios/`, … | 33 |
| [20](#guia-20) | Projeto prático: requisitos, UML, integração e demonstração | 8 | `app/`, `biblioteca/`, `erros/`, … | 30 |

<a id="guia-1"></a>
## Guia 1: JVM, compilação, sintaxe, tipos, operadores e fluxo (sem classes)

**Programas (têm `main`, é só rodar)**

- [`Ficha`](src/modulo1_fundamentos/app/Ficha.java) em `modulo1_fundamentos/app/`
- [`IfElseIf`](src/modulo1_fundamentos/decisao/IfElseIf.java) em `modulo1_fundamentos/decisao/`
- [`SwitchClassico`](src/modulo1_fundamentos/decisao/SwitchClassico.java) em `modulo1_fundamentos/decisao/`
- [`SwitchModerno`](src/modulo1_fundamentos/decisao/SwitchModerno.java) em `modulo1_fundamentos/decisao/`
- [`PrimeiroPrograma`](src/modulo1_fundamentos/entrada_saida/PrimeiroPrograma.java) em `modulo1_fundamentos/entrada_saida/`
- [`Printf`](src/modulo1_fundamentos/entrada_saida/Printf.java) em `modulo1_fundamentos/entrada_saida/`
- [`ScannerNextLine`](src/modulo1_fundamentos/entrada_saida/ScannerNextLine.java) em `modulo1_fundamentos/entrada_saida/`
- [`CompilarEInterpretar`](src/modulo1_fundamentos/jvm/CompilarEInterpretar.java) em `modulo1_fundamentos/jvm/`
- [`AtribuicaoComposta`](src/modulo1_fundamentos/operadores/AtribuicaoComposta.java) em `modulo1_fundamentos/operadores/`
- [`ComparacaoELogicos`](src/modulo1_fundamentos/operadores/ComparacaoELogicos.java) em `modulo1_fundamentos/operadores/`
- [`ConcatenacaoEPrecedencia`](src/modulo1_fundamentos/operadores/ConcatenacaoEPrecedencia.java) em `modulo1_fundamentos/operadores/`
- [`IncrementoEDecremento`](src/modulo1_fundamentos/operadores/IncrementoEDecremento.java) em `modulo1_fundamentos/operadores/`
- [`Ternario`](src/modulo1_fundamentos/operadores/Ternario.java) em `modulo1_fundamentos/operadores/`
- [`BreakEContinue`](src/modulo1_fundamentos/repeticao/BreakEContinue.java) em `modulo1_fundamentos/repeticao/`
- [`ForContado`](src/modulo1_fundamentos/repeticao/ForContado.java) em `modulo1_fundamentos/repeticao/`
- [`ForEach`](src/modulo1_fundamentos/repeticao/ForEach.java) em `modulo1_fundamentos/repeticao/`
- [`WhileEDoWhile`](src/modulo1_fundamentos/repeticao/WhileEDoWhile.java) em `modulo1_fundamentos/repeticao/`
- [`CaracteresEBoolean`](src/modulo1_fundamentos/tipos/CaracteresEBoolean.java) em `modulo1_fundamentos/tipos/`
- [`ConversaoDeTipos`](src/modulo1_fundamentos/tipos/ConversaoDeTipos.java) em `modulo1_fundamentos/tipos/`
- [`DivisaoInteira`](src/modulo1_fundamentos/tipos/DivisaoInteira.java) em `modulo1_fundamentos/tipos/`
- [`EstouroDeInteiros`](src/modulo1_fundamentos/tipos/EstouroDeInteiros.java) em `modulo1_fundamentos/tipos/`
- [`Literais`](src/modulo1_fundamentos/tipos/Literais.java) em `modulo1_fundamentos/tipos/`
- [`PontoFlutuante`](src/modulo1_fundamentos/tipos/PontoFlutuante.java) em `modulo1_fundamentos/tipos/`
- [`RepresentacaoDeCaracteres`](src/modulo1_fundamentos/tipos/RepresentacaoDeCaracteres.java) em `modulo1_fundamentos/tipos/`
- [`TiposPrimitivos`](src/modulo1_fundamentos/tipos/TiposPrimitivos.java) em `modulo1_fundamentos/tipos/`
- [`VarEConstantes`](src/modulo1_fundamentos/tipos/VarEConstantes.java) em `modulo1_fundamentos/tipos/`

**Exercícios (resolvidos, fixação e extras)**

- [`MediaDeDuasNotas`](src/modulo1_fundamentos/exercicios/MediaDeDuasNotas.java) em `modulo1_fundamentos/exercicios/`
- [`SegundosEmHoras`](src/modulo1_fundamentos/exercicios/SegundosEmHoras.java) em `modulo1_fundamentos/exercicios/`
- [`SomaDosImpares`](src/modulo1_fundamentos/exercicios/SomaDosImpares.java) em `modulo1_fundamentos/exercicios/`

<details><summary><b>Erros de propósito (não compilam; ficam fora da compilação)</b> (2)</summary>

- [`TipagemEstatica`](src/modulo1_fundamentos/erros/TipagemEstatica.java) em `modulo1_fundamentos/erros/`: ERRO INTENCIONAL: este arquivo NÃO compila. Exemplo do Guia 1 (Fundamentos de Java 1 (JVM, tipos, operadores, decisão e repetição)), mostrado para...
- [`VariaveisSemValor`](src/modulo1_fundamentos/erros/VariaveisSemValor.java) em `modulo1_fundamentos/erros/`: ERRO INTENCIONAL: este arquivo NÃO compila. Exemplo do Guia 1 (Fundamentos de Java 1 (JVM, tipos, operadores, decisão e repetição)), mostrado para...

</details>

<a id="guia-2"></a>
## Guia 2: Arrays, métodos e escopo (sem classes)

**Programas (têm `main`, é só rodar)**

- [`Boletim`](src/modulo1_fundamentos/app/Boletim.java) em `modulo1_fundamentos/app/`
- [`ClasseArrays`](src/modulo1_fundamentos/arrays/ClasseArrays.java) em `modulo1_fundamentos/arrays/`
- [`CopiaDeArrays`](src/modulo1_fundamentos/arrays/CopiaDeArrays.java) em `modulo1_fundamentos/arrays/`
- [`CriacaoDeArrays`](src/modulo1_fundamentos/arrays/CriacaoDeArrays.java) em `modulo1_fundamentos/arrays/`
- [`IndicesInvalidos`](src/modulo1_fundamentos/arrays/IndicesInvalidos.java) em `modulo1_fundamentos/arrays/`
- [`Matrizes`](src/modulo1_fundamentos/arrays/Matrizes.java) em `modulo1_fundamentos/arrays/`
- [`PercorrerArray`](src/modulo1_fundamentos/arrays/PercorrerArray.java) em `modulo1_fundamentos/arrays/`
- [`ValoresIniciais`](src/modulo1_fundamentos/arrays/ValoresIniciais.java) em `modulo1_fundamentos/arrays/`
- [`DeclaracaoEChamada`](src/modulo1_fundamentos/metodos/DeclaracaoEChamada.java) em `modulo1_fundamentos/metodos/`
- [`PassagemPorValor`](src/modulo1_fundamentos/metodos/PassagemPorValor.java) em `modulo1_fundamentos/metodos/`
- [`Recursao`](src/modulo1_fundamentos/metodos/Recursao.java) em `modulo1_fundamentos/metodos/`
- [`Sobrecarga`](src/modulo1_fundamentos/metodos/Sobrecarga.java) em `modulo1_fundamentos/metodos/`
- [`Varargs`](src/modulo1_fundamentos/metodos/Varargs.java) em `modulo1_fundamentos/metodos/`

**Exercícios (resolvidos, fixação e extras)**

- [`InverterArray`](src/modulo1_fundamentos/exercicios/InverterArray.java) em `modulo1_fundamentos/exercicios/`
- [`RotacionarArray`](src/modulo1_fundamentos/exercicios/RotacionarArray.java) em `modulo1_fundamentos/exercicios/`
- [`TrocaPorPosicao`](src/modulo1_fundamentos/exercicios/TrocaPorPosicao.java) em `modulo1_fundamentos/exercicios/`
- [`TrocaQueNaoTroca`](src/modulo1_fundamentos/exercicios/TrocaQueNaoTroca.java) em `modulo1_fundamentos/exercicios/`

<details><summary><b>Erros de propósito (não compilam; ficam fora da compilação)</b> (4)</summary>

- [`EscopoDeVariavelDeLaco`](src/modulo1_fundamentos/erros/EscopoDeVariavelDeLaco.java) em `modulo1_fundamentos/erros/`: ERRO INTENCIONAL: este arquivo NÃO compila. Exemplo do Guia 2 (Fundamentos de Java 2 (arrays, métodos e escopo)), mostrado para ver a mensagem do...
- [`EscopoDoFor`](src/modulo1_fundamentos/erros/EscopoDoFor.java) em `modulo1_fundamentos/erros/`: ERRO INTENCIONAL: este arquivo NÃO compila. Exemplo do Guia 2 (Fundamentos de Java 2 (arrays, métodos e escopo)), mostrado para ver a mensagem do...
- [`EscopoDoMetodo`](src/modulo1_fundamentos/erros/EscopoDoMetodo.java) em `modulo1_fundamentos/erros/`: ERRO INTENCIONAL: este arquivo NÃO compila. Exemplo do Guia 2 (Fundamentos de Java 2 (arrays, métodos e escopo)), mostrado para ver a mensagem do...
- [`EscopoRedeclaracao`](src/modulo1_fundamentos/erros/EscopoRedeclaracao.java) em `modulo1_fundamentos/erros/`: ERRO INTENCIONAL: este arquivo NÃO compila. Exemplo do Guia 2 (Fundamentos de Java 2 (arrays, métodos e escopo)), mostrado para ver a mensagem do...

</details>

<a id="guia-3"></a>
## Guia 3: Tipos primitivos × referência, Stack × Heap e `null`

**Programas (têm `main`, é só rodar)**

- [`Lista`](src/modulo1_fundamentos/app/Lista.java) em `modulo1_fundamentos/app/`
- [`AutoboxingEConversoes`](src/modulo1_fundamentos/empacotamento/AutoboxingEConversoes.java) em `modulo1_fundamentos/empacotamento/`
- [`CacheDeInteger`](src/modulo1_fundamentos/empacotamento/CacheDeInteger.java) em `modulo1_fundamentos/empacotamento/`
- [`ColetorDeLixo`](src/modulo1_fundamentos/referencias/ColetorDeLixo.java) em `modulo1_fundamentos/referencias/`
- [`CopiarCompararPassar`](src/modulo1_fundamentos/referencias/CopiarCompararPassar.java) em `modulo1_fundamentos/referencias/`
- [`NullENullPointerException`](src/modulo1_fundamentos/referencias/NullENullPointerException.java) em `modulo1_fundamentos/referencias/`
- [`ComparacaoEEquals`](src/modulo1_fundamentos/strings/ComparacaoEEquals.java) em `modulo1_fundamentos/strings/`
- [`CustoDaConcatenacao`](src/modulo1_fundamentos/strings/CustoDaConcatenacao.java) em `modulo1_fundamentos/strings/`
- [`Imutabilidade`](src/modulo1_fundamentos/strings/Imutabilidade.java) em `modulo1_fundamentos/strings/`
- [`MetodosDeString`](src/modulo1_fundamentos/strings/MetodosDeString.java) em `modulo1_fundamentos/strings/`
- [`UsoDoStringBuilder`](src/modulo1_fundamentos/strings/UsoDoStringBuilder.java) em `modulo1_fundamentos/strings/`

**Exercícios (resolvidos, fixação e extras)**

- [`ComparacaoDeTexto`](src/modulo1_fundamentos/exercicios/ComparacaoDeTexto.java) em `modulo1_fundamentos/exercicios/`
- [`FaixaDoCacheDeInteger`](src/modulo1_fundamentos/exercicios/FaixaDoCacheDeInteger.java) em `modulo1_fundamentos/exercicios/`
- [`Palindromo`](src/modulo1_fundamentos/exercicios/Palindromo.java) em `modulo1_fundamentos/exercicios/`

<details><summary><b>Erros de propósito (não compilam; ficam fora da compilação)</b> (1)</summary>

- [`FinalEReferencia`](src/modulo1_fundamentos/erros/FinalEReferencia.java) em `modulo1_fundamentos/erros/`: ERRO INTENCIONAL: este arquivo NÃO compila. Exemplo do Guia 3 (Fundamentos de Java 3 (tipos primitivos e de referência, Strings e null)), mostrado...

</details>

<a id="guia-4"></a>
## Guia 4: Classes e objetos; os quatro pilares

**Programas (têm `main`, é só rodar)**

- [`AppSemClasses`](src/modulo2_encapsulamento/app/AppSemClasses.java) em `modulo2_encapsulamento/app/`: etapa 1: o que fazíamos antes das classes (arrays paralelos).
- [`AppPlanta`](src/modulo2_encapsulamento/app/AppPlanta.java) em `modulo2_encapsulamento/app/`: etapas 2 e 3: classe × objeto, atributos e métodos.
- [`AppPilares`](src/modulo2_encapsulamento/app/AppPilares.java) em `modulo2_encapsulamento/app/`: etapa 4: os quatro pilares como mapa (cada um é aprofundado em um guia próprio).
- [`AppSemProtecao`](src/modulo2_encapsulamento/app/AppSemProtecao.java) em `modulo2_encapsulamento/app/`: etapa 4: sem encapsulamento, qualquer código escreve um valor sem sentido no atributo.

**Classes usadas pelos programas**

- [`Planta`](src/modulo2_encapsulamento/classes_e_objetos/Planta.java) em `modulo2_encapsulamento/classes_e_objetos/`
- [`Flor`](src/modulo2_encapsulamento/pilares/Flor.java) em `modulo2_encapsulamento/pilares/`
- [`Planta`](src/modulo2_encapsulamento/pilares/Planta.java) em `modulo2_encapsulamento/pilares/`

**Exercícios (resolvidos, fixação e extras)**

- [`AppAmostra`](src/modulo2_encapsulamento/app/AppAmostra.java) em `modulo2_encapsulamento/app/`: exercício resolvido 1: modelar uma amostra de laboratório.
- [`AppAlias`](src/modulo2_encapsulamento/app/AppAlias.java) em `modulo2_encapsulamento/app/`: exercício resolvido 2: duas variáveis, um objeto; cópia de atributos, outro objeto.
- [`AppCanteiro`](src/modulo2_encapsulamento/app/AppCanteiro.java) em `modulo2_encapsulamento/app/`: exercício resolvido 3: um array de referências começa com null; cada posição precisa de um new.
- [`AppFixacao`](src/modulo2_encapsulamento/app/AppFixacao.java) em `modulo2_encapsulamento/app/`: exercícios de fixação 2, 4, 7 e 8 (as respostas estão no Apêndice B do guia).
- [`AppExtras`](src/modulo2_encapsulamento/app/AppExtras.java) em `modulo2_encapsulamento/app/`: extra: um canteiro guarda plantas.
- [`Canteiro`](src/modulo2_encapsulamento/exercicios/Canteiro.java) em `modulo2_encapsulamento/exercicios/`: Extra do Guia 4: um objeto cujo atributo guarda referências a outros objetos (tema do Guia 8).
- [`Amostra`](src/modulo2_encapsulamento/exercicios/Amostra.java) em `modulo2_encapsulamento/exercicios/`
- [`Ponto`](src/modulo2_encapsulamento/exercicios/Ponto.java) em `modulo2_encapsulamento/exercicios/`

<details><summary><b>Erros de propósito (não compilam; ficam fora da compilação)</b> (6)</summary>

- [`ErrosDoExercicio3`](src/modulo2_encapsulamento/app/erros/ErrosDoExercicio3.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 4): exercício de fixação 3; cada linha marcada com ERRO não compila.
- [`ErroAtributoPrivado`](src/modulo2_encapsulamento/app/erros/ErroAtributoPrivado.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 4): atributo private não é acessível fora da classe.
- [`ErroMetodoDaClasse`](src/modulo2_encapsulamento/app/erros/ErroMetodoDaClasse.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 4): método de instância chamado pelo nome da classe.
- [`ErroNullPointer`](src/modulo2_encapsulamento/app/erros/ErroNullPointer.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 4): compila, mas falha na execução (posições do array começam com null).
- [`ErroSemNew`](src/modulo2_encapsulamento/app/erros/ErroSemNew.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 4): variável declarada, objeto nunca criado.
- [`ErroTipoDoAtributo`](src/modulo2_encapsulamento/app/erros/ErroTipoDoAtributo.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 4): o tipo declarado do atributo é respeitado.

</details>

**Classes de outros guias que este guia também usa**

- [`Arvore`](src/modulo2_encapsulamento/pilares/Arvore.java) (Guia 9) em `modulo2_encapsulamento/pilares/`: herança: Arvore é uma Planta e acrescenta o que é só dela (Guia 9)

<a id="guia-5"></a>
## Guia 5: Construtores e sobrecarga

**Programas (têm `main`, é só rodar)**

- [`AppConstrutorPadrao`](src/modulo2_encapsulamento/app/AppConstrutorPadrao.java) em `modulo2_encapsulamento/app/`: etapa 1: a Planta do Guia 4 não declara construtor; o compilador fornece o construtor padrão.
- [`AppConstrutores`](src/modulo2_encapsulamento/app/AppConstrutores.java) em `modulo2_encapsulamento/app/`: etapas 2 e 3: construtor com parâmetros, sobrecarga de construtores e encadeamento com this(...).
- [`AppSobrecarga`](src/modulo2_encapsulamento/app/AppSobrecarga.java) em `modulo2_encapsulamento/app/`: etapa 4: sobrecarga de métodos e escolha, pelo compilador, da versão a executar.
- [`AppInicializacao`](src/modulo2_encapsulamento/app/AppInicializacao.java) em `modulo2_encapsulamento/app/`: etapa 5: valores padrão, inicializadores, blocos e a ordem em que tudo acontece.

**Classes usadas pelos programas**

- [`Estufa`](src/modulo2_encapsulamento/construtores/Estufa.java) em `modulo2_encapsulamento/construtores/`
- [`Lote`](src/modulo2_encapsulamento/construtores/Lote.java) em `modulo2_encapsulamento/construtores/`: Mostra a ordem de inicialização: valores padrão, inicializadores e blocos (na ordem do texto), corpo do construtor.
- [`Muda`](src/modulo2_encapsulamento/construtores/Muda.java) em `modulo2_encapsulamento/construtores/`: ARMADILHA (Guia 5): compila sem erro e sem aviso, mas Muda() com tipo de retorno NÃO é construtor.
- [`Planta`](src/modulo2_encapsulamento/construtores/Planta.java) em `modulo2_encapsulamento/construtores/`

**Exercícios (resolvidos, fixação e extras)**

- [`AppSolucao`](src/modulo2_encapsulamento/app/AppSolucao.java) em `modulo2_encapsulamento/app/`: resolvido 1: dois construtores encadeados para a classe Solucao.
- [`AppLote`](src/modulo2_encapsulamento/app/AppLote.java) em `modulo2_encapsulamento/app/`: resolvido 2: a ordem de execução com construtores encadeados.
- [`AppFalsoConstrutor`](src/modulo2_encapsulamento/app/AppFalsoConstrutor.java) em `modulo2_encapsulamento/app/`: resolvido 3: Muda() com tipo de retorno é um método comum, e não um construtor.
- [`ClassesDoExercicio1`](src/modulo2_encapsulamento/exercicios/ClassesDoExercicio1.java) em `modulo2_encapsulamento/exercicios/`: fixação 1: quais classes têm construtor padrão? (classes de apoio, sem uso em programas)
- [`AppFixacaoConstrutores`](src/modulo2_encapsulamento/app/AppFixacaoConstrutores.java) em `modulo2_encapsulamento/app/`: exercícios de fixação 2, 4 e 7 (as respostas estão no Apêndice B do guia).
- [`AppExtrasConstrutores`](src/modulo2_encapsulamento/app/AppExtrasConstrutores.java) em `modulo2_encapsulamento/app/`: extra: construtor de cópia × duas variáveis para o mesmo objeto.
- [`Semente`](src/modulo2_encapsulamento/exercicios/Semente.java) em `modulo2_encapsulamento/exercicios/`: Extra do Guia 5: construtor de cópia.
- [`Intervalo`](src/modulo2_encapsulamento/exercicios/Intervalo.java) em `modulo2_encapsulamento/exercicios/`: Intervalo fechado [inicio, fim] da reta real.
- [`Solucao`](src/modulo2_encapsulamento/exercicios/Solucao.java) em `modulo2_encapsulamento/exercicios/`

<details><summary><b>Erros de propósito (não compilam; ficam fora da compilação)</b> (11)</summary>

- [`ErroAssinaturaRepetida`](src/modulo2_encapsulamento/app/erros/ErroAssinaturaRepetida.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 5, resolvido 1): dois construtores com a mesma assinatura (String, double, double).
- [`ErrosDeConstrutores`](src/modulo2_encapsulamento/app/erros/ErrosDeConstrutores.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 5, fixação 3): somente as linhas 1, 2 e 6 compilam.
- [`ParesDeMetodos`](src/modulo2_encapsulamento/app/erros/ParesDeMetodos.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 5, fixação 6): só as classes ParA e ParB não compilam.
- [`ErroArrayNulo`](src/modulo2_encapsulamento/app/erros/ErroArrayNulo.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 5, fixação 7): compila, mas o atributo leituras nunca recebe um array.
- [`ErroNullAmbiguo`](src/modulo2_encapsulamento/app/erros/ErroNullAmbiguo.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 5, extra): null serve tanto para String quanto para Semente.
- [`ErroChamadaAmbigua`](src/modulo2_encapsulamento/app/erros/ErroChamadaAmbigua.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 5): nenhuma das duas versões é mais específica que a outra.
- [`ErroChamadaCircular`](src/modulo2_encapsulamento/app/erros/ErroChamadaCircular.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 5): dois construtores que chamam um ao outro.
- [`ErroSemConstrutorPadrao`](src/modulo2_encapsulamento/app/erros/ErroSemConstrutorPadrao.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 5): Estufa declara construtores com parâmetros, e por isso o compilador não cria o padrão.
- [`ErroSemThis`](src/modulo2_encapsulamento/app/erros/ErroSemThis.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 5): compila, mas sem this o parâmetro "sombreia" o atributo e o atributo nunca é atribuído.
- [`ErroSobrecargaPeloRetorno`](src/modulo2_encapsulamento/app/erros/ErroSobrecargaPeloRetorno.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 5): o tipo de retorno não faz parte da assinatura.
- [`ErrosDeChamadaThis`](src/modulo2_encapsulamento/app/erros/ErrosDeChamadaThis.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 5): usos inválidos de this(...) em um construtor.

</details>

<a id="guia-6"></a>
## Guia 6: Encapsulamento: acesso, getters e setters, `this`, shadowing

**Programas (têm `main`, é só rodar)**

- [`AppAcesso`](src/modulo2_encapsulamento/app/AppAcesso.java) em `modulo2_encapsulamento/app/`: etapas 1 e 2: atributos private, métodos get e set, e o que o set recusa.
- [`AppRepresentacao`](src/modulo2_encapsulamento/app/AppRepresentacao.java) em `modulo2_encapsulamento/app/`: etapa 2: duas representações internas diferentes, a mesma interface pública.
- [`AppRecusa`](src/modulo2_encapsulamento/app/AppRecusa.java) em `modulo2_encapsulamento/app/`: etapa 3: recusar com exceção. O programa termina com a mensagem da JVM (capturar a exceção é o Guia 17).
- [`AppValidacao`](src/modulo2_encapsulamento/app/AppValidacao.java) em `modulo2_encapsulamento/app/`: etapa 3: ignorar, corrigir e sinalizar um valor inválido (a quarta política está em AppRecusa).
- [`AppSombreamento`](src/modulo2_encapsulamento/app/AppSombreamento.java) em `modulo2_encapsulamento/app/`: etapa 4: atributo, parâmetro e variável local com o mesmo nome; this como argumento implícito.
- [`AppRecusaCoordenada`](src/modulo2_encapsulamento/app/AppRecusaCoordenada.java) em `modulo2_encapsulamento/app/`: etapa 5: o construtor da classe imutável recusa o que não é uma coordenada (exceção: Guia 17).

**Classes usadas pelos programas**

- [`Coordenada`](src/modulo2_encapsulamento/encapsulamento/Coordenada.java) em `modulo2_encapsulamento/encapsulamento/`: Classe imutável: atributos final, nenhum método set, "alterar" devolve outro objeto.
- [`Parcela`](src/modulo2_encapsulamento/encapsulamento/Parcela.java) em `modulo2_encapsulamento/encapsulamento/`: Cópia defensiva na entrada e na saída: o array de dentro nunca é compartilhado.
- [`ParcelaVulneravel`](src/modulo2_encapsulamento/encapsulamento/ParcelaVulneravel.java) em `modulo2_encapsulamento/encapsulamento/`: ARMADILHA (Guia 6): todos os atributos são private e final, mas o array de dentro escapa pelo construtor e pelo getter.
- [`Planta`](src/modulo2_encapsulamento/encapsulamento/Planta.java) em `modulo2_encapsulamento/encapsulamento/`
- [`PoliticasDeAltura`](src/modulo2_encapsulamento/encapsulamento/PoliticasDeAltura.java) em `modulo2_encapsulamento/encapsulamento/`: Quatro maneiras de reagir a um valor inválido, todas sobre o mesmo atributo.
- [`Sombreamento`](src/modulo2_encapsulamento/encapsulamento/Sombreamento.java) em `modulo2_encapsulamento/encapsulamento/`: Três variáveis chamadas alturaCm ao alcance do mesmo método: atributo, parâmetro e local.
- [`TemperaturaEmCelsius`](src/modulo2_encapsulamento/encapsulamento/TemperaturaEmCelsius.java) em `modulo2_encapsulamento/encapsulamento/`: Versão 1: guarda a temperatura em graus Celsius.
- [`TemperaturaEmKelvin`](src/modulo2_encapsulamento/encapsulamento/TemperaturaEmKelvin.java) em `modulo2_encapsulamento/encapsulamento/`: Versão 2: a representação interna mudou (kelvin), e a interface pública é a mesma da versão 1.

**Exercícios (resolvidos, fixação e extras)**

- [`AppVazamento`](src/modulo2_encapsulamento/app/AppVazamento.java) em `modulo2_encapsulamento/app/`: etapa 5 e exercício resolvido 3: imutabilidade e vazamento de referências mutáveis.
- [`AppReservatorio`](src/modulo2_encapsulamento/app/AppReservatorio.java) em `modulo2_encapsulamento/app/`: exercício resolvido 1: invariante entre dois atributos.
- [`AppResolvidos6`](src/modulo2_encapsulamento/app/AppResolvidos6.java) em `modulo2_encapsulamento/app/`: exercícios resolvidos 2 (prever a saída) e 3 (achar o erro).
- [`Termostato`](src/modulo2_encapsulamento/exercicios/Termostato.java) em `modulo2_encapsulamento/exercicios/`: Resposta do exercício resolvido 3 do Guia 6: toda porta de entrada passa pela mesma conferência.
- [`TermostatoComBrecha`](src/modulo2_encapsulamento/exercicios/TermostatoComBrecha.java) em `modulo2_encapsulamento/exercicios/`: DEFEITO (Guia 6, exercício resolvido 3): o setter confere, mas o construtor e aumentar() gravam sem conferir.
- [`AppFixacaoEncapsulamento`](src/modulo2_encapsulamento/app/AppFixacaoEncapsulamento.java) em `modulo2_encapsulamento/app/`: exercícios de fixação 2, 4, 6 e 8 (as respostas estão no Apêndice B do guia).
- [`AppExtrasEncapsulamento`](src/modulo2_encapsulamento/app/AppExtrasEncapsulamento.java) em `modulo2_encapsulamento/app/`: extras: private não é segurança (reflexão) e record como classe imutável pronta.
- [`Aquario`](src/modulo2_encapsulamento/exercicios/Aquario.java) em `modulo2_encapsulamento/exercicios/`: Resposta do exercício 6 do Guia 6: o mesmo aquário, agora encapsulado.
- [`AquarioAberto`](src/modulo2_encapsulamento/exercicios/AquarioAberto.java) em `modulo2_encapsulamento/exercicios/`: Ponto de partida do exercício 6 do Guia 6: atributos public, sem nenhuma proteção.
- [`Reservatorio`](src/modulo2_encapsulamento/exercicios/Reservatorio.java) em `modulo2_encapsulamento/exercicios/`: Invariante entre dois atributos: 1 <= capacidade e 0 <= nivel <= capacidade, em qualquer momento.
- [`Vetor2D`](src/modulo2_encapsulamento/exercicios/Vetor2D.java) em `modulo2_encapsulamento/exercicios/`: Vetor do plano como valor imutável: as operações devolvem vetores novos.

<details><summary><b>Erros de propósito (não compilam; ficam fora da compilação)</b> (8)</summary>

- [`ErrosDeAcesso`](src/modulo2_encapsulamento/app/erros/ErrosDeAcesso.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 6, exercício de fixação 1): quais destas linhas o compilador aceita?
- [`ErroAcessoPrivado`](src/modulo2_encapsulamento/app/erros/ErroAcessoPrivado.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 6): atributo private e método private não são acessíveis fora da classe.
- [`ErroClassePrivada`](src/modulo2_encapsulamento/app/erros/ErroClassePrivada.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 6): uma classe de nível superior só pode ser public ou ter acesso de pacote.
- [`ErroFinalReatribuido`](src/modulo2_encapsulamento/app/erros/ErroFinalReatribuido.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 6): atributo final só recebe valor uma vez.
- [`ErroFinalSemValor`](src/modulo2_encapsulamento/app/erros/ErroFinalSemValor.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 6): todo construtor precisa atribuir os atributos final.
- [`ErroLocalRepetida`](src/modulo2_encapsulamento/app/erros/ErroLocalRepetida.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 6): uma variável local não pode repetir o nome de um parâmetro nem o de outra local ao alcance.
- [`ErroSombreamento`](src/modulo2_encapsulamento/app/erros/ErroSombreamento.java) em `modulo2_encapsulamento/app/erros/`: ERRO INTENCIONAL (Guia 6): compila sem erro e sem aviso, mas nenhum atributo recebe o valor esperado.
- [`ErroThisEscape`](src/modulo2_encapsulamento/app/erros/ErroThisEscape.java) em `modulo2_encapsulamento/app/erros/`: AVISO INTENCIONAL (Guia 6): compila, mas o javac -Xlint:all avisa [this-escape]: o construtor chama um método public que uma subclasse poderia...

</details>

<a id="guia-7"></a>
## Guia 7: Pacotes, `import` e `protected`

**Programas (têm `main`, é só rodar)**

- [`AppHerbario`](src/modulo3_relacionamentos/app/AppHerbario.java) em `modulo3_relacionamentos/app/`: etapas 1 a 3: uma classe em outro pacote, import e acesso de pacote.
- [`AppImplicito`](src/modulo3_relacionamentos/app/AppImplicito.java) em `modulo3_relacionamentos/app/`: etapa 2: no arquivo compacto, o módulo java.base é importado sozinho (JLS 7.3).
- [`AppImports`](src/modulo3_relacionamentos/app/AppImports.java) em `modulo3_relacionamentos/app/`: etapa 2: java.lang implícito, import de tipo simples e nome qualificado.
- [`AppImportsDemanda`](src/modulo3_relacionamentos/app/AppImportsDemanda.java) em `modulo3_relacionamentos/app/`: etapa 2: import sob demanda (*) traz os nomes do pacote, não o seu conteúdo.
- [`AppNiveis`](src/modulo3_relacionamentos/app/AppNiveis.java) em `modulo3_relacionamentos/app/`: etapas 3 e 4: o que cada observador consegue ler em Niveis.
- [`AppProtected`](src/modulo3_relacionamentos/app/AppProtected.java) em `modulo3_relacionamentos/app/`: etapa 4: protected usado por uma subclasse de outro pacote.

**Classes usadas pelos programas**

- [`Curadoria`](src/modulo3_relacionamentos/herbario/Curadoria.java) em `modulo3_relacionamentos/herbario/`: Mesmo pacote de Exsicata: pode chamar o método de acesso de pacote.
- [`Duplicata`](src/modulo3_relacionamentos/herbario/Duplicata.java) em `modulo3_relacionamentos/herbario/`: Cópia de uma exsicata enviada a outro herbário. O construtor é protected:
- [`Etiqueta`](src/modulo3_relacionamentos/herbario/Etiqueta.java) em `modulo3_relacionamentos/herbario/`: Sem "public": a classe só existe para o pacote herbario (acesso de pacote).
- [`Exsicata`](src/modulo3_relacionamentos/herbario/Exsicata.java) em `modulo3_relacionamentos/herbario/`: Exsicata: amostra de planta prensada e seca, guardada em um herbário.
- [`DuplicataEnviada`](src/modulo3_relacionamentos/herbario/analise/DuplicataEnviada.java) em `modulo3_relacionamentos/herbario/analise/`: Outro pacote: não pode fazer "new Duplicata(...)", mas pode chamar o construtor protected por meio de super(...).
- [`Niveis`](src/modulo3_relacionamentos/visibilidade/Niveis.java) em `modulo3_relacionamentos/visibilidade/`: Um membro de cada nível de acesso, para testar quem enxerga o quê.
- [`Vizinha`](src/modulo3_relacionamentos/visibilidade/Vizinha.java) em `modulo3_relacionamentos/visibilidade/`: Mesmo pacote de Niveis, sem parentesco: lê public, protected e de pacote.
- [`Derivada`](src/modulo3_relacionamentos/visibilidade/externo/Derivada.java) em `modulo3_relacionamentos/visibilidade/externo/`: Outro pacote, mas subclasse de Niveis: lê public e protected pela herança.
- [`Estranha`](src/modulo3_relacionamentos/visibilidade/externo/Estranha.java) em `modulo3_relacionamentos/visibilidade/externo/`: Outro pacote, sem parentesco: só lê o que é public.

**Exercícios (resolvidos, fixação e extras)**

- [`AppResolvidos7`](src/modulo3_relacionamentos/app/AppResolvidos7.java) em `modulo3_relacionamentos/app/`: exercício resolvido 1: dois pacotes, calibração só por quem está em coleta.
- [`Sensor`](src/modulo3_relacionamentos/exercicios/estacao/coleta/Sensor.java) em `modulo3_relacionamentos/exercicios/estacao/coleta/`: exercício resolvido 1: o sensor guarda a leitura bruta e o ajuste de calibração.
- [`AppFixacaoPacotes`](src/modulo3_relacionamentos/app/AppFixacaoPacotes.java) em `modulo3_relacionamentos/app/`: exercício de fixação 2: o nome de uma classe inclui o pacote.
- [`AppFixacaoConflito`](src/modulo3_relacionamentos/app/AppFixacaoConflito.java) em `modulo3_relacionamentos/app/`: exercício de fixação 5: um import de tipo simples decide o conflito com o *.
- [`AppExtrasModulo`](src/modulo3_relacionamentos/app/AppExtrasModulo.java) em `modulo3_relacionamentos/app/`: extras: import module traz de uma vez os pacotes exportados por um módulo (JLS 7.5.5).
- [`AppExtrasPacotes`](src/modulo3_relacionamentos/app/AppExtrasPacotes.java) em `modulo3_relacionamentos/app/`: extras: import static traz membros static pelo nome simples (static: Guia 11).
- [`Calibrador`](src/modulo3_relacionamentos/exercicios/estacao/coleta/Calibrador.java) em `modulo3_relacionamentos/exercicios/estacao/coleta/`: Mesmo pacote de Sensor: pode usar os membros de acesso de pacote.
- [`Relatorio`](src/modulo3_relacionamentos/exercicios/estacao/relatorio/Relatorio.java) em `modulo3_relacionamentos/exercicios/estacao/relatorio/`: Outro pacote: só lê pela interface pública de Sensor.

<details><summary><b>Erros de propósito (não compilam; ficam fora da compilação)</b> (20)</summary>

- [`ErrosDoResolvido2`](src/modulo3_relacionamentos/app/erros/ErrosDoResolvido2.java) em `modulo3_relacionamentos/app/erros/`: ERRO INTENCIONAL (Guia 7, exercício resolvido 2): subclasse de Niveis em outro pacote.
- [`ErrosDoExercicio1`](src/modulo3_relacionamentos/app/erros/ErrosDoExercicio1.java) em `modulo3_relacionamentos/app/erros/`: ERRO INTENCIONAL (Guia 7, exercício de fixação 1): código do pacote sem nome usando o herbario.
- [`ErroTimerAmbiguo`](src/modulo3_relacionamentos/app/erros/ErroTimerAmbiguo.java) em `modulo3_relacionamentos/app/erros/`: ERRO INTENCIONAL (Guia 7, exercício de fixação 5): Timer existe em java.util e em javax.swing.
- [`ErroNewDentroDaSubclasse`](src/modulo3_relacionamentos/herbario/analise/erros/ErroNewDentroDaSubclasse.java) em `modulo3_relacionamentos/herbario/analise/erros/`: ERRO INTENCIONAL (Guia 7, exercício de fixação 6): o construtor protected só é chamado por super(...).
- [`ErroAcessoDePacote`](src/modulo3_relacionamentos/app/erros/ErroAcessoDePacote.java) em `modulo3_relacionamentos/app/erros/`: ERRO INTENCIONAL (Guia 7): membro e classe de acesso de pacote, usados de fora do pacote.
- [`ErroImportAmbiguo`](src/modulo3_relacionamentos/app/erros/ErroImportAmbiguo.java) em `modulo3_relacionamentos/app/erros/`: ERRO INTENCIONAL (Guia 7): Date existe em java.util e em java.sql; os dois * trazem o nome.
- [`ErroImportAntesDoPackage`](src/modulo3_relacionamentos/app/erros/ErroImportAntesDoPackage.java) em `modulo3_relacionamentos/app/erros/`: ERRO INTENCIONAL (Guia 7): a declaração package vem antes de qualquer import.
- [`ErroImportAsterisco`](src/modulo3_relacionamentos/app/erros/ErroImportAsterisco.java) em `modulo3_relacionamentos/app/erros/`: ERRO INTENCIONAL (Guia 7): o * importa as classes de UM pacote, não os subpacotes.
- [`ErroImportDoPacotePadrao`](src/modulo3_relacionamentos/app/erros/ErroImportDoPacotePadrao.java) em `modulo3_relacionamentos/app/erros/`: ERRO INTENCIONAL (Guia 7): classes do pacote sem nome não podem ser importadas.
- [`ErroImportsRepetidos`](src/modulo3_relacionamentos/app/erros/ErroImportsRepetidos.java) em `modulo3_relacionamentos/app/erros/`: ERRO INTENCIONAL (Guia 7): dois imports de tipo simples com o mesmo nome.
- [`ErroNiveis`](src/modulo3_relacionamentos/app/erros/ErroNiveis.java) em `modulo3_relacionamentos/app/erros/`: ERRO INTENCIONAL (Guia 7): de um pacote sem relação, só o public é visível.
- [`ErroNomeDoArquivo`](src/modulo3_relacionamentos/app/erros/ErroNomeDoArquivo.java) em `modulo3_relacionamentos/app/erros/`: ERRO INTENCIONAL (Guia 7): a classe public tem de estar em arquivo com o mesmo nome.
- [`ErroPackageEmArquivoCompacto`](src/modulo3_relacionamentos/app/erros/ErroPackageEmArquivoCompacto.java) em `modulo3_relacionamentos/app/erros/`: ERRO INTENCIONAL (Guia 7): arquivo-fonte compacto (void main solto) fica no pacote sem nome.
- [`ErroProtectedFora`](src/modulo3_relacionamentos/app/erros/ErroProtectedFora.java) em `modulo3_relacionamentos/app/erros/`: ERRO INTENCIONAL (Guia 7): protected não é visto por código de outro pacote que não é subclasse.
- [`ErroProtectedOutraReferencia`](src/modulo3_relacionamentos/app/erros/ErroProtectedOutraReferencia.java) em `modulo3_relacionamentos/app/erros/`: ERRO INTENCIONAL (Guia 7): na subclasse, o protected só vale pela referência do tipo da subclasse.
- [`ErroSemImport`](src/modulo3_relacionamentos/app/erros/ErroSemImport.java) em `modulo3_relacionamentos/app/erros/`: ERRO INTENCIONAL (Guia 7): Exsicata está em outro pacote e não foi importada.
- [`ErroSemImportEmClasse`](src/modulo3_relacionamentos/app/erros/ErroSemImportEmClasse.java) em `modulo3_relacionamentos/app/erros/`: ERRO INTENCIONAL (Guia 7): em classe comum, Scanner (de java.util) precisa de import.
- [`ErroPacoteEmSubclasse`](src/modulo3_relacionamentos/visibilidade/erros/ErroPacoteEmSubclasse.java) em `modulo3_relacionamentos/visibilidade/erros/`: ERRO INTENCIONAL (Guia 7): ser subclasse não dá acesso de pacote nem acesso ao private.
- [`ErroPrivadoNoMesmoPacote`](src/modulo3_relacionamentos/visibilidade/erros/ErroPrivadoNoMesmoPacote.java) em `modulo3_relacionamentos/visibilidade/erros/`: ERRO INTENCIONAL (Guia 7): private não vale nem para o mesmo pacote.
- [`ErroSubpacote`](src/modulo3_relacionamentos/visibilidade/erros/ErroSubpacote.java) em `modulo3_relacionamentos/visibilidade/erros/`: ERRO INTENCIONAL (Guia 7): visibilidade.erros é um pacote DIFERENTE de visibilidade, embora o nome comece igual; o acesso de pacote não alcança...

</details>

**Classes de outros guias que este guia também usa**

- [`Planta`](src/modulo2_encapsulamento/encapsulamento/Planta.java) (Guia 6) em `modulo2_encapsulamento/encapsulamento/`
- [`ExsicataComDna`](src/modulo3_relacionamentos/herbario/analise/ExsicataComDna.java) (Guia 9) em `modulo3_relacionamentos/herbario/analise/`: extends é assunto do Guia 9; aqui usamos só o necessário para o protected.

<a id="guia-8"></a>
## Guia 8: Agregação, composição e classes aninhadas (Git como apêndice)

**Programas (têm `main`, é só rodar)**

- [`AppCarroMotor`](src/modulo3_relacionamentos/app/AppCarroMotor.java) em `modulo3_relacionamentos/app/`: etapa 1: relação tem-um, o Motor é criado fora e entregue ao Carro.
- [`AppMotorCompartilhado`](src/modulo3_relacionamentos/app/AppMotorCompartilhado.java) em `modulo3_relacionamentos/app/`: etapa 1: duas referências ao mesmo Motor (o tem-um guarda referência, não cópia).
- [`AppSemMotor`](src/modulo3_relacionamentos/app/AppSemMotor.java) em `modulo3_relacionamentos/app/`: etapa 1: o tem-um é uma referência, e a referência pode ser null.
- [`AppLaboratorio`](src/modulo3_relacionamentos/app/AppLaboratorio.java) em `modulo3_relacionamentos/app/`: etapa 2: agregação. A parte nasce fora do todo, é compartilhável e sobrevive a ele.
- [`AppExperimento`](src/modulo3_relacionamentos/app/AppExperimento.java) em `modulo3_relacionamentos/app/`: etapa 3: composição. O todo cria as partes e só entrega valores.
- [`AppExperimentoAberto`](src/modulo3_relacionamentos/app/AppExperimentoAberto.java) em `modulo3_relacionamentos/app/`: etapa 3: as duas brechas que desfazem a composição.
- [`AppAninhadas`](src/modulo3_relacionamentos/app/AppAninhadas.java) em `modulo3_relacionamentos/app/`: etapas 4 e 5: classes internas, aninhadas static e classe auxiliar no mesmo arquivo.

**Classes usadas pelos programas**

- [`Carro`](src/modulo3_relacionamentos/agregacao/Carro.java) em `modulo3_relacionamentos/agregacao/`
- [`Laboratorio`](src/modulo3_relacionamentos/agregacao/Laboratorio.java) em `modulo3_relacionamentos/agregacao/`: Agregação: o laboratório guarda referências a microscópios que foram criados fora dele e que continuam existindo se o laboratório deixar de existir.
- [`Microscopio`](src/modulo3_relacionamentos/agregacao/Microscopio.java) em `modulo3_relacionamentos/agregacao/`
- [`Motor`](src/modulo3_relacionamentos/agregacao/Motor.java) em `modulo3_relacionamentos/agregacao/`
- [`Bancada`](src/modulo3_relacionamentos/aninhadas/Bancada.java) em `modulo3_relacionamentos/aninhadas/`: Só uma classe pública por arquivo, com o nome do arquivo. A outra classe de nível superior do arquivo é de acesso de pacote: fica visível no...
- [`Cultivo`](src/modulo3_relacionamentos/aninhadas/Cultivo.java) em `modulo3_relacionamentos/aninhadas/`: Exemplo de static nested com membro static e de acesso a campo static do externo.
- [`Experimento`](src/modulo3_relacionamentos/aninhadas/Experimento.java) em `modulo3_relacionamentos/aninhadas/`: A composição agora é imposta pelo compilador: Medicao é uma classe interna privada.
- [`Experimento`](src/modulo3_relacionamentos/composicao/Experimento.java) em `modulo3_relacionamentos/composicao/`: Composição: o experimento cria as suas medições e não entrega nenhuma delas a ninguém.
- [`ExperimentoAberto`](src/modulo3_relacionamentos/composicao/ExperimentoAberto.java) em `modulo3_relacionamentos/composicao/`: O mesmo experimento, com duas brechas: a parte entra de fora e a parte sai para fora.
- [`ExperimentoCopiavel`](src/modulo3_relacionamentos/composicao/ExperimentoCopiavel.java) em `modulo3_relacionamentos/composicao/`: Cópia de um todo: na composição, copiar o todo exige copiar as partes (cópia profunda); copiar só as referências (cópia rasa) deixaria as mesmas...
- [`Medicao`](src/modulo3_relacionamentos/composicao/Medicao.java) em `modulo3_relacionamentos/composicao/`

**Exercícios (resolvidos, fixação e extras)**

- [`AppResolvidos8`](src/modulo3_relacionamentos/app/AppResolvidos8.java) em `modulo3_relacionamentos/app/`: exercícios resolvidos 1 a 3.
- [`AppFixacaoRelacoes`](src/modulo3_relacionamentos/app/AppFixacaoRelacoes.java) em `modulo3_relacionamentos/app/`: exercícios de fixação 4, 7 e 8.
- [`CarroComMotorProprio`](src/modulo3_relacionamentos/exercicios/relacoes/CarroComMotorProprio.java) em `modulo3_relacionamentos/exercicios/relacoes/`: Variação do exercício de fixação 7: o Carro cria o próprio Motor (composição) em vez de recebê-lo.
- [`Viveiro`](src/modulo3_relacionamentos/exercicios/relacoes/Viveiro.java) em `modulo3_relacionamentos/exercicios/relacoes/`: Exercício de fixação 8: quantos arquivos .class este arquivo gera e com que nomes?
- [`AppExtrasRelacoes`](src/modulo3_relacionamentos/app/AppExtrasRelacoes.java) em `modulo3_relacionamentos/app/`: extras: cópia profunda × rasa de um todo e transferência de uma parte entre dois todos.
- [`Estufa`](src/modulo3_relacionamentos/exercicios/estufa/Estufa.java) em `modulo3_relacionamentos/exercicios/estufa/`
- [`Etapa`](src/modulo3_relacionamentos/exercicios/projeto/Etapa.java) em `modulo3_relacionamentos/exercicios/projeto/`: Acesso de pacote: só o Projeto, do mesmo pacote, consegue nomear e criar uma Etapa.
- [`Pesquisador`](src/modulo3_relacionamentos/exercicios/projeto/Pesquisador.java) em `modulo3_relacionamentos/exercicios/projeto/`
- [`Projeto`](src/modulo3_relacionamentos/exercicios/projeto/Projeto.java) em `modulo3_relacionamentos/exercicios/projeto/`: Pesquisadores: agregação (chegam prontos, existem fora do projeto, podem estar em vários).

<details><summary><b>Erros de propósito (não compilam; ficam fora da compilação)</b> (7)</summary>

- [`ErroAlarmeEstatico`](src/modulo3_relacionamentos/exercicios/estufa/erros/ErroAlarmeEstatico.java) em `modulo3_relacionamentos/exercicios/estufa/erros/`: ERRO INTENCIONAL (Guia 8, exercício resolvido 3): Alarme marcado como static, mas lê o limite da estufa.
- [`ErrosDaFixacao5`](src/modulo3_relacionamentos/aninhadas/erros/ErrosDaFixacao5.java) em `modulo3_relacionamentos/aninhadas/erros/`: ERROS INTENCIONAIS (Guia 8, exercício de fixação 5): três trechos, um erro de compilação em cada.
- [`ErroDuasPublicas`](src/modulo3_relacionamentos/aninhadas/erros/ErroDuasPublicas.java) em `modulo3_relacionamentos/aninhadas/erros/`: ERRO INTENCIONAL (Guia 8): duas classes públicas no mesmo arquivo.
- [`ErroInternaPrivada`](src/modulo3_relacionamentos/aninhadas/erros/ErroInternaPrivada.java) em `modulo3_relacionamentos/aninhadas/erros/`: ERRO INTENCIONAL (Guia 8): Medicao é uma classe interna private de Experimento.
- [`ErroInternaSemExterno`](src/modulo3_relacionamentos/aninhadas/erros/ErroInternaSemExterno.java) em `modulo3_relacionamentos/aninhadas/erros/`: ERRO INTENCIONAL (Guia 8): classe interna (não static) criada sem um objeto da classe externa.
- [`ErroStaticAcessaInstancia`](src/modulo3_relacionamentos/aninhadas/erros/ErroStaticAcessaInstancia.java) em `modulo3_relacionamentos/aninhadas/erros/`: ERRO INTENCIONAL (Guia 8): classe aninhada static lendo campo de instância da externa.
- [`ErroSuporteFora`](src/modulo3_relacionamentos/aninhadas/erros/ErroSuporteFora.java) em `modulo3_relacionamentos/aninhadas/erros/`: ERRO INTENCIONAL (Guia 8): Suporte tem acesso de pacote, e este arquivo está em outro pacote.

</details>

<a id="guia-9"></a>
## Guia 9: Herança e `super`

**Programas (têm `main`, é só rodar)**

- [`AppAlternativas`](src/modulo4_heranca_polimorfismo/app/AppAlternativas.java) em `modulo4_heranca_polimorfismo/app/`
- [`AppCampos`](src/modulo4_heranca_polimorfismo/app/AppCampos.java) em `modulo4_heranca_polimorfismo/app/`
- [`AppConstrucao`](src/modulo4_heranca_polimorfismo/app/AppConstrucao.java) em `modulo4_heranca_polimorfismo/app/`
- [`AppHerancaContas`](src/modulo4_heranca_polimorfismo/app/AppHerancaContas.java) em `modulo4_heranca_polimorfismo/app/`
- [`AppHierarquia`](src/modulo4_heranca_polimorfismo/app/AppHierarquia.java) em `modulo4_heranca_polimorfismo/app/`
- [`AppObject`](src/modulo4_heranca_polimorfismo/app/AppObject.java) em `modulo4_heranca_polimorfismo/app/`

**Classes usadas pelos programas**

- [`Arvore`](src/modulo2_encapsulamento/pilares/Arvore.java) em `modulo2_encapsulamento/pilares/`: herança: Arvore é uma Planta e acrescenta o que é só dela (Guia 9)
- [`ExsicataComDna`](src/modulo3_relacionamentos/herbario/analise/ExsicataComDna.java) em `modulo3_relacionamentos/herbario/analise/`: extends é assunto do Guia 9; aqui usamos só o necessário para o protected.
- [`Cactacea`](src/modulo4_heranca_polimorfismo/heranca/construcao/Cactacea.java) em `modulo4_heranca_polimorfismo/heranca/construcao/`
- [`Colecao`](src/modulo4_heranca_polimorfismo/heranca/construcao/Colecao.java) em `modulo4_heranca_polimorfismo/heranca/construcao/`: Composição na construção: um objeto-parte também é construído, no momento da inicialização do campo.
- [`Organismo`](src/modulo4_heranca_polimorfismo/heranca/construcao/Organismo.java) em `modulo4_heranca_polimorfismo/heranca/construcao/`: Versão da hierarquia com rastros (println) para mostrar a ordem de construção.
- [`Planta`](src/modulo4_heranca_polimorfismo/heranca/construcao/Planta.java) em `modulo4_heranca_polimorfismo/heranca/construcao/`
- [`ContaBancaria`](src/modulo4_heranca_polimorfismo/heranca/conta/ContaBancaria.java) em `modulo4_heranca_polimorfismo/heranca/conta/`: Classe base do domínio bancário.
- [`ContaEspecial`](src/modulo4_heranca_polimorfismo/heranca/conta/ContaEspecial.java) em `modulo4_heranca_polimorfismo/heranca/conta/`: ContaEspecial HERDA tudo de ContaBancaria (extends), titular, numero, saldo, depositar(). Mas ela precisa se COMPORTAR diferente em UM ponto
- [`Amostra`](src/modulo4_heranca_polimorfismo/heranca/objeto/Amostra.java) em `modulo4_heranca_polimorfismo/heranca/objeto/`: Não declara toString, equals nem hashCode: usa os de Object.
- [`Exemplar`](src/modulo4_heranca_polimorfismo/heranca/objeto/Exemplar.java) em `modulo4_heranca_polimorfismo/heranca/objeto/`: Redefine os três métodos de Object: dois exemplares com o mesmo código e a mesma espécie são equivalentes.
- [`ExemplarHerbario`](src/modulo4_heranca_polimorfismo/heranca/objeto/ExemplarHerbario.java) em `modulo4_heranca_polimorfismo/heranca/objeto/`
- [`Animal`](src/modulo4_heranca_polimorfismo/heranca/seres/Animal.java) em `modulo4_heranca_polimorfismo/heranca/seres/`
- [`Cactacea`](src/modulo4_heranca_polimorfismo/heranca/seres/Cactacea.java) em `modulo4_heranca_polimorfismo/heranca/seres/`
- [`Organismo`](src/modulo4_heranca_polimorfismo/heranca/seres/Organismo.java) em `modulo4_heranca_polimorfismo/heranca/seres/`: Raiz da hierarquia biológica do guia 9. Não declara "extends": o Java acrescenta sozinho "extends Object".
- [`Planta`](src/modulo4_heranca_polimorfismo/heranca/seres/Planta.java) em `modulo4_heranca_polimorfismo/heranca/seres/`

**Exercícios (resolvidos, fixação e extras)**

- [`AppExtras9`](src/modulo4_heranca_polimorfismo/app/AppExtras9.java) em `modulo4_heranca_polimorfismo/app/`
- [`AppFixacao9`](src/modulo4_heranca_polimorfismo/app/AppFixacao9.java) em `modulo4_heranca_polimorfismo/app/`
- [`AppResolvidos9`](src/modulo4_heranca_polimorfismo/app/AppResolvidos9.java) em `modulo4_heranca_polimorfismo/app/`
- [`Alfa`](src/modulo4_heranca_polimorfismo/heranca/exercicios/Alfa.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/`
- [`Ave`](src/modulo4_heranca_polimorfismo/heranca/exercicios/Ave.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/`
- [`Beta`](src/modulo4_heranca_polimorfismo/heranca/exercicios/Beta.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/`
- [`Carro`](src/modulo4_heranca_polimorfismo/heranca/exercicios/Carro.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/`
- [`ContaEspecialCopia`](src/modulo4_heranca_polimorfismo/heranca/exercicios/ContaEspecialCopia.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/`: Primeira tentativa ingênua: copiar ContaBancaria inteira e acrescentar o limite.
- [`ContaEspecialPorComposicao`](src/modulo4_heranca_polimorfismo/heranca/exercicios/ContaEspecialPorComposicao.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/`: Segunda tentativa: a relação tem-um do guia anterior, com delegação de cada método.
- [`ContaPoupanca`](src/modulo4_heranca_polimorfismo/heranca/exercicios/ContaPoupanca.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/`: Correção do erro de ErroSemSuper: o construtor chama super(...) com os argumentos que a superclasse exige.
- [`Epifita`](src/modulo4_heranca_polimorfismo/heranca/exercicios/Epifita.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/`: Valida os argumentos antes de chamar super(...): permitido desde o Java 25, desde que o prólogo não use "this".
- [`Fruto`](src/modulo4_heranca_polimorfismo/heranca/exercicios/Fruto.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/`
- [`Gama`](src/modulo4_heranca_polimorfismo/heranca/exercicios/Gama.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/`
- [`Garagem`](src/modulo4_heranca_polimorfismo/heranca/exercicios/Garagem.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/`
- [`Laranja`](src/modulo4_heranca_polimorfismo/heranca/exercicios/Laranja.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/`
- [`Onibus`](src/modulo4_heranca_polimorfismo/heranca/exercicios/Onibus.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/`
- [`Professor`](src/modulo4_heranca_polimorfismo/heranca/exercicios/Professor.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/`
- [`Semente`](src/modulo4_heranca_polimorfismo/heranca/exercicios/Semente.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/`
- [`Sensor`](src/modulo4_heranca_polimorfismo/heranca/exercicios/Sensor.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/`
- [`SensorCalibrado`](src/modulo4_heranca_polimorfismo/heranca/exercicios/SensorCalibrado.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/`
- [`Servidor`](src/modulo4_heranca_polimorfismo/heranca/exercicios/Servidor.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/`
- [`TecnicoAdministrativo`](src/modulo4_heranca_polimorfismo/heranca/exercicios/TecnicoAdministrativo.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/`
- [`Veiculo`](src/modulo4_heranca_polimorfismo/heranca/exercicios/Veiculo.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/`
- [`Pai`](src/modulo4_heranca_polimorfismo/heranca/exercicios/pai/Pai.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/pai/`

<details><summary><b>Erros de propósito (não compilam; ficam fora da compilação)</b> (13)</summary>

- [`ErrosFixacao3`](src/modulo4_heranca_polimorfismo/heranca/exercicios/erros/ErrosFixacao3.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/erros/`: ERRO INTENCIONAL (Guia 9, fixação 3): cada classe/trecho marcado abaixo tem um defeito; os demais compilam.
- [`ErroAcessoFixacao4`](src/modulo4_heranca_polimorfismo/heranca/exercicios/erros/ErroAcessoFixacao4.java) em `modulo4_heranca_polimorfismo/heranca/exercicios/erros/`: ERRO INTENCIONAL (Guia 9, fixação 4): Filho está em outro pacote e estende Pai.
- [`ErroCiclo`](src/modulo4_heranca_polimorfismo/heranca/erros/ErroCiclo.java) em `modulo4_heranca_polimorfismo/heranca/erros/`: ERRO INTENCIONAL (Guia 9): a hierarquia não pode formar um ciclo.
- [`ErroComposicaoNaoSubstitui`](src/modulo4_heranca_polimorfismo/heranca/erros/ErroComposicaoNaoSubstitui.java) em `modulo4_heranca_polimorfismo/heranca/erros/`: ERRO INTENCIONAL (Guia 9): quem TEM uma ContaBancaria não É uma ContaBancaria.
- [`ErroConstrutorNaoHerdado`](src/modulo4_heranca_polimorfismo/heranca/erros/ErroConstrutorNaoHerdado.java) em `modulo4_heranca_polimorfismo/heranca/erros/`: ERRO INTENCIONAL (Guia 9): construtores não são herdados; ContaEspecial só tem o de quatro parâmetros.
- [`ErroConversaoEmExecucao`](src/modulo4_heranca_polimorfismo/heranca/erros/ErroConversaoEmExecucao.java) em `modulo4_heranca_polimorfismo/heranca/erros/`: ERRO INTENCIONAL (Guia 9): compila, porque o cast é explícito, mas falha em execução (ClassCastException), pois o objeto criado é uma Planta, e...
- [`ErroEstendeFinal`](src/modulo4_heranca_polimorfismo/heranca/erros/ErroEstendeFinal.java) em `modulo4_heranca_polimorfismo/heranca/erros/`: ERRO INTENCIONAL (Guia 9): String é final e não pode ser estendida.
- [`ErroHerancaMultipla`](src/modulo4_heranca_polimorfismo/heranca/erros/ErroHerancaMultipla.java) em `modulo4_heranca_polimorfismo/heranca/erros/`: ERRO INTENCIONAL (Guia 9): uma classe estende uma única superclasse.
- [`ErroSaldoPrivado`](src/modulo4_heranca_polimorfismo/heranca/erros/ErroSaldoPrivado.java) em `modulo4_heranca_polimorfismo/heranca/erros/`: ERRO INTENCIONAL (Guia 9): a subclasse não enxerga o membro private da superclasse.
- [`ErroSemSuper`](src/modulo4_heranca_polimorfismo/heranca/erros/ErroSemSuper.java) em `modulo4_heranca_polimorfismo/heranca/erros/`: ERRO INTENCIONAL (Guia 9): ContaBancaria não tem construtor sem argumentos, então o super() implícito do construtor de ContaPoupanca não compila.
- [`ErroSubParaSuper`](src/modulo4_heranca_polimorfismo/heranca/erros/ErroSubParaSuper.java) em `modulo4_heranca_polimorfismo/heranca/erros/`: ERRO INTENCIONAL (Guia 9): nem toda Planta é uma Cactacea; a atribuição no sentido contrário exige conversão explícita.
- [`ErroThisAntesDoSuper`](src/modulo4_heranca_polimorfismo/heranca/erros/ErroThisAntesDoSuper.java) em `modulo4_heranca_polimorfismo/heranca/erros/`: ERRO INTENCIONAL (Guia 9): antes de super(...) o objeto ainda não existe, então "this" não pode ser usado.
- [`ErroTipoDaReferencia`](src/modulo4_heranca_polimorfismo/heranca/erros/ErroTipoDaReferencia.java) em `modulo4_heranca_polimorfismo/heranca/erros/`: ERRO INTENCIONAL (Guia 9): o tipo da VARIÁVEL decide o que pode ser chamado, mesmo que o objeto seja uma Cactacea.

</details>

<a id="guia-10"></a>
## Guia 10: Sobrescrita, polimorfismo e despacho dinâmico

**Programas (têm `main`, é só rodar)**

- [`AppSobrescrita`](src/modulo4_heranca_polimorfismo/app/AppSobrescrita.java) em `modulo4_heranca_polimorfismo/app/`: Etapa 1: o que a ContaEspecial herda e o que ela passa a fazer diferente.
- [`AppOverrideSilencioso`](src/modulo4_heranca_polimorfismo/app/AppOverrideSilencioso.java) em `modulo4_heranca_polimorfismo/app/`: Etapa 2: sem @Override, declarar sacar(double) vira sobrecarga e passa em silêncio.
- [`AppSuperMetodo`](src/modulo4_heranca_polimorfismo/app/AppSuperMetodo.java) em `modulo4_heranca_polimorfismo/app/`: Etapa 3: super.sacar(...) reaproveita a regra da mãe dentro da versão da filha.
- [`AppContasPolimorficas`](src/modulo4_heranca_polimorfismo/app/AppContasPolimorficas.java) em `modulo4_heranca_polimorfismo/app/`: Etapa 4: tipo estático (da variável) × tipo dinâmico (do objeto).
- [`AppDespacho`](src/modulo4_heranca_polimorfismo/app/AppDespacho.java) em `modulo4_heranca_polimorfismo/app/`: Etapa 5: o que o objeto decide (método de instância) e o que a variável decide (o resto).
- [`AppConversoes`](src/modulo4_heranca_polimorfismo/app/AppConversoes.java) em `modulo4_heranca_polimorfismo/app/`: Etapa 6: upcast, downcast e instanceof (com e sem variável de padrão).

**Classes usadas pelos programas**

- [`ContaBancaria`](src/modulo4_heranca_polimorfismo/polimorfismo/conta/ContaBancaria.java) em `modulo4_heranca_polimorfismo/polimorfismo/conta/`: Conta bancária do Guia 10. Quem altera o saldo é o método protegido debitar(float), de modo que as subclasses decidem SE e QUANTO sacar, mas o...
- [`ContaDistraida`](src/modulo4_heranca_polimorfismo/polimorfismo/conta/ContaDistraida.java) em `modulo4_heranca_polimorfismo/polimorfismo/conta/`: ATENÇÃO: o autor quis sobrescrever sacar(float) mas declarou o parâmetro como double. A assinatura é outra, então isto é uma SOBRECARGA: compila
- [`ContaEspecial`](src/modulo4_heranca_polimorfismo/polimorfismo/conta/ContaEspecial.java) em `modulo4_heranca_polimorfismo/polimorfismo/conta/`: Conta com limite de crédito: sobrescreve sacar(float), que passa a considerar saldo + limite, e toString(), que acrescenta o limite.
- [`ContaPoupanca`](src/modulo4_heranca_polimorfismo/polimorfismo/conta/ContaPoupanca.java) em `modulo4_heranca_polimorfismo/polimorfismo/conta/`: Poupança: cobra uma tarifa por saque reaproveitando a regra da mãe com super.sacar(...), e tem um método próprio (render), que só existe aqui.
- [`Cactacea`](src/modulo4_heranca_polimorfismo/polimorfismo/despacho/Cactacea.java) em `modulo4_heranca_polimorfismo/polimorfismo/despacho/`: Terceiro nível: descrever() reaproveita a versão da mãe com super.descrever().
- [`Cadeia`](src/modulo4_heranca_polimorfismo/polimorfismo/despacho/Cadeia.java) em `modulo4_heranca_polimorfismo/polimorfismo/despacho/`: Classe de {@code Chamadas.porSuper}: compara super.metodo() com chamada por objeto.
- [`Chamadas`](src/modulo4_heranca_polimorfismo/polimorfismo/despacho/Chamadas.java) em `modulo4_heranca_polimorfismo/polimorfismo/despacho/`: Classe só para ler o bytecode (javap -c): cada método faz um tipo de chamada, e o compilador registra uma instrução diferente para cada um (a de...
- [`Impressora`](src/modulo4_heranca_polimorfismo/polimorfismo/despacho/Impressora.java) em `modulo4_heranca_polimorfismo/polimorfismo/despacho/`: Três métodos com o MESMO nome e parâmetros diferentes: sobrecarga.
- [`Organismo`](src/modulo4_heranca_polimorfismo/polimorfismo/despacho/Organismo.java) em `modulo4_heranca_polimorfismo/polimorfismo/despacho/`: Raiz do estudo do despacho. Reúne os cinco casos do Guia 10: método de instância (despacho dinâmico), campo, método static, método private e
- [`Planta`](src/modulo4_heranca_polimorfismo/polimorfismo/despacho/Planta.java) em `modulo4_heranca_polimorfismo/polimorfismo/despacho/`: Filha de Organismo. Sobrescreve descrever() e reproduzir(); "esconde" o campo reino e o método static classificar(); declara um segredo() próprio,

**Exercícios (resolvidos, fixação e extras)**

- [`AppResolvidos10`](src/modulo4_heranca_polimorfismo/app/AppResolvidos10.java) em `modulo4_heranca_polimorfismo/app/`: exercícios resolvidos 1 (teste de mesa) e 3 (modelagem). O 2 é de compilação (erros/ErrosResolvido2.java).
- [`Trechos`](src/modulo4_heranca_polimorfismo/polimorfismo/exercicios/Trechos.java) em `modulo4_heranca_polimorfismo/polimorfismo/exercicios/`: Trechos do exercício resolvido 2 que COMPILAM: dois deles sobrescrevem, um só sobrecarrega.
- [`AppFixacao10`](src/modulo4_heranca_polimorfismo/app/AppFixacao10.java) em `modulo4_heranca_polimorfismo/app/`: programas dos exercícios de fixação (2, 3, 4, 6, 7 e 9); a letra de cada item de 3 segue o enunciado do guia.
- [`ContaLimitada`](src/modulo4_heranca_polimorfismo/polimorfismo/exercicios/ContaLimitada.java) em `modulo4_heranca_polimorfismo/polimorfismo/exercicios/`: Resposta da fixação 7: um limite por saque, e o resto da regra vem da mãe.
- [`Frasco`](src/modulo4_heranca_polimorfismo/polimorfismo/exercicios/Frasco.java) em `modulo4_heranca_polimorfismo/polimorfismo/exercicios/`: Defeito da fixação 9: equals(Frasco) SOBRECARREGA equals(Object), não o sobrescreve.
- [`AppExtras10`](src/modulo4_heranca_polimorfismo/app/AppExtras10.java) em `modulo4_heranca_polimorfismo/app/`: extras: switch com padrões sobre a hierarquia (do rótulo mais específico para o mais geral).
- [`Acido`](src/modulo4_heranca_polimorfismo/polimorfismo/exercicios/Acido.java) em `modulo4_heranca_polimorfismo/polimorfismo/exercicios/`
- [`AcidoForte`](src/modulo4_heranca_polimorfismo/polimorfismo/exercicios/AcidoForte.java) em `modulo4_heranca_polimorfismo/polimorfismo/exercicios/`
- [`Cadastro`](src/modulo4_heranca_polimorfismo/polimorfismo/exercicios/Cadastro.java) em `modulo4_heranca_polimorfismo/polimorfismo/exercicios/`
- [`CadastroDeCactacea`](src/modulo4_heranca_polimorfismo/polimorfismo/exercicios/CadastroDeCactacea.java) em `modulo4_heranca_polimorfismo/polimorfismo/exercicios/`
- [`CadastroDeEspecie`](src/modulo4_heranca_polimorfismo/polimorfismo/exercicios/CadastroDeEspecie.java) em `modulo4_heranca_polimorfismo/polimorfismo/exercicios/`
- [`Coleta`](src/modulo4_heranca_polimorfismo/polimorfismo/exercicios/Coleta.java) em `modulo4_heranca_polimorfismo/polimorfismo/exercicios/`: Coleta de campo: o custo-base cobre o transporte e o registro.
- [`ColetaDeAgua`](src/modulo4_heranca_polimorfismo/polimorfismo/exercicios/ColetaDeAgua.java) em `modulo4_heranca_polimorfismo/polimorfismo/exercicios/`
- [`ColetaDeSolo`](src/modulo4_heranca_polimorfismo/polimorfismo/exercicios/ColetaDeSolo.java) em `modulo4_heranca_polimorfismo/polimorfismo/exercicios/`
- [`ColetaDeTecido`](src/modulo4_heranca_polimorfismo/polimorfismo/exercicios/ColetaDeTecido.java) em `modulo4_heranca_polimorfismo/polimorfismo/exercicios/`: Tipo acrescentado depois: nada em Planilha precisou mudar.
- [`Filha`](src/modulo4_heranca_polimorfismo/polimorfismo/exercicios/Filha.java) em `modulo4_heranca_polimorfismo/polimorfismo/exercicios/`
- [`FrascoCorreto`](src/modulo4_heranca_polimorfismo/polimorfismo/exercicios/FrascoCorreto.java) em `modulo4_heranca_polimorfismo/polimorfismo/exercicios/`
- [`Luz`](src/modulo4_heranca_polimorfismo/polimorfismo/exercicios/Luz.java) em `modulo4_heranca_polimorfismo/polimorfismo/exercicios/`
- [`LuzVermelha`](src/modulo4_heranca_polimorfismo/polimorfismo/exercicios/LuzVermelha.java) em `modulo4_heranca_polimorfismo/polimorfismo/exercicios/`
- [`Mae`](src/modulo4_heranca_polimorfismo/polimorfismo/exercicios/Mae.java) em `modulo4_heranca_polimorfismo/polimorfismo/exercicios/`
- [`Planilha`](src/modulo4_heranca_polimorfismo/polimorfismo/exercicios/Planilha.java) em `modulo4_heranca_polimorfismo/polimorfismo/exercicios/`
- [`Reagente`](src/modulo4_heranca_polimorfismo/polimorfismo/exercicios/Reagente.java) em `modulo4_heranca_polimorfismo/polimorfismo/exercicios/`

<details><summary><b>Erros de propósito (não compilam; ficam fora da compilação)</b> (16)</summary>

- [`ErrosResolvido2`](src/modulo4_heranca_polimorfismo/polimorfismo/erros/ErrosResolvido2.java) em `modulo4_heranca_polimorfismo/polimorfismo/erros/`: ERRO INTENCIONAL (Guia 10, exercício resolvido 2): três trechos que não compilam.
- [`ErrosFixacao3`](src/modulo4_heranca_polimorfismo/polimorfismo/erros/ErrosFixacao3.java) em `modulo4_heranca_polimorfismo/polimorfismo/erros/`: ERRO INTENCIONAL (Guia 10, fixação 3): os itens (c), (d) e (g) não compilam.
- [`ErroArrayStore`](src/modulo4_heranca_polimorfismo/polimorfismo/erros/ErroArrayStore.java) em `modulo4_heranca_polimorfismo/polimorfismo/erros/`: ERRO INTENCIONAL (Guia 10, extra): compila, porque ContaEspecial[] é um ContaBancaria[], mas o array conhece o tipo do seu elemento e recusa uma...
- [`ErroDominancia`](src/modulo4_heranca_polimorfismo/polimorfismo/erros/ErroDominancia.java) em `modulo4_heranca_polimorfismo/polimorfismo/erros/`: ERRO INTENCIONAL (Guia 10, extra): o rótulo de Planta nunca seria alcançado, porque o de Organismo, que vem antes, o domina.
- [`ErroAcessoMaisFraco`](src/modulo4_heranca_polimorfismo/polimorfismo/erros/ErroAcessoMaisFraco.java) em `modulo4_heranca_polimorfismo/polimorfismo/erros/`: ERRO INTENCIONAL (Guia 10): a sobrescrita não pode ter acesso mais restrito que o método da mãe.
- [`ErroCastIncompativel`](src/modulo4_heranca_polimorfismo/polimorfismo/erros/ErroCastIncompativel.java) em `modulo4_heranca_polimorfismo/polimorfismo/erros/`: ERRO INTENCIONAL (Guia 10): cast e instanceof entre tipos sem parentesco nem sequer compilam.
- [`ErroClassCast`](src/modulo4_heranca_polimorfismo/polimorfismo/erros/ErroClassCast.java) em `modulo4_heranca_polimorfismo/polimorfismo/erros/`: ERRO INTENCIONAL (Guia 10): compila, porque o cast é entre tipos da mesma hierarquia, mas falha em execução, pois o objeto criado é uma...
- [`ErroDowncastSemCast`](src/modulo4_heranca_polimorfismo/polimorfismo/erros/ErroDowncastSemCast.java) em `modulo4_heranca_polimorfismo/polimorfismo/erros/`: ERRO INTENCIONAL (Guia 10): a conversão da mãe para a filha exige cast explícito.
- [`ErroExcecaoMaisLarga`](src/modulo4_heranca_polimorfismo/polimorfismo/erros/ErroExcecaoMaisLarga.java) em `modulo4_heranca_polimorfismo/polimorfismo/erros/`: ERRO INTENCIONAL (Guia 10): a sobrescrita não pode declarar exceção verificada que o método da mãe não declara.
- [`ErroMetodoSoDaFilha`](src/modulo4_heranca_polimorfismo/polimorfismo/erros/ErroMetodoSoDaFilha.java) em `modulo4_heranca_polimorfismo/polimorfismo/erros/`: ERRO INTENCIONAL (Guia 10): o tipo da VARIÁVEL decide o que pode ser chamado, mesmo que o objeto seja uma ContaEspecial.
- [`ErroOverrideDigitado`](src/modulo4_heranca_polimorfismo/polimorfismo/erros/ErroOverrideDigitado.java) em `modulo4_heranca_polimorfismo/polimorfismo/erros/`: ERRO INTENCIONAL (Guia 10): com @Override, o parâmetro double deixa de passar despercebido.
- [`ErroOverrideFinal`](src/modulo4_heranca_polimorfismo/polimorfismo/erros/ErroOverrideFinal.java) em `modulo4_heranca_polimorfismo/polimorfismo/erros/`: ERRO INTENCIONAL (Guia 10): getNumero() é final em ContaBancaria e não pode ser sobrescrito.
- [`ErroPrivateComOverride`](src/modulo4_heranca_polimorfismo/polimorfismo/erros/ErroPrivateComOverride.java) em `modulo4_heranca_polimorfismo/polimorfismo/erros/`: ERRO INTENCIONAL (Guia 10): segredo() é private em Organismo, então não existe nada para sobrescrever.
- [`ErroRetornoIncompativel`](src/modulo4_heranca_polimorfismo/polimorfismo/erros/ErroRetornoIncompativel.java) em `modulo4_heranca_polimorfismo/polimorfismo/erros/`: ERRO INTENCIONAL (Guia 10): a sobrescrita precisa devolver o mesmo tipo (ou um subtipo) do método da mãe.
- [`ErroSemSuper`](src/modulo4_heranca_polimorfismo/polimorfismo/erros/ErroSemSuper.java) em `modulo4_heranca_polimorfismo/polimorfismo/erros/`: ERRO INTENCIONAL (Guia 10): sem "super.", sacar(...) chama a própria versão da filha, e a recursão nunca termina.
- [`ErroStaticVersusInstancia`](src/modulo4_heranca_polimorfismo/polimorfismo/erros/ErroStaticVersusInstancia.java) em `modulo4_heranca_polimorfismo/polimorfismo/erros/`: ERRO INTENCIONAL (Guia 10): um método de instância não pode sobrescrever um método static da mãe.

</details>

<a id="guia-11"></a>
## Guia 11: `static` e `final`

**Programas (têm `main`, é só rodar)**

- [`AppContador`](src/modulo4_heranca_polimorfismo/app/AppContador.java) em `modulo4_heranca_polimorfismo/app/`: Etapas 1 e 2: contador de instância (errado) contra contador de classe.
- [`AppMetodosStatic`](src/modulo4_heranca_polimorfismo/app/AppMetodosStatic.java) em `modulo4_heranca_polimorfismo/app/`: Etapa 3: métodos static (sem this) e a diferença entre ocultar e sobrescrever.
- [`AppConstantes`](src/modulo4_heranca_polimorfismo/app/AppConstantes.java) em `modulo4_heranca_polimorfismo/app/`: Etapa 4: static final e o que final não impede.
- [`AppFinais`](src/modulo4_heranca_polimorfismo/app/AppFinais.java) em `modulo4_heranca_polimorfismo/app/`: Etapa 5: final em atributo, variável, método e classe.
- [`AppInicializacaoEstatica`](src/modulo4_heranca_polimorfismo/app/AppInicializacaoEstatica.java) em `modulo4_heranca_polimorfismo/app/`: Etapa 6: quando e em que ordem a classe e o objeto são inicializados.
- [`ClienteDaVersao`](src/modulo4_heranca_polimorfismo/estatico/constantes/ClienteDaVersao.java) em `modulo4_heranca_polimorfismo/estatico/constantes/`

**Classes usadas pelos programas**

- [`ContaComContadorErrado`](src/modulo4_heranca_polimorfismo/estatico/contador/ContaComContadorErrado.java) em `modulo4_heranca_polimorfismo/estatico/contador/`: Tentativa ingênua (Guia 11, Etapa 1): o "contador" é um atributo de instância, então cada objeto carrega a sua própria cópia, que começa em zero.
- [`ContaNumerada`](src/modulo4_heranca_polimorfismo/estatico/contador/ContaNumerada.java) em `modulo4_heranca_polimorfismo/estatico/contador/`: Conta cujo número é gerado por um contador de classe (Guia 11, Etapa 2).
- [`Instrumento`](src/modulo4_heranca_polimorfismo/estatico/metodos/Instrumento.java) em `modulo4_heranca_polimorfismo/estatico/metodos/`: Método de instância é despachado pelo objeto; método static, pelo tipo da variável (Guia 11, Etapa 3).
- [`Temperatura`](src/modulo4_heranca_polimorfismo/estatico/metodos/Temperatura.java) em `modulo4_heranca_polimorfismo/estatico/metodos/`: Classe utilitária (Guia 11, Etapa 3): só métodos static, nenhum estado de objeto.
- [`Termometro`](src/modulo4_heranca_polimorfismo/estatico/metodos/Termometro.java) em `modulo4_heranca_polimorfismo/estatico/metodos/`: o contrário não vale (Guia 11, Etapa 3).
- [`Faixas`](src/modulo4_heranca_polimorfismo/estatico/constantes/Faixas.java) em `modulo4_heranca_polimorfismo/estatico/constantes/`: final fixa a referência, não o conteúdo do objeto (Guia 11, Etapa 4).
- [`Fisica`](src/modulo4_heranca_polimorfismo/estatico/constantes/Fisica.java) em `modulo4_heranca_polimorfismo/estatico/constantes/`: Constantes físicas e um método que as usa (Guia 11, Etapa 4).
- [`Versao`](src/modulo4_heranca_polimorfismo/estatico/constantes/Versao.java) em `modulo4_heranca_polimorfismo/estatico/constantes/`: Duas declarações parecidas, com comportamentos de compilação diferentes (Guia 11, Etapa 4):
- [`Amostra`](src/modulo4_heranca_polimorfismo/estatico/finais/Amostra.java) em `modulo4_heranca_polimorfismo/estatico/finais/`: final em atributo, em parâmetro e em variável local (Guia 11, Etapa 5).
- [`Protocolo`](src/modulo4_heranca_polimorfismo/estatico/finais/Protocolo.java) em `modulo4_heranca_polimorfismo/estatico/finais/`: Método final: o passo a passo é fixo, só o conteúdo de cada passo varia (Guia 11, Etapa 5).
- [`Registro`](src/modulo4_heranca_polimorfismo/estatico/finais/Registro.java) em `modulo4_heranca_polimorfismo/estatico/finais/`: Atributo final de tipo mutável: a referência é fixa, o objeto não (Guia 11, Etapa 5).
- [`Sigla`](src/modulo4_heranca_polimorfismo/estatico/finais/Sigla.java) em `modulo4_heranca_polimorfismo/estatico/finais/`: Classe final: não pode ter subclasses, como String e Integer (Guia 11, Etapa 5).
- [`Base`](src/modulo4_heranca_polimorfismo/estatico/inicializacao/Base.java) em `modulo4_heranca_polimorfismo/estatico/inicializacao/`: Ordem de inicialização (Guia 11, Etapa 6): campos e blocos na ordem do texto.
- [`Carregada`](src/modulo4_heranca_polimorfismo/estatico/inicializacao/Carregada.java) em `modulo4_heranca_polimorfismo/estatico/inicializacao/`: A classe só é inicializada quando algo exige (JLS 12.4.1). Constante não exige (Guia 11, Etapa 6).
- [`TabelaPeriodica`](src/modulo4_heranca_polimorfismo/estatico/inicializacao/TabelaPeriodica.java) em `modulo4_heranca_polimorfismo/estatico/inicializacao/`: Uso legítimo do bloco static: preencher uma tabela de consulta antes do primeiro uso (Guia 11, Etapa 6).
- [`Catalogo`](src/modulo4_heranca_polimorfismo/estatico/inicializacao/Catalogo.java) em `modulo4_heranca_polimorfismo/estatico/inicializacao/`: Inicialização sob demanda (Extra 2 do Guia 11): a instância única só é criada quando Catalogo.obter() é chamado pela primeira vez, e a JVM garante...
- [`ProtocoloDeCampo`](src/modulo4_heranca_polimorfismo/estatico/finais/ProtocoloDeCampo.java) em `modulo4_heranca_polimorfismo/estatico/finais/`
- [`Derivada`](src/modulo4_heranca_polimorfismo/estatico/inicializacao/Derivada.java) em `modulo4_heranca_polimorfismo/estatico/inicializacao/`
- [`Rastro`](src/modulo4_heranca_polimorfismo/estatico/inicializacao/Rastro.java) em `modulo4_heranca_polimorfismo/estatico/inicializacao/`: Imprime uma mensagem e a devolve, para podermos usá-la como inicializador de campo.
- [`Microscopio`](src/modulo4_heranca_polimorfismo/estatico/metodos/Microscopio.java) em `modulo4_heranca_polimorfismo/estatico/metodos/`

**Exercícios (resolvidos, fixação e extras)**

- [`AppResolvidos11`](src/modulo4_heranca_polimorfismo/app/AppResolvidos11.java) em `modulo4_heranca_polimorfismo/app/`: exercícios resolvidos 1 e 3.
- [`Lote`](src/modulo4_heranca_polimorfismo/estatico/exercicios/Lote.java) em `modulo4_heranca_polimorfismo/estatico/exercicios/`: Resolvido 1 (Guia 11): teste de mesa de contadores, blocos static e this(...).
- [`Laboratorio`](src/modulo4_heranca_polimorfismo/estatico/exercicios/Laboratorio.java) em `modulo4_heranca_polimorfismo/estatico/exercicios/`: Resolvido 3 (Guia 11): o que é de classe, o que é de objeto, o que é constante.
- [`AppFixacao11`](src/modulo4_heranca_polimorfismo/app/AppFixacao11.java) em `modulo4_heranca_polimorfismo/app/`: exercícios de fixação (conferência das respostas).
- [`Placa`](src/modulo4_heranca_polimorfismo/estatico/exercicios/Placa.java) em `modulo4_heranca_polimorfismo/estatico/exercicios/`: Fixação 1 e 2 (Guia 11): contador de classe e contador de instância na mesma classe.
- [`Parametros`](src/modulo4_heranca_polimorfismo/estatico/exercicios/Parametros.java) em `modulo4_heranca_polimorfismo/estatico/exercicios/`: Fixação 3 (Guia 11): uma constante de compilação e uma constante lida em execução.
- [`ContaEmPassos`](src/modulo4_heranca_polimorfismo/estatico/exercicios/ContaEmPassos.java) em `modulo4_heranca_polimorfismo/estatico/exercicios/`: Fixação 4 (Guia 11): o contador avança de PASSO em PASSO.
- [`Painel`](src/modulo4_heranca_polimorfismo/estatico/exercicios/Painel.java) em `modulo4_heranca_polimorfismo/estatico/exercicios/`: Fixação 5 (Guia 11): estado de classe compartilhado por todos os objetos.
- [`ExperimentoBase`](src/modulo4_heranca_polimorfismo/estatico/exercicios/ExperimentoBase.java) em `modulo4_heranca_polimorfismo/estatico/exercicios/`: Fixação 6 (Guia 11): chamar método sobrescrevível no construtor.
- [`Calibrador`](src/modulo4_heranca_polimorfismo/estatico/exercicios/Calibrador.java) em `modulo4_heranca_polimorfismo/estatico/exercicios/`: Fixação 7 (Guia 11): uma única instância, criada na carga da classe.
- [`Medidas`](src/modulo4_heranca_polimorfismo/estatico/exercicios/Medidas.java) em `modulo4_heranca_polimorfismo/estatico/exercicios/`: Fixação 8 (Guia 11): resposta da refatoração; só o que depende do objeto continua de instância.
- [`AppExtras11`](src/modulo4_heranca_polimorfismo/app/AppExtras11.java) em `modulo4_heranca_polimorfismo/app/`: extras: import static e inicialização sob demanda.
- [`Alarme`](src/modulo4_heranca_polimorfismo/estatico/exercicios/Alarme.java) em `modulo4_heranca_polimorfismo/estatico/exercicios/`
- [`ExperimentoDerivado`](src/modulo4_heranca_polimorfismo/estatico/exercicios/ExperimentoDerivado.java) em `modulo4_heranca_polimorfismo/estatico/exercicios/`

<details><summary><b>Erros de propósito (não compilam; ficam fora da compilação)</b> (12)</summary>

- [`AvisoStaticPorInstancia`](src/modulo4_heranca_polimorfismo/estatico/erros/AvisoStaticPorInstancia.java) em `modulo4_heranca_polimorfismo/estatico/erros/`: AVISO INTENCIONAL (Guia 11, Etapa 2): compila, mas -Xlint:static avisa que o método static foi chamado por uma instância.
- [`ErroStaticAcessaInstancia`](src/modulo4_heranca_polimorfismo/estatico/erros/ErroStaticAcessaInstancia.java) em `modulo4_heranca_polimorfismo/estatico/erros/`: ERRO INTENCIONAL (Guia 11, Etapa 3): método static não tem this nem enxerga membros de instância.
- [`ErroAtribuirConstante`](src/modulo4_heranca_polimorfismo/estatico/erros/ErroAtribuirConstante.java) em `modulo4_heranca_polimorfismo/estatico/erros/`: ERRO INTENCIONAL (Guia 11, Etapa 4): final não admite uma segunda atribuição.
- [`ErroEstendeClasseFinal`](src/modulo4_heranca_polimorfismo/estatico/erros/ErroEstendeClasseFinal.java) em `modulo4_heranca_polimorfismo/estatico/erros/`: ERRO INTENCIONAL (Guia 11, Etapa 5): classe final não pode ser estendida.
- [`ErroFinalNaoInicializado`](src/modulo4_heranca_polimorfismo/estatico/erros/ErroFinalNaoInicializado.java) em `modulo4_heranca_polimorfismo/estatico/erros/`: ERRO INTENCIONAL (Guia 11, Etapa 5): todo caminho do construtor precisa atribuir o final uma única vez.
- [`ErroLambdaNaoFinal`](src/modulo4_heranca_polimorfismo/estatico/erros/ErroLambdaNaoFinal.java) em `modulo4_heranca_polimorfismo/estatico/erros/`: ERRO INTENCIONAL (Guia 11, Etapa 5): variável local usada em lambda precisa ser final ou efetivamente final.
- [`ErroParametroFinal`](src/modulo4_heranca_polimorfismo/estatico/erros/ErroParametroFinal.java) em `modulo4_heranca_polimorfismo/estatico/erros/`: ERRO INTENCIONAL (Guia 11, Etapa 5): parâmetro final não pode ser reatribuído dentro do método.
- [`ErroSobrescreveMetodoFinal`](src/modulo4_heranca_polimorfismo/estatico/erros/ErroSobrescreveMetodoFinal.java) em `modulo4_heranca_polimorfismo/estatico/erros/`: ERRO INTENCIONAL (Guia 11, Etapa 5): método final não pode ser sobrescrito.
- [`ErroBlocoNaoCompleta`](src/modulo4_heranca_polimorfismo/estatico/erros/ErroBlocoNaoCompleta.java) em `modulo4_heranca_polimorfismo/estatico/erros/`: ERRO INTENCIONAL (Guia 11, Etapa 6): um bloco static precisa poder terminar normalmente.
- [`ErroNaInicializacao`](src/modulo4_heranca_polimorfismo/estatico/erros/ErroNaInicializacao.java) em `modulo4_heranca_polimorfismo/estatico/erros/`: ERRO INTENCIONAL (Guia 11, Etapa 6): falha na inicialização da classe (compila, falha em execução).
- [`ErroReferenciaAdiante`](src/modulo4_heranca_polimorfismo/estatico/erros/ErroReferenciaAdiante.java) em `modulo4_heranca_polimorfismo/estatico/erros/`: ERRO INTENCIONAL (Guia 11, Etapa 6): um inicializador não pode ler, pelo nome simples, um campo declarado depois dele.
- [`ErrosResolvido2`](src/modulo4_heranca_polimorfismo/estatico/erros/ErrosResolvido2.java) em `modulo4_heranca_polimorfismo/estatico/erros/`: ERRO INTENCIONAL (Guia 11, Resolvido 2): linhas que compilam e linhas que não compilam.

</details>

<a id="guia-12"></a>
## Guia 12: Classes e métodos abstratos

**Programas (têm `main`, é só rodar)**

- [`AppContaGenerica`](src/modulo5_abstracao/app/AppContaGenerica.java) em `modulo5_abstracao/app/`: etapa 1: o problema. A ContaBancaria do Guia 10 NÃO é abstract, então o Java aceita uma conta "genérica".
- [`AppContasTarifadas`](src/modulo5_abstracao/app/AppContasTarifadas.java) em `modulo5_abstracao/app/`: etapa 3: contrato parcial. ContaTarifada traz cobrarTarifa() pronto e exige tarifaMensal() das filhas.
- [`AppEsquecimentoSilencioso`](src/modulo5_abstracao/app/AppEsquecimentoSilencioso.java) em `modulo5_abstracao/app/`: etapa 3: sem método abstrato, o esquecimento passa pelo compilador e vira dinheiro perdido.
- [`AppConstrucaoAbstrata`](src/modulo5_abstracao/app/AppConstrucaoAbstrata.java) em `modulo5_abstracao/app/`: etapa 4: construtores em classes abstratas.
- [`AppAnimais`](src/modulo5_abstracao/app/AppAnimais.java) em `modulo5_abstracao/app/`: etapa 5: tipo abstrato em variáveis, arrays e listas (versão sem Scanner de animal/Teste.java).
- [`Teste`](src/modulo5_abstracao/animal/Teste.java) em `modulo5_abstracao/animal/`
- [`AppAbstrata`](src/modulo5_abstracao/app/AppAbstrata.java) em `modulo5_abstracao/app/`: Aula 23: classe abstrata + polimorfismo.

**Classes usadas pelos programas**

- [`ContaTarifaSilenciosa`](src/modulo5_abstracao/abstrata/silencio/ContaTarifaSilenciosa.java) em `modulo5_abstracao/abstrata/silencio/`: etapa 3: o mesmo contrato SEM abstract. tarifaMensal() devolve um padrão que ninguém escolheu (zero), e o compilador não obriga as filhas a decidir.
- [`Equipamento`](src/modulo5_abstracao/abstrata/medicao/Equipamento.java) em `modulo5_abstracao/abstrata/medicao/`: etapa 4: a ordem em que campos e construtores executam numa cadeia de classes abstratas.
- [`Medidor`](src/modulo5_abstracao/abstrata/medicao/Medidor.java) em `modulo5_abstracao/abstrata/medicao/`: etapa 4. O construtor de uma classe abstrata roda quando uma filha concreta é criada.
- [`MedidorSeguro`](src/modulo5_abstracao/abstrata/medicao/MedidorSeguro.java) em `modulo5_abstracao/abstrata/medicao/`: Versão corrigida: o construtor só inicializa o que é dele. Quem usa o objeto é que chama descrever(), depois de a construção terminar.
- [`Pluviometro`](src/modulo5_abstracao/abstrata/medicao/Pluviometro.java) em `modulo5_abstracao/abstrata/medicao/`: Filha concreta do Medidor armadilhado: seus atributos ainda não existem quando descrever() é chamado.
- [`PluviometroSeguro`](src/modulo5_abstracao/abstrata/medicao/PluviometroSeguro.java) em `modulo5_abstracao/abstrata/medicao/`
- [`Sensor`](src/modulo5_abstracao/abstrata/medicao/Sensor.java) em `modulo5_abstracao/abstrata/medicao/`
- [`SensorDePh`](src/modulo5_abstracao/abstrata/medicao/SensorDePh.java) em `modulo5_abstracao/abstrata/medicao/`
- [`ContaEsquecida`](src/modulo5_abstracao/abstrata/silencio/ContaEsquecida.java) em `modulo5_abstracao/abstrata/silencio/`: Filha que "esqueceu" de sobrescrever tarifaMensal(): compila, roda e cobra zero para sempre.
- [`Animal`](src/modulo5_abstracao/animal/Animal.java) em `modulo5_abstracao/animal/`
- [`Cachorro`](src/modulo5_abstracao/animal/Cachorro.java) em `modulo5_abstracao/animal/`
- [`Gato`](src/modulo5_abstracao/animal/Gato.java) em `modulo5_abstracao/animal/`
- [`Papagaio`](src/modulo5_abstracao/animal/Papagaio.java) em `modulo5_abstracao/animal/`
- [`ContaBancaria`](src/modulo5_abstracao/conta/ContaBancaria.java) em `modulo5_abstracao/conta/`: Classe base do domínio bancário.
- [`ContaEspecial`](src/modulo5_abstracao/conta/ContaEspecial.java) em `modulo5_abstracao/conta/`: ContaEspecial herda tudo de ContaBancaria, mas sobrescreve sacar():
- [`ContaTarifaFixa`](src/modulo5_abstracao/conta/ContaTarifaFixa.java) em `modulo5_abstracao/conta/`: Concreta: cumpre o contrato de ContaTarifada com um valor fixo por mês.
- [`ContaTarifaPercentual`](src/modulo5_abstracao/conta/ContaTarifaPercentual.java) em `modulo5_abstracao/conta/`: Concreta: cumpre o contrato de ContaTarifada cobrando 0,5% do saldo.
- [`ContaTarifada`](src/modulo5_abstracao/conta/ContaTarifada.java) em `modulo5_abstracao/conta/`: Contrato PARCIAL (Guia 12): a classe é abstrata e estende outra classe abstrata.

**Exercícios (resolvidos, fixação e extras)**

- [`AvisoA`](src/modulo5_abstracao/abstrata/exercicios/AvisoA.java) em `modulo5_abstracao/abstrata/exercicios/`: resolvido 1: o construtor da superclasse chama texto(), sobrescrito pelas filhas.
- [`AppResolvidos12`](src/modulo5_abstracao/app/AppResolvidos12.java) em `modulo5_abstracao/app/`: exercícios resolvidos 1 a 3.
- [`Exame`](src/modulo5_abstracao/abstrata/exercicios/Exame.java) em `modulo5_abstracao/abstrata/exercicios/`: resolvido 2: o que é comum fica na classe abstrata; o que muda de exame para exame, abstrato.
- [`Tarefa`](src/modulo5_abstracao/abstrata/exercicios/Tarefa.java) em `modulo5_abstracao/abstrata/exercicios/`: resolvido 3: n = 3 métodos abstratos, e cada nível da cadeia cumpre um.
- [`Declaracoes`](src/modulo5_abstracao/abstrata/exercicios/Declaracoes.java) em `modulo5_abstracao/abstrata/exercicios/`: fixação 1: as declarações que o compilador aceita.
- [`Forma`](src/modulo5_abstracao/abstrata/exercicios/Forma.java) em `modulo5_abstracao/abstrata/exercicios/`: exercício de fixação 2.
- [`AppFixacao12`](src/modulo5_abstracao/app/AppFixacao12.java) em `modulo5_abstracao/app/`: exercícios de fixação 2, 4 e 6.
- [`Amostra`](src/modulo5_abstracao/abstrata/exercicios/Amostra.java) em `modulo5_abstracao/abstrata/exercicios/`: exercício de fixação 4 (resposta): modelagem de amostras de laboratório.
- [`ContaPacote`](src/modulo5_abstracao/abstrata/exercicios/ContaPacote.java) em `modulo5_abstracao/abstrata/exercicios/`: exercício de fixação 6 (resposta): tarifa de R$ 8,00 mais 0,1% do saldo.
- [`AppCompras`](src/modulo5_abstracao/app/AppCompras.java) em `modulo5_abstracao/app/`: Guia extra de UML: do diagrama de classes ao código (exercício de compras do Álvaro).
- [`AppExtras12`](src/modulo5_abstracao/app/AppExtras12.java) em `modulo5_abstracao/app/`: extras: subclasse anônima de uma classe abstrata (o construtor de Animal roda normalmente).
- [`AmostraDeAgua`](src/modulo5_abstracao/abstrata/exercicios/AmostraDeAgua.java) em `modulo5_abstracao/abstrata/exercicios/`
- [`AmostraDeSolo`](src/modulo5_abstracao/abstrata/exercicios/AmostraDeSolo.java) em `modulo5_abstracao/abstrata/exercicios/`
- [`AvisoAtribuido`](src/modulo5_abstracao/abstrata/exercicios/AvisoAtribuido.java) em `modulo5_abstracao/abstrata/exercicios/`: Atributo final atribuído no construtor: ainda não vale nada quando a superclasse o usa.
- [`AvisoConstante`](src/modulo5_abstracao/abstrata/exercicios/AvisoConstante.java) em `modulo5_abstracao/abstrata/exercicios/`: Atributo final inicializado com literal: é uma variável constante (JLS 4.12.4).
- [`AvisoNormal`](src/modulo5_abstracao/abstrata/exercicios/AvisoNormal.java) em `modulo5_abstracao/abstrata/exercicios/`: Atributo de instância comum, com inicializador.
- [`Circulo`](src/modulo5_abstracao/abstrata/exercicios/Circulo.java) em `modulo5_abstracao/abstrata/exercicios/`
- [`Cultura`](src/modulo5_abstracao/abstrata/exercicios/Cultura.java) em `modulo5_abstracao/abstrata/exercicios/`
- [`Hemograma`](src/modulo5_abstracao/abstrata/exercicios/Hemograma.java) em `modulo5_abstracao/abstrata/exercicios/`
- [`Quadrado`](src/modulo5_abstracao/abstrata/exercicios/Quadrado.java) em `modulo5_abstracao/abstrata/exercicios/`: Estende Retangulo (concreta) e só muda o nome: herda area() sem escrever nada.
- [`Retangulo`](src/modulo5_abstracao/abstrata/exercicios/Retangulo.java) em `modulo5_abstracao/abstrata/exercicios/`
- [`TarefaA`](src/modulo5_abstracao/abstrata/exercicios/TarefaA.java) em `modulo5_abstracao/abstrata/exercicios/`: Cumpre a() e continua abstrata: b() e c() ainda estão pendentes.
- [`TarefaAB`](src/modulo5_abstracao/abstrata/exercicios/TarefaAB.java) em `modulo5_abstracao/abstrata/exercicios/`: Cumpre também b() e continua abstrata: só c() está pendente.
- [`TarefaABC`](src/modulo5_abstracao/abstrata/exercicios/TarefaABC.java) em `modulo5_abstracao/abstrata/exercicios/`: Cumpre c(): nenhum método abstrato pendente, então pode ser concreta.

<details><summary><b>Erros de propósito (não compilam; ficam fora da compilação)</b> (12)</summary>

- [`ErroDeclaracoes12`](src/modulo5_abstracao/app/erros/ErroDeclaracoes12.java) em `modulo5_abstracao/app/erros/`: ERRO INTENCIONAL (Guia 12, fixação 1): três declarações que o compilador recusa.
- [`ErroFixacao3`](src/modulo5_abstracao/app/erros/ErroFixacao3.java) em `modulo5_abstracao/app/erros/`: ERRO INTENCIONAL (Guia 12, fixação 3): quantos erros o javac reporta?
- [`ErroAbstratoComCorpo`](src/modulo5_abstracao/app/erros/ErroAbstratoComCorpo.java) em `modulo5_abstracao/app/erros/`: ERRO INTENCIONAL (Guia 12): método abstract não tem corpo, e método concreto precisa ter.
- [`ErroAbstratoComModificador`](src/modulo5_abstracao/app/erros/ErroAbstratoComModificador.java) em `modulo5_abstracao/app/erros/`: ERRO INTENCIONAL (Guia 12): abstract não combina com private, static nem final.
- [`ErroArrayAbstratoVazio`](src/modulo5_abstracao/app/erros/ErroArrayAbstratoVazio.java) em `modulo5_abstracao/app/erros/`: ERRO INTENCIONAL (Guia 12): compila, mas falha na execução. new Animal[3] cria 3 referências null, nenhum Animal.
- [`ErroConstrutorAbstrato`](src/modulo5_abstracao/app/erros/ErroConstrutorAbstrato.java) em `modulo5_abstracao/app/erros/`: ERRO INTENCIONAL (Guia 12): construtor não pode ser abstract.
- [`ErroFilhaSemImplementar`](src/modulo5_abstracao/app/erros/ErroFilhaSemImplementar.java) em `modulo5_abstracao/app/erros/`: ERRO INTENCIONAL (Guia 12): filha concreta que não cumpre o contrato de Animal.
- [`ErroInstanciarAbstrata`](src/modulo5_abstracao/app/erros/ErroInstanciarAbstrata.java) em `modulo5_abstracao/app/erros/`: ERRO INTENCIONAL (Guia 12): classe abstract não pode ser instanciada.
- [`ErroMetodoAbstratoEmConcreta`](src/modulo5_abstracao/app/erros/ErroMetodoAbstratoEmConcreta.java) em `modulo5_abstracao/app/erros/`: ERRO INTENCIONAL (Guia 12): método abstract exige que a classe seja abstract.
- [`ErroMetodoSoDaFilha`](src/modulo5_abstracao/app/erros/ErroMetodoSoDaFilha.java) em `modulo5_abstracao/app/erros/`: ERRO INTENCIONAL (Guia 12): a variável do tipo abstrato só enxerga o contrato de Animal.
- [`ErroSemTarifaMensal`](src/modulo5_abstracao/app/erros/ErroSemTarifaMensal.java) em `modulo5_abstracao/app/erros/`: ERRO INTENCIONAL (Guia 12): a filha concreta de ContaTarifada precisa dar corpo a tarifaMensal().
- [`ErroSuperAbstrato`](src/modulo5_abstracao/app/erros/ErroSuperAbstrato.java) em `modulo5_abstracao/app/erros/`: ERRO INTENCIONAL (Guia 12): super.metodoAbstrato() não tem código para executar.

</details>

<a id="guia-13"></a>
## Guia 13: Interfaces

**Programas (têm `main`, é só rodar)**

- [`AppSemInterface`](src/modulo5_abstracao/app/AppSemInterface.java) em `modulo5_abstracao/app/`: etapa 1: o que fazemos SEM interface (por isso ela existe).
- [`AppInterface`](src/modulo5_abstracao/app/AppInterface.java) em `modulo5_abstracao/app/`: Aula 25: interface como contrato e como TIPO.
- [`AppMultiplasInterfaces`](src/modulo5_abstracao/app/AppMultiplasInterfaces.java) em `modulo5_abstracao/app/`: Aula 25: uma classe pode implementar várias interfaces.

**Classes usadas pelos programas**

- [`ContaCorrente`](src/modulo5_abstracao/conta/ContaCorrente.java) em `modulo5_abstracao/conta/`: Conta comum. Além de HERDAR de ContaBancaria (extends), ela IMPLEMENTA o contrato Tributavel (implements): herança e interface são coisas diferentes.
- [`Tributavel`](src/modulo5_abstracao/conta/Tributavel.java) em `modulo5_abstracao/conta/`: INTERFACE: um contrato de comportamento ("quem é Tributavel sabe calcular tributos"), sem dizer COMO. Qualquer classe pode assumir o contrato com...
- [`Imprimivel`](src/modulo5_abstracao/fiscal/Imprimivel.java) em `modulo5_abstracao/fiscal/`: Segunda interface do módulo: "quem é Imprimivel sabe se imprimir".
- [`NotaFiscal`](src/modulo5_abstracao/fiscal/NotaFiscal.java) em `modulo5_abstracao/fiscal/`: Implementa duas interfaces ao mesmo tempo: separadas por vírgula depois de "implements".
- [`SeguroDeVida`](src/modulo5_abstracao/seguro/SeguroDeVida.java) em `modulo5_abstracao/seguro/`: Classe SEM relação de herança com as contas. Só compartilha o contrato Tributavel.

**Exercícios (resolvidos, fixação e extras)**

- [`AppLigavel`](src/modulo5_abstracao/app/AppLigavel.java) em `modulo5_abstracao/app/`: exercício resolvido 1.
- [`Ligavel`](src/modulo5_abstracao/exercicios/Ligavel.java) em `modulo5_abstracao/exercicios/`: exercício resolvido 1: um contrato para coisas sem parentesco que se ligam e desligam.
- [`AppGeneralizacao`](src/modulo5_abstracao/app/AppGeneralizacao.java) em `modulo5_abstracao/app/`: exercício resolvido 3: o total de tributos de n contas é ALIQUOTA_PADRAO * (soma dos saldos).

<details><summary><b>Erros de propósito (não compilam; ficam fora da compilação)</b> (6)</summary>

- [`ErroAcessoMaisFraco`](src/modulo5_abstracao/app/erros/ErroAcessoMaisFraco.java) em `modulo5_abstracao/app/erros/`: ERRO INTENCIONAL (Guia 13): o método da interface é public; implementar sem public reduz a visibilidade.
- [`ErroConstante`](src/modulo5_abstracao/app/erros/ErroConstante.java) em `modulo5_abstracao/app/erros/`: ERRO INTENCIONAL (Guia 13): constante de interface é final.
- [`ErroForaDoContrato`](src/modulo5_abstracao/app/erros/ErroForaDoContrato.java) em `modulo5_abstracao/app/erros/`: ERRO INTENCIONAL (Guia 13): a variável do tipo da interface só enxerga o contrato.
- [`ErroInstanciarInterface`](src/modulo5_abstracao/app/erros/ErroInstanciarInterface.java) em `modulo5_abstracao/app/erros/`: ERRO INTENCIONAL (Guia 13): interface não pode ser instanciada.
- [`ErroNaoImplementa`](src/modulo5_abstracao/app/erros/ErroNaoImplementa.java) em `modulo5_abstracao/app/erros/`: ERRO INTENCIONAL (Guia 13): ContaEspecial não assinou o contrato Tributavel.
- [`ErroSemImplementar`](src/modulo5_abstracao/app/erros/ErroSemImplementar.java) em `modulo5_abstracao/app/erros/`: ERRO INTENCIONAL (Guia 13): a classe assina o contrato e não cumpre.

</details>

<a id="guia-14"></a>
## Guia 14: Classe abstrata × interface e UML

**Programas (têm `main`, é só rodar)**

- [`AppLambda`](src/modulo5_abstracao/app/AppLambda.java) em `modulo5_abstracao/app/`: etapa 5: a mesma ordem (por titular) escrita de três formas, e uma lambda para a nossa interface.
- [`AppComparator`](src/modulo5_abstracao/app/AppComparator.java) em `modulo5_abstracao/app/`: extra: ordem natural (Comparable) × ordem alternativa (Comparator).
- [`AppComparable`](src/modulo5_abstracao/app/AppComparable.java) em `modulo5_abstracao/app/`: Comparable e compareTo.
- [`AppConflitoDefault`](src/modulo5_abstracao/app/AppConflitoDefault.java) em `modulo5_abstracao/app/`: o mesmo objeto visto por duas interfaces; o resultado vem sempre da classe.
- [`AppDefault`](src/modulo5_abstracao/app/AppDefault.java) em `modulo5_abstracao/app/`: método default.
- [`AppEscolha`](src/modulo5_abstracao/app/AppEscolha.java) em `modulo5_abstracao/app/`: Aula 26: classe abstrata × interface, default e Comparable.

**Exercícios (resolvidos, fixação e extras)**

- [`PorTitular`](src/modulo5_abstracao/exercicios/PorTitular.java) em `modulo5_abstracao/exercicios/`: etapa 5: uma ordem alternativa, fora da classe, com Comparator.
- [`AppOrdenacao`](src/modulo5_abstracao/app/AppOrdenacao.java) em `modulo5_abstracao/app/`
- [`Aluno`](src/modulo5_abstracao/exercicios/Aluno.java) em `modulo5_abstracao/exercicios/`: resolvido 1: ordem natural pela nota, com desempate pelo nome.
- [`Base`](src/modulo5_abstracao/exercicios/Base.java) em `modulo5_abstracao/exercicios/`
- [`Boleto`](src/modulo5_abstracao/exercicios/Boleto.java) em `modulo5_abstracao/exercicios/`: duas interfaces trazem um default com a MESMA assinatura (descricao()).
- [`Documentavel`](src/modulo5_abstracao/exercicios/Documentavel.java) em `modulo5_abstracao/exercicios/`
- [`Filha`](src/modulo5_abstracao/exercicios/Filha.java) em `modulo5_abstracao/exercicios/`: regra "a classe vence". O método herdado de Base prevalece sobre o default.
- [`Identificavel`](src/modulo5_abstracao/exercicios/Identificavel.java) em `modulo5_abstracao/exercicios/`
- [`Imovel`](src/modulo5_abstracao/exercicios/Imovel.java) em `modulo5_abstracao/exercicios/`: uma classe pode SOBRESCREVER o método default herdado da interface.
- [`Lampada`](src/modulo5_abstracao/exercicios/Lampada.java) em `modulo5_abstracao/exercicios/`
- [`Produto`](src/modulo5_abstracao/exercicios/Produto.java) em `modulo5_abstracao/exercicios/`: segundo exemplo de Comparable, com ordem natural pelo preço.
- [`Ventilador`](src/modulo5_abstracao/exercicios/Ventilador.java) em `modulo5_abstracao/exercicios/`

<details><summary><b>Erros de propósito (não compilam; ficam fora da compilação)</b> (4)</summary>

- [`ErroLambdaSemInterfaceFuncional`](src/modulo5_abstracao/app/erros/ErroLambdaSemInterfaceFuncional.java) em `modulo5_abstracao/app/erros/`: ERRO INTENCIONAL (Guia 14, etapa 5): Ligavel tem DOIS métodos abstratos (ligar e desligar), então não é uma interface funcional e não aceita uma...
- [`ErroConflitoDefault`](src/modulo5_abstracao/app/erros/ErroConflitoDefault.java) em `modulo5_abstracao/app/erros/`: ERRO INTENCIONAL (Guia 14): duas interfaces com default descricao(); a classe precisa sobrescrever.
- [`ErroLambdaSubtracaoFloat`](src/modulo5_abstracao/app/erros/ErroLambdaSubtracaoFloat.java) em `modulo5_abstracao/app/erros/`: ERRO INTENCIONAL (Guia 14, exercício 10): compare deve devolver int, e a subtração de float dá float.
- [`ErroNaoComparable`](src/modulo5_abstracao/app/erros/ErroNaoComparable.java) em `modulo5_abstracao/app/erros/`: ERRO INTENCIONAL (Guia 14): compila, mas falha na execução (ClassCastException)

</details>

**Classes de outros guias que este guia também usa**

- [`ContaBancaria`](src/modulo5_abstracao/conta/ContaBancaria.java) (Guia 12) em `modulo5_abstracao/conta/`: Classe base do domínio bancário.
- [`Tributavel`](src/modulo5_abstracao/conta/Tributavel.java) (Guia 13) em `modulo5_abstracao/conta/`: INTERFACE: um contrato de comportamento ("quem é Tributavel sabe calcular tributos"), sem dizer COMO. Qualquer classe pode assumir o contrato com...

<a id="guia-15"></a>
## Guia 15: Collections I: `List`, `ArrayList` e genéricos

**Programas (têm `main`, é só rodar)**

- [`AppCapacidade`](src/modulo6_dados_excecoes_io/app/AppCapacidade.java) em `modulo6_dados_excecoes_io/app/`: etapa 1: espia o array interno do ArrayList (campo privado elementData) e mostra a capacidade.
- [`AppLimiteArray`](src/modulo6_dados_excecoes_io/app/AppLimiteArray.java) em `modulo6_dados_excecoes_io/app/`: etapa 1: o tamanho do array é fixo; "crescer" e "remover" dão trabalho.
- [`AppArrayList`](src/modulo6_dados_excecoes_io/app/AppArrayList.java) em `modulo6_dados_excecoes_io/app/`: etapa 2: operações básicas de ArrayList.
- [`AppGenericos`](src/modulo6_dados_excecoes_io/app/AppGenericos.java) em `modulo6_dados_excecoes_io/app/`: etapa 3: genéricos no nível de uso. O tipo entre < > é verificado na COMPILAÇÃO.
- [`AppWrappers`](src/modulo6_dados_excecoes_io/app/AppWrappers.java) em `modulo6_dados_excecoes_io/app/`: etapa 4: tipos primitivos não entram em coleção; entram os wrappers (boxing automático).
- [`AppInterfaceList`](src/modulo6_dados_excecoes_io/app/AppInterfaceList.java) em `modulo6_dados_excecoes_io/app/`: etapa 5: declarar pela interface (List) e instanciar a classe (ArrayList).
- [`AppPolimorfismoLista`](src/modulo6_dados_excecoes_io/app/AppPolimorfismoLista.java) em `modulo6_dados_excecoes_io/app/`: etapa 6: for-each e polimorfismo dentro da coleção.
- [`AppRemocao`](src/modulo6_dados_excecoes_io/app/AppRemocao.java) em `modulo6_dados_excecoes_io/app/`: etapa 7: remover elementos durante o percurso. Aqui, só as formas que funcionam e as que falham em silêncio; a que lança exceção está em...
- [`AppOrdenacaoLista`](src/modulo6_dados_excecoes_io/app/AppOrdenacaoLista.java) em `modulo6_dados_excecoes_io/app/`: etapa 8: Collections.sort usa o Comparable que ContaBancaria ganhou no Guia 14.
- [`AppEncapsulamentoLista`](src/modulo6_dados_excecoes_io/app/AppEncapsulamentoLista.java) em `modulo6_dados_excecoes_io/app/`: extra: uma lista dentro de uma classe e o encapsulamento (Guia 6).
- [`AppBancoEmLista`](src/modulo6_dados_excecoes_io/app/AppBancoEmLista.java) em `modulo6_dados_excecoes_io/app/`: objetivo do guia: uma lista de contas de tipos diferentes, declarada pela interface, percorrida com for-each (polimorfismo), filtrada com removeIf...

**Classes usadas pelos programas**

- [`Estoque`](src/modulo6_dados_excecoes_io/colecoes/estoque/Estoque.java) em `modulo6_dados_excecoes_io/colecoes/estoque/`: Estoque que guarda os produtos em uma List (declarada pela interface) e protege a lista:
- [`EstoqueVazando`](src/modulo6_dados_excecoes_io/colecoes/estoque/EstoqueVazando.java) em `modulo6_dados_excecoes_io/colecoes/estoque/`: Versão ERRADA de propósito: o getter devolve a própria lista e quebra o encapsulamento.
- [`Produto`](src/modulo6_dados_excecoes_io/colecoes/estoque/Produto.java) em `modulo6_dados_excecoes_io/colecoes/estoque/`: Produto do projeto gerenciamento-estoque, agora para guardar em listas.
- [`BancoSeguro`](src/modulo6_dados_excecoes_io/excecoes/conta/BancoSeguro.java) em `modulo6_dados_excecoes_io/excecoes/conta/`: Banco que guarda as contas em uma List (Guia 15) e usa exceções no lugar de null e de boolean.

**Exercícios (resolvidos, fixação e extras)**

- [`AppResolvidos15`](src/modulo6_dados_excecoes_io/app/AppResolvidos15.java) em `modulo6_dados_excecoes_io/app/`
- [`AppFixacao15`](src/modulo6_dados_excecoes_io/app/AppFixacao15.java) em `modulo6_dados_excecoes_io/app/`: exercícios de fixação (as respostas no Apêndice B foram conferidas por este programa).
- [`AppExtras15`](src/modulo6_dados_excecoes_io/app/AppExtras15.java) em `modulo6_dados_excecoes_io/app/`: complementar: visões e cópias de listas.
- [`ListaDeInteiros`](src/modulo6_dados_excecoes_io/colecoes/exercicios/ListaDeInteiros.java) em `modulo6_dados_excecoes_io/colecoes/exercicios/`: Uma lista de inteiros "feita à mão" sobre um array que cresce.

<details><summary><b>Erros de propósito (não compilam; ficam fora da compilação)</b> (14)</summary>

- [`ErroFixacao2`](src/modulo6_dados_excecoes_io/app/erros/ErroFixacao2.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 15, fixação 2): as declarações recusadas do exercício, uma por linha.
- [`ErroArrayCheio`](src/modulo6_dados_excecoes_io/app/erros/ErroArrayCheio.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 15): compila, mas falha na execução. O array tem 3 posições (0, 1 e 2).
- [`ErroIndiceLista`](src/modulo6_dados_excecoes_io/app/erros/ErroIndiceLista.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 15): índice fora de 0..size()-1 em uma lista com 3 elementos.
- [`ErroInstanciarList`](src/modulo6_dados_excecoes_io/app/erros/ErroInstanciarList.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 15): List é uma interface; não se instancia com new.
- [`ErroInvarianciaDeLista`](src/modulo6_dados_excecoes_io/app/erros/ErroInvarianciaDeLista.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 15): List<String> NÃO é um List<Object>, embora String seja um Object.
- [`ErroListaDePrimitivo`](src/modulo6_dados_excecoes_io/app/erros/ErroListaDePrimitivo.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 15): tipo primitivo como argumento de tipo.
- [`ErroListaImutavel`](src/modulo6_dados_excecoes_io/app/erros/ErroListaImutavel.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 15): List.of devolve uma lista imutável.
- [`ErroRemoverNoForEach`](src/modulo6_dados_excecoes_io/app/erros/ErroRemoverNoForEach.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 15): remover da lista dentro do for-each.
- [`ErroSortNaoComparable`](src/modulo6_dados_excecoes_io/app/erros/ErroSortNaoComparable.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 15): Livro não implementa Comparable, e Collections.sort exige isso EM COMPILAÇÃO.
- [`ErroTipoBruto`](src/modulo6_dados_excecoes_io/app/erros/ErroTipoBruto.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 15): tipo bruto (raw type), sem <T>. Compila com avisos e falha na execução.
- [`ErroTipoBrutoAvisos`](src/modulo6_dados_excecoes_io/app/erros/ErroTipoBrutoAvisos.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 15): o mesmo tipo bruto, SEM @SuppressWarnings, para ler os avisos de -Xlint:all.
- [`ErroTipoDaLista`](src/modulo6_dados_excecoes_io/app/erros/ErroTipoDaLista.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 15): o tipo entre < > é verificado em compilação.
- [`ErroUnboxingNulo`](src/modulo6_dados_excecoes_io/app/erros/ErroUnboxingNulo.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 15): unboxing de null lança NullPointerException.
- [`ErroWrapperErrado`](src/modulo6_dados_excecoes_io/app/erros/ErroWrapperErrado.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 15): boxing converte int em Integer, e Integer não é Double.

</details>

<a id="guia-16"></a>
## Guia 16: Collections II: `Map` e `Set`

**Programas (têm `main`, é só rodar)**

- [`AppBuscaLinear`](src/modulo6_dados_excecoes_io/app/AppBuscaLinear.java) em `modulo6_dados_excecoes_io/app/`: etapa 1: buscar uma conta pelo número em uma List examina as contas uma a uma.
- [`AppMapa`](src/modulo6_dados_excecoes_io/app/AppMapa.java) em `modulo6_dados_excecoes_io/app/`: etapa 2: as operações básicas de um HashMap<Integer, ContaBancaria>.
- [`AppPercurso`](src/modulo6_dados_excecoes_io/app/AppPercurso.java) em `modulo6_dados_excecoes_io/app/`: etapa 3: três formas de percorrer um Map e a contagem de palavras com merge.
- [`AppConjuntos`](src/modulo6_dados_excecoes_io/app/AppConjuntos.java) em `modulo6_dados_excecoes_io/app/`: etapa 4: Set elimina repetidos; operações de conjunto com addAll, retainAll e removeAll.
- [`AppHash`](src/modulo6_dados_excecoes_io/app/AppHash.java) em `modulo6_dados_excecoes_io/app/`: etapa 5: o que equals e hashCode têm a ver com HashSet e HashMap.
- [`AppOrdem`](src/modulo6_dados_excecoes_io/app/AppOrdem.java) em `modulo6_dados_excecoes_io/app/`: etapa 6: a ordem de percurso de HashMap, LinkedHashMap e TreeMap, e o TreeSet.
- [`AppBancoEmMapa`](src/modulo6_dados_excecoes_io/app/AppBancoEmMapa.java) em `modulo6_dados_excecoes_io/app/`: objetivo do guia: um banco que acha a conta pelo número (Map), recusa número repetido e lista as contas em ordem de número (TreeMap).

**Classes usadas pelos programas**

- [`Banco`](src/modulo6_dados_excecoes_io/colecoes/banco/Banco.java) em `modulo6_dados_excecoes_io/colecoes/banco/`: Banco que guarda as contas em um Map: o número da conta é a CHAVE e a conta é o VALOR.
- [`BancoEmLista`](src/modulo6_dados_excecoes_io/colecoes/banco/BancoEmLista.java) em `modulo6_dados_excecoes_io/colecoes/banco/`: Versão do banco com List, só para comparar: a busca por número percorre a lista e conta quantas contas precisou examinar.
- [`ChaveContada`](src/modulo6_dados_excecoes_io/colecoes/hash/ChaveContada.java) em `modulo6_dados_excecoes_io/colecoes/hash/`: Chave inteira que conta quantas vezes equals e hashCode foram chamados (contadores estáticos), para comparar o custo de contains em uma List e em...
- [`ProdutoMutavel`](src/modulo6_dados_excecoes_io/colecoes/hash/ProdutoMutavel.java) em `modulo6_dados_excecoes_io/colecoes/hash/`: equals e hashCode dependem de um atributo MUTÁVEL (o nome). Se o nome muda depois de o objeto entrar em um HashSet, o objeto fica "perdido" no...
- [`ProdutoSemHash`](src/modulo6_dados_excecoes_io/colecoes/hash/ProdutoSemHash.java) em `modulo6_dados_excecoes_io/colecoes/hash/`: ERRO CLÁSSICO, mas que compila: redefine equals (igualdade pelo código) e esquece o hashCode.
- [`TabelaHashDidatica`](src/modulo6_dados_excecoes_io/colecoes/hash/TabelaHashDidatica.java) em `modulo6_dados_excecoes_io/colecoes/hash/`: Conjunto de Strings com tabela de hash em miniatura (baldes com listas, sem redimensionar), só para mostrar o mecanismo: hashCode -> índice do...

**Exercícios (resolvidos, fixação e extras)**

- [`AppResolvidos16`](src/modulo6_dados_excecoes_io/app/AppResolvidos16.java) em `modulo6_dados_excecoes_io/app/`
- [`ChaveColidente`](src/modulo6_dados_excecoes_io/colecoes/exercicios/ChaveColidente.java) em `modulo6_dados_excecoes_io/colecoes/exercicios/`: Conta as chamadas a equals para medir o custo (Guia 16, resolvido 3).
- [`AppFixacao16`](src/modulo6_dados_excecoes_io/app/AppFixacao16.java) em `modulo6_dados_excecoes_io/app/`: respostas executáveis dos exercícios de fixação (os que dependem de execução).
- [`AppExtras16`](src/modulo6_dados_excecoes_io/app/AppExtras16.java) em `modulo6_dados_excecoes_io/app/`: extras: ordenar um Map pelos valores e a ordem alfabética com acentos.
- [`PontoHashParcial`](src/modulo6_dados_excecoes_io/colecoes/exercicios/PontoHashParcial.java) em `modulo6_dados_excecoes_io/colecoes/exercicios/`: equals usa x e y; hashCode usa só x. É CORRETO (iguais têm o mesmo hash), embora gere mais colisões.
- [`PontoHashViolado`](src/modulo6_dados_excecoes_io/colecoes/exercicios/PontoHashViolado.java) em `modulo6_dados_excecoes_io/colecoes/exercicios/`: equals compara só x; hashCode usa x e y. VIOLA o contrato: dois pontos "iguais" podem ter hashes diferentes.

**Testes JUnit**

- [`BancoTest`](src/modulo7_testes/colecoes/BancoTest.java) em `modulo7_testes/colecoes/`: O Banco do Guia 16: um Map<número, conta>. Os números de conta vêm do contador static, então os testes os leem das contas.
- [`ProdutoTest`](src/modulo7_testes/colecoes/ProdutoTest.java) em `modulo7_testes/colecoes/`: O contrato de equals/hashCode (Guia 16) escrito como testes.

<details><summary><b>Erros de propósito (não compilam; ficam fora da compilação)</b> (7)</summary>

- [`ErroChaveNulaTreeMap`](src/modulo6_dados_excecoes_io/app/erros/ErroChaveNulaTreeMap.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 16): o TreeMap compara as chaves, e comparar null lança NullPointerException.
- [`ErroIndiceEmSet`](src/modulo6_dados_excecoes_io/app/erros/ErroIndiceEmSet.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 16): Set não tem posição, então não existe get(int).
- [`ErroMapaChaveRepetida`](src/modulo6_dados_excecoes_io/app/erros/ErroMapaChaveRepetida.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 16): Map.of recusa chaves repetidas na própria criação.
- [`ErroMapaDePrimitivo`](src/modulo6_dados_excecoes_io/app/erros/ErroMapaDePrimitivo.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 16): o parâmetro de tipo de um Map também exige tipo de referência.
- [`ErroMapaImutavel`](src/modulo6_dados_excecoes_io/app/erros/ErroMapaImutavel.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 16): Map.of devolve um mapa imutável.
- [`ErroRemoverNoForEachMapa`](src/modulo6_dados_excecoes_io/app/erros/ErroRemoverNoForEachMapa.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 16): remover do mapa enquanto se percorre keySet() com for-each.
- [`ErroTreeSetNaoComparable`](src/modulo6_dados_excecoes_io/app/erros/ErroTreeSetNaoComparable.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 16): compila, mas o TreeSet precisa comparar os elementos e Livro não é Comparable.

</details>

<a id="guia-17"></a>
## Guia 17: Exceções

**Programas (têm `main`, é só rodar)**

- [`AppHierarquiaExcecoes`](src/modulo6_dados_excecoes_io/app/AppHierarquiaExcecoes.java) em `modulo6_dados_excecoes_io/app/`: etapa 2: a hierarquia de Throwable e a classificação em verificada ou não verificada.
- [`AppMetodosThrowable`](src/modulo6_dados_excecoes_io/app/AppMetodosThrowable.java) em `modulo6_dados_excecoes_io/app/`: etapa 2: o que um Throwable sabe dizer sobre si mesmo.
- [`AppMenu`](src/modulo6_dados_excecoes_io/app/AppMenu.java) em `modulo6_dados_excecoes_io/app/`: etapa 3: um menu que não encerra quando a entrada é inválida.
- [`AppMultiCatch`](src/modulo6_dados_excecoes_io/app/AppMultiCatch.java) em `modulo6_dados_excecoes_io/app/`: etapa 3: vários catch, a ordem do mais específico para o mais genérico, e o multi-catch.
- [`AppFinally`](src/modulo6_dados_excecoes_io/app/AppFinally.java) em `modulo6_dados_excecoes_io/app/`: etapa 4: o bloco finally.
- [`AppRecursos`](src/modulo6_dados_excecoes_io/app/AppRecursos.java) em `modulo6_dados_excecoes_io/app/`: etapa 4: try-with-resources no lugar de try/finally.
- [`AppPropagacao`](src/modulo6_dados_excecoes_io/app/AppPropagacao.java) em `modulo6_dados_excecoes_io/app/`: etapa 5: a exceção sobe a pilha de chamadas até achar um catch (desempilhamento).
- [`AppSaque`](src/modulo6_dados_excecoes_io/app/AppSaque.java) em `modulo6_dados_excecoes_io/app/`: etapa 5: throw dentro do método, throws na assinatura, catch em quem sabe o que fazer.
- [`AppSaqueIgnorado`](src/modulo6_dados_excecoes_io/app/AppSaqueIgnorado.java) em `modulo6_dados_excecoes_io/app/`: etapa 5: o problema do boolean + println (ContaBancaria do módulo 5). Nada obriga a olhar o resultado.
- [`AppEncadeamento`](src/modulo6_dados_excecoes_io/app/AppEncadeamento.java) em `modulo6_dados_excecoes_io/app/`: etapa 6: encadear a causa original ao traduzir uma exceção de baixo nível para uma do domínio.
- [`AppPraticas`](src/modulo6_dados_excecoes_io/app/AppPraticas.java) em `modulo6_dados_excecoes_io/app/`: etapa 7: maus hábitos e as suas correções.
- [`AppBancoComExcecoes`](src/modulo6_dados_excecoes_io/app/AppBancoComExcecoes.java) em `modulo6_dados_excecoes_io/app/`: objetivo do guia: um laço de comandos que não encerra com entrada inválida e trata cada falha do modo certo.

**Classes usadas pelos programas**

- [`BancoException`](src/modulo6_dados_excecoes_io/excecoes/conta/BancoException.java) em `modulo6_dados_excecoes_io/excecoes/conta/`: Raiz das exceções do domínio bancário. É VERIFICADA (estende Exception, não RuntimeException):
- [`ContaInexistenteException`](src/modulo6_dados_excecoes_io/excecoes/conta/ContaInexistenteException.java) em `modulo6_dados_excecoes_io/excecoes/conta/`: Não existe conta com o número pedido.
- [`ContaSegura`](src/modulo6_dados_excecoes_io/excecoes/conta/ContaSegura.java) em `modulo6_dados_excecoes_io/excecoes/conta/`: Conta cujas operações NÃO devolvem boolean nem imprimem: quando não podem ser feitas, lançam exceção.
- [`SaldoInsuficienteException`](src/modulo6_dados_excecoes_io/excecoes/conta/SaldoInsuficienteException.java) em `modulo6_dados_excecoes_io/excecoes/conta/`: O saque pede mais do que o saldo. Guarda os valores para que o chamador possa reagir (ex.: oferecer o saldo).
- [`Cadeia`](src/modulo6_dados_excecoes_io/excecoes/pilha/Cadeia.java) em `modulo6_dados_excecoes_io/excecoes/pilha/`: Três métodos encadeados (relatorio -> media -> dividir) para ler uma pilha de chamadas.
- [`Recurso`](src/modulo6_dados_excecoes_io/excecoes/recursos/Recurso.java) em `modulo6_dados_excecoes_io/excecoes/recursos/`: Recurso didático que conta a sua própria vida (abrindo, usando, fechando).
- [`ArquivoInvalidoException`](src/modulo6_dados_excecoes_io/persistencia/conta/ArquivoInvalidoException.java) em `modulo6_dados_excecoes_io/persistencia/conta/`: e ENCADEIA a causa (NumberFormatException, IllegalArgumentException...), como no Guia 17.

**Exercícios (resolvidos, fixação e extras)**

- [`AppResolvidos17`](src/modulo6_dados_excecoes_io/app/AppResolvidos17.java) em `modulo6_dados_excecoes_io/app/`
- [`LeituraForaDaFaixaException`](src/modulo6_dados_excecoes_io/excecoes/exercicios/LeituraForaDaFaixaException.java) em `modulo6_dados_excecoes_io/excecoes/exercicios/`: Resolvido 1 (Guia 17): a leitura do sensor saiu da faixa. VERIFICADA: o chamador deve decidir (descartar, repetir).
- [`SensorDeEstufa`](src/modulo6_dados_excecoes_io/excecoes/exercicios/SensorDeEstufa.java) em `modulo6_dados_excecoes_io/excecoes/exercicios/`: Resolvido 1 (Guia 17): sensor de temperatura que só aceita leituras na faixa de funcionamento.
- [`AppFixacao17`](src/modulo6_dados_excecoes_io/app/AppFixacao17.java) em `modulo6_dados_excecoes_io/app/`: exercícios de fixação.
- [`LeitorRuim`](src/modulo6_dados_excecoes_io/excecoes/exercicios/LeitorRuim.java) em `modulo6_dados_excecoes_io/excecoes/exercicios/`: Fixação 4 (Guia 17): quatro maus hábitos de tratamento de exceções, para o aluno achar e corrigir.
- [`Matematica`](src/modulo6_dados_excecoes_io/excecoes/exercicios/Matematica.java) em `modulo6_dados_excecoes_io/excecoes/exercicios/`: Fixação 5 (Guia 17): funções com domínio restrito. A exceção é o modo de dizer "x não pertence ao domínio".
- [`Entrada`](src/modulo6_dados_excecoes_io/excecoes/exercicios/Entrada.java) em `modulo6_dados_excecoes_io/excecoes/exercicios/`: Fixação 6 (Guia 17): leitura de inteiro validada, que repete até o usuário acertar.
- [`Almoxarifado`](src/modulo6_dados_excecoes_io/excecoes/exercicios/almoxarifado/Almoxarifado.java) em `modulo6_dados_excecoes_io/excecoes/exercicios/almoxarifado/`: Fixação 7 (Guia 17): estoque de materiais de laboratório, com falhas modeladas como exceções verificadas.
- [`AlmoxarifadoException`](src/modulo6_dados_excecoes_io/excecoes/exercicios/almoxarifado/AlmoxarifadoException.java) em `modulo6_dados_excecoes_io/excecoes/exercicios/almoxarifado/`: Fixação 7 (Guia 17): raiz verificada das falhas do almoxarifado.
- [`AppExtras17`](src/modulo6_dados_excecoes_io/app/AppExtras17.java) em `modulo6_dados_excecoes_io/app/`: extras (assert, validação com Objects e manipulador global de exceções).
- [`ItemInexistenteException`](src/modulo6_dados_excecoes_io/excecoes/exercicios/almoxarifado/ItemInexistenteException.java) em `modulo6_dados_excecoes_io/excecoes/exercicios/almoxarifado/`
- [`QuantidadeInsuficienteException`](src/modulo6_dados_excecoes_io/excecoes/exercicios/almoxarifado/QuantidadeInsuficienteException.java) em `modulo6_dados_excecoes_io/excecoes/exercicios/almoxarifado/`

**Testes JUnit**

- [`ContaSeguraTest`](src/modulo7_testes/conta/ContaSeguraTest.java) em `modulo7_testes/conta/`: A conta do Guia 17: no lugar de boolean e de impressão, ela lança exceções.

<details><summary><b>Erros de propósito (não compilam; ficam fora da compilação)</b> (16)</summary>

- [`ErroCatchInalcancavel`](src/modulo6_dados_excecoes_io/app/erros/ErroCatchInalcancavel.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 17): catch genérico antes do específico.
- [`ErroCatchNuncaLancada`](src/modulo6_dados_excecoes_io/app/erros/ErroCatchNuncaLancada.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 17): catch de exceção verificada que o try nunca lança.
- [`ErroCatchSemRelacao`](src/modulo6_dados_excecoes_io/app/erros/ErroCatchSemRelacao.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 17): multi-catch com tipos em relação de herança.
- [`ErroChecadaNaoTratada`](src/modulo6_dados_excecoes_io/app/erros/ErroChecadaNaoTratada.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 17): exceção verificada que nem é tratada nem declarada.
- [`ErroClassCast`](src/modulo6_dados_excecoes_io/app/erros/ErroClassCast.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 17): conversão (cast) para um tipo que o objeto não é.
- [`ErroCodigoInalcancavel`](src/modulo6_dados_excecoes_io/app/erros/ErroCodigoInalcancavel.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 17): comando depois de um throw.
- [`ErroIndiceArray`](src/modulo6_dados_excecoes_io/app/erros/ErroIndiceArray.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 17): índice fora dos limites do array.
- [`ErroMenuSemTratamento`](src/modulo6_dados_excecoes_io/app/erros/ErroMenuSemTratamento.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 17): menu sem try/catch. A primeira entrada inválida derruba o programa.
- [`ErroNaoThrowable`](src/modulo6_dados_excecoes_io/app/erros/ErroNaoThrowable.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 17): só objetos Throwable podem ser lançados.
- [`ErroNullPointer`](src/modulo6_dados_excecoes_io/app/erros/ErroNullPointer.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 17): chamar método em referência null.
- [`ErroNumberFormat`](src/modulo6_dados_excecoes_io/app/erros/ErroNumberFormat.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 17): converter um texto que não é número.
- [`ErroPilhaDeChamadas`](src/modulo6_dados_excecoes_io/app/erros/ErroPilhaDeChamadas.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 17): divisão inteira por zero, três métodos abaixo do main. O rastro mostra a pilha.
- [`ErroPilhaEsgotada`](src/modulo6_dados_excecoes_io/app/erros/ErroPilhaEsgotada.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 17): recursão sem caso-base. É um Error, não uma Exception.
- [`ErroRecursoNaoFechavel`](src/modulo6_dados_excecoes_io/app/erros/ErroRecursoNaoFechavel.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 17): try-with-resources exige AutoCloseable.
- [`ErroSobrescritaThrows`](src/modulo6_dados_excecoes_io/app/erros/ErroSobrescritaThrows.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 17): a sobrescrita não pode declarar exceção verificada mais ampla que a do método herdado.
- [`ErroThrowSemThrows`](src/modulo6_dados_excecoes_io/app/erros/ErroThrowSemThrows.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 17): throw de exceção verificada em método sem throws.

</details>

**Classes de outros guias que este guia também usa**

- [`BancoSeguro`](src/modulo6_dados_excecoes_io/excecoes/conta/BancoSeguro.java) (Guia 15) em `modulo6_dados_excecoes_io/excecoes/conta/`: Banco que guarda as contas em uma List (Guia 15) e usa exceções no lugar de null e de boolean.

<a id="guia-18"></a>
## Guia 18: Persistência em `.txt`

**Programas (têm `main`, é só rodar)**

- [`AppCaminhos`](src/modulo6_dados_excecoes_io/app/AppCaminhos.java) em `modulo6_dados_excecoes_io/app/`: etapa 1: Path descreve um caminho; não abre nem cria nada.
- [`AppCodificacao`](src/modulo6_dados_excecoes_io/app/AppCodificacao.java) em `modulo6_dados_excecoes_io/app/`: etapa 1: um arquivo de texto guarda BYTES; a codificação (charset) diz como virar caracteres.
- [`AppAberturaDoArquivo`](src/modulo6_dados_excecoes_io/app/AppAberturaDoArquivo.java) em `modulo6_dados_excecoes_io/app/`: etapa 2: as opções de abertura mudam o que acontece com um arquivo que já existe.
- [`AppEscritaBuffer`](src/modulo6_dados_excecoes_io/app/AppEscritaBuffer.java) em `modulo6_dados_excecoes_io/app/`: etapa 2: BufferedWriter dentro de um try-with-resources.
- [`AppEscritaSimples`](src/modulo6_dados_excecoes_io/app/AppEscritaSimples.java) em `modulo6_dados_excecoes_io/app/`: etapa 2: a escrita mais curta, Files.writeString e Files.write.
- [`AppModoAntigo`](src/modulo6_dados_excecoes_io/app/AppModoAntigo.java) em `modulo6_dados_excecoes_io/app/`: etapa 2: o mesmo caminho com as classes de java.io, que aparecem em muito código por aí.
- [`AppFormato`](src/modulo6_dados_excecoes_io/app/AppFormato.java) em `modulo6_dados_excecoes_io/app/`: etapa 3: cada conta vira uma linha; o primeiro campo diz o tipo.
- [`AppLocale`](src/modulo6_dados_excecoes_io/app/AppLocale.java) em `modulo6_dados_excecoes_io/app/`: etapa 3: o texto de um número depende do Locale; o arquivo não pode depender da máquina.
- [`AppExcecoesDeArquivo`](src/modulo6_dados_excecoes_io/app/AppExcecoesDeArquivo.java) em `modulo6_dados_excecoes_io/app/`: etapa 4: as exceções de arquivo são IOException (verificada), em uma hierarquia própria.
- [`AppLeituraComBuffer`](src/modulo6_dados_excecoes_io/app/AppLeituraComBuffer.java) em `modulo6_dados_excecoes_io/app/`: etapa 4: BufferedReader e readLine() em laço até null (uma linha na memória de cada vez).
- [`AppLeituraSimples`](src/modulo6_dados_excecoes_io/app/AppLeituraSimples.java) em `modulo6_dados_excecoes_io/app/`: etapa 4: ler o arquivo inteiro de uma vez (readString e readAllLines).
- [`AppSplit`](src/modulo6_dados_excecoes_io/app/AppSplit.java) em `modulo6_dados_excecoes_io/app/`: etapa 4: String.split e as armadilhas dos campos vazios e dos caracteres especiais.
- [`AppArquivoCorrompido`](src/modulo6_dados_excecoes_io/app/AppArquivoCorrompido.java) em `modulo6_dados_excecoes_io/app/`: etapa 5: o que acontece quando o conteúdo não segue o formato.
- [`AppReconstrucao`](src/modulo6_dados_excecoes_io/app/AppReconstrucao.java) em `modulo6_dados_excecoes_io/app/`: etapa 5: do arquivo de volta para objetos; cada linha vira o TIPO certo.
- [`AppSalvarIngenuo`](src/modulo6_dados_excecoes_io/app/AppSalvarIngenuo.java) em `modulo6_dados_excecoes_io/app/`: etapa 6: salvar por cima do arquivo definitivo perde dados quando algo falha no meio.
- [`AppBancoPersistente`](src/modulo6_dados_excecoes_io/app/AppBancoPersistente.java) em `modulo6_dados_excecoes_io/app/`: objetivo do guia: carregar as contas ao iniciar e salvar ao sair.
- [`AppSemPersistencia`](src/modulo6_dados_excecoes_io/app/AppSemPersistencia.java) em `modulo6_dados_excecoes_io/app/`: "Onde paramos": a lista de contas só existe enquanto o programa roda.

**Classes usadas pelos programas**

- [`RepositorioIngenuo`](src/modulo6_dados_excecoes_io/persistencia/conta/RepositorioIngenuo.java) em `modulo6_dados_excecoes_io/persistencia/conta/`: VERSÃO DIDÁTICA COM DEFEITO (Guia 18, Etapa 6): abre o arquivo definitivo, que é esvaziado na abertura, e escreve conta por conta. Se uma conta...
- [`FormatoDeConta`](src/modulo6_dados_excecoes_io/persistencia/conta/FormatoDeConta.java) em `modulo6_dados_excecoes_io/persistencia/conta/`: O formato de uma conta em UMA linha de texto, campos separados por ';':
- [`RepositorioDeContas`](src/modulo6_dados_excecoes_io/persistencia/conta/RepositorioDeContas.java) em `modulo6_dados_excecoes_io/persistencia/conta/`: Guarda e recupera as contas em um arquivo de texto, uma conta por linha (formato em FormatoDeConta).

**Exercícios (resolvidos, fixação e extras)**

- [`AppResolvidos18`](src/modulo6_dados_excecoes_io/app/AppResolvidos18.java) em `modulo6_dados_excecoes_io/app/`
- [`ArquivoDeProdutos`](src/modulo6_dados_excecoes_io/persistencia/exercicios/ArquivoDeProdutos.java) em `modulo6_dados_excecoes_io/persistencia/exercicios/`: Resolvido 1 (Guia 18): o estoque do Guia 15 em arquivo, uma linha "codigo;nome;preco" por produto.
- [`NotasDaTurma`](src/modulo6_dados_excecoes_io/persistencia/exercicios/NotasDaTurma.java) em `modulo6_dados_excecoes_io/persistencia/exercicios/`: Resolvido 3 (Guia 18): tradução de um programa em Python que lê "nome;nota" e calcula a média.
- [`AppFixacao18`](src/modulo6_dados_excecoes_io/app/AppFixacao18.java) em `modulo6_dados_excecoes_io/app/`: exercícios de fixação (confere as respostas do Apêndice B).
- [`LeitorDeNotas`](src/modulo6_dados_excecoes_io/persistencia/exercicios/LeitorDeNotas.java) em `modulo6_dados_excecoes_io/persistencia/exercicios/`: Fixação 4 (Guia 18): a versão corrigida de LeitorDeNotasRuim.
- [`LeitorDeNotasRuim`](src/modulo6_dados_excecoes_io/persistencia/exercicios/LeitorDeNotasRuim.java) em `modulo6_dados_excecoes_io/persistencia/exercicios/`: Fixação 4 (Guia 18): soma as notas de linhas "nome;nota", com defeitos de propósito. NÃO use.
- [`ResumoDeTemperaturas`](src/modulo6_dados_excecoes_io/persistencia/exercicios/ResumoDeTemperaturas.java) em `modulo6_dados_excecoes_io/persistencia/exercicios/`: Fixação 6 (Guia 18): resume um arquivo "dia;temperatura", ignorando comentários e linhas em branco.
- [`AppExtras18`](src/modulo6_dados_excecoes_io/app/AppExtras18.java) em `modulo6_dados_excecoes_io/app/`: extras (Scanner sobre um arquivo, cópia de segurança, registro com APPEND, listar uma pasta).

<details><summary><b>Erros de propósito (não compilam; ficam fora da compilação)</b> (7)</summary>

- [`ErroFileReaderSemThrows`](src/modulo6_dados_excecoes_io/app/erros/ErroFileReaderSemThrows.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 18): FileNotFoundException é verificada (Fixação 2, item a).
- [`ErroAppendSemCreate`](src/modulo6_dados_excecoes_io/app/erros/ErroAppendSemCreate.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 18): ao passar uma opção, as opções padrão (CREATE, TRUNCATE_EXISTING) deixam de valer.
- [`ErroCharsetErrado`](src/modulo6_dados_excecoes_io/app/erros/ErroCharsetErrado.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 18): arquivo gravado em ISO-8859-1 e lido como UTF-8 (MalformedInputException).
- [`ErroDiretorioInexistente`](src/modulo6_dados_excecoes_io/app/erros/ErroDiretorioInexistente.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 18): abrir para escrita em uma pasta que não existe (NoSuchFileException).
- [`ErroIOExceptionNaoTratada`](src/modulo6_dados_excecoes_io/app/erros/ErroIOExceptionNaoTratada.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 18): IOException é verificada.
- [`ErroSemFechar`](src/modulo6_dados_excecoes_io/app/erros/ErroSemFechar.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 18): o BufferedWriter não é fechado, e o que está no buffer não chega ao arquivo.
- [`ErroSeparadorNoTitular`](src/modulo6_dados_excecoes_io/app/erros/ErroSeparadorNoTitular.java) em `modulo6_dados_excecoes_io/app/erros/`: ERRO INTENCIONAL (Guia 18): um titular com ';' quebraria a linha em campos a mais (IllegalArgumentException).

</details>

**Classes de outros guias que este guia também usa**

- [`ArquivoInvalidoException`](src/modulo6_dados_excecoes_io/persistencia/conta/ArquivoInvalidoException.java) (Guia 17) em `modulo6_dados_excecoes_io/persistencia/conta/`: e ENCADEIA a causa (NumberFormatException, IllegalArgumentException...), como no Guia 17.

<a id="guia-19"></a>
## Guia 19: Testes de unidade com JUnit 5

**Programas (têm `main`, é só rodar)**

- [`AppTesteManual`](src/modulo7_testes/app/AppTesteManual.java) em `modulo7_testes/app/`: Etapa 1: o "teste" de quem roda o main e olha a saída.
- [`AppMiniRunner`](src/modulo7_testes/app/AppMiniRunner.java) em `modulo7_testes/app/`: Etapa 2: o executor de testes em miniatura rodando uma classe de testes.

**Classes usadas pelos programas**

- [`CapturaDeSaida`](src/modulo7_testes/apoio/CapturaDeSaida.java) em `modulo7_testes/apoio/`: Troca o System.out por um fluxo em memória, para que o teste possa LER o que o código imprimiu (e para que a impressão não suje o relatório do...
- [`MeuTeste`](src/modulo7_testes/mini/MeuTeste.java) em `modulo7_testes/mini/`: Anotação de marcação, no estilo do @Test do JUnit: não faz nada sozinha, só "etiqueta" o método.
- [`MiniRunner`](src/modulo7_testes/mini/MiniRunner.java) em `modulo7_testes/mini/`: Um executor de testes em miniatura, para mostrar o que o JUnit faz por baixo dos panos:

**Exercícios (resolvidos, fixação e extras)**

- [`Vencimento`](src/modulo7_testes/exercicios/Vencimento.java) em `modulo7_testes/exercicios/`: Fixação 7 (Guia 19): o relógio entra como DEPENDÊNCIA (Clock). Em produção usa-se o relógio do sistema; no teste, um Clock.fixed. Quem precisa de...
- [`VencimentoAcoplado`](src/modulo7_testes/exercicios/VencimentoAcoplado.java) em `modulo7_testes/exercicios/`: Fixação 7 (Guia 19), versão DIFÍCIL de testar: o "hoje" vem direto do relógio do computador.

**Testes JUnit**

- [`AlmoxarifadoTest`](src/modulo7_testes/exercicios/AlmoxarifadoTest.java) em `modulo7_testes/exercicios/`: Resolvido 1 (Guia 19): casos de teste derivados da ESPECIFICAÇÃO do Almoxarifado do Guia 17.
- [`PrevisaoDeCicloTest`](src/modulo7_testes/exercicios/PrevisaoDeCicloTest.java) em `modulo7_testes/exercicios/`: Resolvido 2 (Guia 19): prever a ordem de execução com uma classe aninhada.
- [`ContaSeguraComDefeitosTest`](src/modulo7_testes/exercicios/ContaSeguraComDefeitosTest.java) em `modulo7_testes/exercicios/`: Resolvido 3 (Guia 19): esta suíte está VERDE e é ruim. Quatro defeitos de teste (comentados abaixo).
- [`ContaSeguraCorrigidaTest`](src/modulo7_testes/exercicios/ContaSeguraCorrigidaTest.java) em `modulo7_testes/exercicios/`: Resolvido 3 (Guia 19): a suíte de ContaSeguraComDefeitosTest, corrigida.
- [`MatematicaTest`](src/modulo7_testes/exercicios/MatematicaTest.java) em `modulo7_testes/exercicios/`: Fixação 3 (Guia 19): testes de Matematica, com atenção ao domínio e ao estouro do int.
- [`ArquivoDeProdutosTest`](src/modulo7_testes/exercicios/ArquivoDeProdutosTest.java) em `modulo7_testes/exercicios/`: Fixação 4 (Guia 19): testes com arquivo temporário para o ArquivoDeProdutos do Guia 18.
- [`ContaSeguraDepositoTest`](src/modulo7_testes/exercicios/ContaSeguraDepositoTest.java) em `modulo7_testes/exercicios/`: Fixação 5 (Guia 19): o teste que faltava, o que "mata" o mutante M6 (depósito aceita valor zero).
- [`VencimentoTest`](src/modulo7_testes/exercicios/VencimentoTest.java) em `modulo7_testes/exercicios/`: Fixação 7 (Guia 19): com um relógio parado, o resultado não depende do dia em que o teste roda.
- [`TraducaoDoPytestTest`](src/modulo7_testes/exercicios/TraducaoDoPytestTest.java) em `modulo7_testes/exercicios/`: Fixação 8 (Guia 19): tradução de testes escritos com pytest (funções, fixture, parametrize e raises).
- [`ExtrasTest`](src/modulo7_testes/exercicios/ExtrasTest.java) em `modulo7_testes/exercicios/`: Extras do Guia 19: fontes de dados mais ricas, testes dinâmicos e limite de tempo.
- [`CicloDeVidaTest`](src/modulo7_testes/ciclo/CicloDeVidaTest.java) em `modulo7_testes/ciclo/`: Mostra, com impressões, a ORDEM do ciclo de vida e que o JUnit cria um objeto NOVO da classe para cada método de teste. Usamos...
- [`CicloPorClasseTest`](src/modulo7_testes/ciclo/CicloPorClasseTest.java) em `modulo7_testes/ciclo/`: Com @TestInstance(PER_CLASS) o JUnit cria UM objeto para a classe inteira: o estado dos atributos passa de um teste para o outro (por isso os...
- [`EstoqueTest`](src/modulo7_testes/colecoes/EstoqueTest.java) em `modulo7_testes/colecoes/`
- [`BancoSeguroTest`](src/modulo7_testes/conta/BancoSeguroTest.java) em `modulo7_testes/conta/`
- [`ContaBancariaTest`](src/modulo7_testes/conta/ContaBancariaTest.java) em `modulo7_testes/conta/`: Testes de ContaBancaria (pela subclasse concreta ContaCorrente). Cada teste segue o padrão preparar (@BeforeEach) -> executar -> verificar. As...
- [`ContaEspecialTest`](src/modulo7_testes/conta/ContaEspecialTest.java) em `modulo7_testes/conta/`: Conta com saldo 100 e limite de crédito 200: pode sacar até 300. Os valores-limite são o foco.
- [`ContaDoMiniTest`](src/modulo7_testes/mini/ContaDoMiniTest.java) em `modulo7_testes/mini/`: Testes escritos para o MiniRunner. Dois passam, um falha (de propósito) e um dá erro (de propósito).
- [`RepositorioDeContasTest`](src/modulo7_testes/persistencia/RepositorioDeContasTest.java) em `modulo7_testes/persistencia/`: Teste com arquivo de verdade. A pasta @TempDir é criada vazia antes de cada teste e apagada depois: os testes não se atrapalham e não deixam lixo...
- [`AssercoesTest`](src/modulo7_testes/recursos/AssercoesTest.java) em `modulo7_testes/recursos/`: Um passeio pelas asserções mais usadas, todas verdadeiras.
- [`RecursosDoJUnitTest`](src/modulo7_testes/recursos/RecursosDoJUnitTest.java) em `modulo7_testes/recursos/`: Recursos de organização do JUnit 5: nomes legíveis, classes aninhadas, desativar, etiquetar e suposições.

<details><summary><b>Erros de propósito (não compilam; ficam fora da compilação)</b> (6)</summary>

- [`ClassificacaoDosResultados`](src/modulo7_testes/erros/ClassificacaoDosResultados.java) em `modulo7_testes/erros/`: Fixação 1 do Guia 19: cada teste termina de um jeito diferente (passa, falha, erro, abortado, ignorado).
- [`ToleranciaDoDelta`](src/modulo7_testes/erros/ToleranciaDoDelta.java) em `modulo7_testes/erros/`: Fixação 2 do Guia 19: assertEquals(esperado, obtido, delta) passa quando /esperado - obtido/ <= delta.
- [`TributosDeSaldoNegativo`](src/modulo7_testes/erros/TributosDeSaldoNegativo.java) em `modulo7_testes/erros/`: Fixação 6 do Guia 19: o teste ESCREVE a regra que esperamos ("tributo nunca é negativo") e a conta não a cumpre.
- [`TesteFragil`](src/modulo7_testes/erros/TesteFragil.java) em `modulo7_testes/erros/`: ERRO INTENCIONAL: teste FRÁGIL. Passa quando roda sozinho (a primeira conta do programa tem o número 1000)
- [`TesteQueNaoTestaNada`](src/modulo7_testes/erros/TesteQueNaoTestaNada.java) em `modulo7_testes/erros/`: ERRO INTENCIONAL: o teste "passa" sempre, porque não verifica nada (o JUnit só reprova quando uma verificação falha).
- [`TestesQueFalham`](src/modulo7_testes/erros/TestesQueFalham.java) em `modulo7_testes/erros/`: ERRO INTENCIONAL (arquivo inteiro): todos os testes abaixo FALHAM (ou dão erro) de propósito, para mostrar como o JUnit relata cada defeito. Fica...

</details>

**Classes de outros guias que este guia também usa**

- [`BancoTest`](src/modulo7_testes/colecoes/BancoTest.java) (Guia 16) em `modulo7_testes/colecoes/`: O Banco do Guia 16: um Map<número, conta>. Os números de conta vêm do contador static, então os testes os leem das contas.
- [`ProdutoTest`](src/modulo7_testes/colecoes/ProdutoTest.java) (Guia 16) em `modulo7_testes/colecoes/`: O contrato de equals/hashCode (Guia 16) escrito como testes.
- [`ContaSeguraTest`](src/modulo7_testes/conta/ContaSeguraTest.java) (Guia 17) em `modulo7_testes/conta/`: A conta do Guia 17: no lugar de boolean e de impressão, ela lança exceções.

<a id="guia-20"></a>
## Guia 20: Projeto prático: requisitos, UML, integração e demonstração

**Programas (têm `main`, é só rodar)**

- [`AppDemonstracaoBiblioteca`](src/modulo8_projeto/app/AppDemonstracaoBiblioteca.java) em `modulo8_projeto/app/`: etapa 7: o roteiro da demonstração, reproduzível. Relógio fixo e entrada roteirizada: a saída é sempre a mesma.
- [`AppBiblioteca`](src/modulo8_projeto/app/AppBiblioteca.java) em `modulo8_projeto/app/`: o programa completo da biblioteca. Carrega ao iniciar, abre o menu e salva ao sair.

**Classes usadas pelos programas**

- [`Biblioteca`](src/modulo8_projeto/biblioteca/dominio/Biblioteca.java) em `modulo8_projeto/biblioteca/dominio/`: A coleção principal do sistema: guarda o acervo e os leitores em mapas (busca por chave) e os empréstimos em lista (ordem cronológica). Nenhum...
- [`BibliotecaException`](src/modulo8_projeto/biblioteca/dominio/BibliotecaException.java) em `modulo8_projeto/biblioteca/dominio/`: Raiz das exceções de regra de negócio da biblioteca. É verificada: quem chama é obrigado a tratar ou declarar.
- [`CadastroInexistenteException`](src/modulo8_projeto/biblioteca/dominio/CadastroInexistenteException.java) em `modulo8_projeto/biblioteca/dominio/`: Código de item ou matrícula de leitor que não consta no cadastro.
- [`Dvd`](src/modulo8_projeto/biblioteca/dominio/Dvd.java) em `modulo8_projeto/biblioteca/dominio/`
- [`Emprestavel`](src/modulo8_projeto/biblioteca/dominio/Emprestavel.java) em `modulo8_projeto/biblioteca/dominio/`: Contrato de tudo o que a biblioteca empresta: quanto tempo fica com o leitor e quanto custa atrasar.
- [`Emprestimo`](src/modulo8_projeto/biblioteca/dominio/Emprestimo.java) em `modulo8_projeto/biblioteca/dominio/`: Um empréstimo liga um item a um leitor em uma data; fica aberto até a devolução.
- [`ItemDoAcervo`](src/modulo8_projeto/biblioteca/dominio/ItemDoAcervo.java) em `modulo8_projeto/biblioteca/dominio/`: O que há de comum a todo item do acervo. Cada tipo concreto define prazo, multa e a própria linha de detalhes.
- [`ItemIndisponivelException`](src/modulo8_projeto/biblioteca/dominio/ItemIndisponivelException.java) em `modulo8_projeto/biblioteca/dominio/`: O item existe, mas já está emprestado a outro leitor.
- [`Leitor`](src/modulo8_projeto/biblioteca/dominio/Leitor.java) em `modulo8_projeto/biblioteca/dominio/`
- [`Livro`](src/modulo8_projeto/biblioteca/dominio/Livro.java) em `modulo8_projeto/biblioteca/dominio/`
- [`Revista`](src/modulo8_projeto/biblioteca/dominio/Revista.java) em `modulo8_projeto/biblioteca/dominio/`
- [`Menu`](src/modulo8_projeto/biblioteca/menu/Menu.java) em `modulo8_projeto/biblioteca/menu/`: Interface de terminal. Só lê, chama o domínio e imprime; as regras de negócio ficam em Biblioteca.
- [`ArquivoInvalidoException`](src/modulo8_projeto/biblioteca/persistencia/ArquivoInvalidoException.java) em `modulo8_projeto/biblioteca/persistencia/`: Uma linha do arquivo não segue o formato. Diz qual arquivo, qual linha e o conteúdo.
- [`FormatoDeLinha`](src/modulo8_projeto/biblioteca/persistencia/FormatoDeLinha.java) em `modulo8_projeto/biblioteca/persistencia/`: Conversão entre objetos e linhas de texto, campos separados por ';'. Só este tipo conhece o formato.
- [`RepositorioDaBiblioteca`](src/modulo8_projeto/biblioteca/persistencia/RepositorioDaBiblioteca.java) em `modulo8_projeto/biblioteca/persistencia/`: Salva e carrega a biblioteca em três arquivos de texto dentro de uma pasta: acervo, leitores e emprestimos.
- [`EmprestimoRascunho`](src/modulo8_projeto/revisao/EmprestimoRascunho.java) em `modulo8_projeto/revisao/`: PRIMEIRA VERSÃO (rascunho) do empréstimo, escrita com pressa. Compila e funciona, mas o code review do Guia 20 acha nela seis problemas. A versão...

**Exercícios (resolvidos, fixação e extras)**

- [`AppResolvidos20`](src/modulo8_projeto/app/AppResolvidos20.java) em `modulo8_projeto/app/`: exercício resolvido 2. O mesmo pedido, na versão suspeita e na revisada.
- [`PedidoRevisado`](src/modulo8_projeto/exercicios/PedidoRevisado.java) em `modulo8_projeto/exercicios/`: Exercício resolvido 2 do Guia 20: o PedidoSuspeito depois do code review.
- [`PedidoSuspeito`](src/modulo8_projeto/exercicios/PedidoSuspeito.java) em `modulo8_projeto/exercicios/`: Exercício resolvido 2 do Guia 20: código que compila e roda, mas que um code review recusaria.
- [`AppFixacao20`](src/modulo8_projeto/app/AppFixacao20.java) em `modulo8_projeto/app/`: confere a previsão da fixação 3 (multas).

**Testes JUnit**

- [`LimiteDoAnoTest`](src/modulo8_projeto/exercicios/LimiteDoAnoTest.java) em `modulo8_projeto/exercicios/`: Fixação 4 do Guia 20: os valores de fronteira que faltavam no teste do ano do item.
- [`BibliotecaTest`](src/modulo8_projeto/testes/BibliotecaTest.java) em `modulo8_projeto/testes/`: Regras do domínio da biblioteca: empréstimo, devolução, multa e ordenação.
- [`MenuTest`](src/modulo8_projeto/testes/MenuTest.java) em `modulo8_projeto/testes/`: O menu com entrada roteirizada: o importante é que NADA que o usuário digite encerre o programa.
- [`RepositorioDaBibliotecaTest`](src/modulo8_projeto/testes/RepositorioDaBibliotecaTest.java) em `modulo8_projeto/testes/`: Salvar e carregar: o que sai do arquivo tem que ser igual ao que entrou.

<details><summary><b>Erros de propósito (não compilam; ficam fora da compilação)</b> (4)</summary>

- [`ErroExcecaoNaoTratada`](src/modulo8_projeto/erros/ErroExcecaoNaoTratada.java) em `modulo8_projeto/erros/`: ERRO INTENCIONAL (não compila): emprestar() declara BibliotecaException, que é verificada.
- [`ErroItemSemImplementar`](src/modulo8_projeto/erros/ErroItemSemImplementar.java) em `modulo8_projeto/erros/`: ERRO INTENCIONAL (não compila): um novo tipo de item que esquece de definir prazo, multa, tipo e detalhe.
- [`ErroNewDeClasseAbstrata`](src/modulo8_projeto/erros/ErroNewDeClasseAbstrata.java) em `modulo8_projeto/erros/`: ERRO INTENCIONAL (não compila): instanciar a classe abstrata em vez de uma concreta.
- [`ErroRascunhoIndiceFora`](src/modulo8_projeto/erros/ErroRascunhoIndiceFora.java) em `modulo8_projeto/erros/`: ERRO INTENCIONAL (em tempo de execução, o arquivo compila): o rascunho confia no índice que recebe.

</details>

## Fora dos guias numerados (guias complementares)

- [`ItemSolicitacao`](src/modulo5_abstracao/compras/ItemSolicitacao.java) em `modulo5_abstracao/compras/`: Um item de uma solicitação de compra: o produto desejado e a quantidade.
- [`Produto`](src/modulo5_abstracao/compras/Produto.java) em `modulo5_abstracao/compras/`: Guia extra de UML: classe de domínio "Produto" do exercício de compras do Álvaro.
- [`Solicitacao`](src/modulo5_abstracao/compras/Solicitacao.java) em `modulo5_abstracao/compras/`: Solicitação de compra. Os itens fazem parte da solicitação (composição):

<a id="nomes-repetidos"></a>
## Nomes repetidos

O mesmo domínio evolui de guia em guia, então o mesmo nome aparece em pacotes diferentes. Confira o guia antes de abrir o arquivo.

| Nome | Guia | Arquivo |
|------|-----:|---------|
| `Amostra` | 4 | [modulo2_encapsulamento/exercicios/Amostra.java](src/modulo2_encapsulamento/exercicios/Amostra.java) |
|  | 9 | [modulo4_heranca_polimorfismo/heranca/objeto/Amostra.java](src/modulo4_heranca_polimorfismo/heranca/objeto/Amostra.java) |
|  | 11 | [modulo4_heranca_polimorfismo/estatico/finais/Amostra.java](src/modulo4_heranca_polimorfismo/estatico/finais/Amostra.java) |
|  | 12 | [modulo5_abstracao/abstrata/exercicios/Amostra.java](src/modulo5_abstracao/abstrata/exercicios/Amostra.java) |
| `Animal` | 9 | [modulo4_heranca_polimorfismo/heranca/seres/Animal.java](src/modulo4_heranca_polimorfismo/heranca/seres/Animal.java) |
|  | 12 | [modulo5_abstracao/animal/Animal.java](src/modulo5_abstracao/animal/Animal.java) |
| `ArquivoInvalidoException` | 17 | [modulo6_dados_excecoes_io/persistencia/conta/ArquivoInvalidoException.java](src/modulo6_dados_excecoes_io/persistencia/conta/ArquivoInvalidoException.java) |
|  | 20 | [modulo8_projeto/biblioteca/persistencia/ArquivoInvalidoException.java](src/modulo8_projeto/biblioteca/persistencia/ArquivoInvalidoException.java) |
| `Base` | 11 | [modulo4_heranca_polimorfismo/estatico/inicializacao/Base.java](src/modulo4_heranca_polimorfismo/estatico/inicializacao/Base.java) |
|  | 14 | [modulo5_abstracao/exercicios/Base.java](src/modulo5_abstracao/exercicios/Base.java) |
| `Cactacea` | 9 | [modulo4_heranca_polimorfismo/heranca/construcao/Cactacea.java](src/modulo4_heranca_polimorfismo/heranca/construcao/Cactacea.java) |
|  | 9 | [modulo4_heranca_polimorfismo/heranca/seres/Cactacea.java](src/modulo4_heranca_polimorfismo/heranca/seres/Cactacea.java) |
|  | 10 | [modulo4_heranca_polimorfismo/polimorfismo/despacho/Cactacea.java](src/modulo4_heranca_polimorfismo/polimorfismo/despacho/Cactacea.java) |
| `Cadeia` | 10 | [modulo4_heranca_polimorfismo/polimorfismo/despacho/Cadeia.java](src/modulo4_heranca_polimorfismo/polimorfismo/despacho/Cadeia.java) |
|  | 17 | [modulo6_dados_excecoes_io/excecoes/pilha/Cadeia.java](src/modulo6_dados_excecoes_io/excecoes/pilha/Cadeia.java) |
| `Calibrador` | 7 | [modulo3_relacionamentos/exercicios/estacao/coleta/Calibrador.java](src/modulo3_relacionamentos/exercicios/estacao/coleta/Calibrador.java) |
|  | 11 | [modulo4_heranca_polimorfismo/estatico/exercicios/Calibrador.java](src/modulo4_heranca_polimorfismo/estatico/exercicios/Calibrador.java) |
| `Carro` | 8 | [modulo3_relacionamentos/agregacao/Carro.java](src/modulo3_relacionamentos/agregacao/Carro.java) |
|  | 9 | [modulo4_heranca_polimorfismo/heranca/exercicios/Carro.java](src/modulo4_heranca_polimorfismo/heranca/exercicios/Carro.java) |
| `ContaBancaria` | 9 | [modulo4_heranca_polimorfismo/heranca/conta/ContaBancaria.java](src/modulo4_heranca_polimorfismo/heranca/conta/ContaBancaria.java) |
|  | 10 | [modulo4_heranca_polimorfismo/polimorfismo/conta/ContaBancaria.java](src/modulo4_heranca_polimorfismo/polimorfismo/conta/ContaBancaria.java) |
|  | 12 | [modulo5_abstracao/conta/ContaBancaria.java](src/modulo5_abstracao/conta/ContaBancaria.java) |
| `ContaEspecial` | 9 | [modulo4_heranca_polimorfismo/heranca/conta/ContaEspecial.java](src/modulo4_heranca_polimorfismo/heranca/conta/ContaEspecial.java) |
|  | 10 | [modulo4_heranca_polimorfismo/polimorfismo/conta/ContaEspecial.java](src/modulo4_heranca_polimorfismo/polimorfismo/conta/ContaEspecial.java) |
|  | 12 | [modulo5_abstracao/conta/ContaEspecial.java](src/modulo5_abstracao/conta/ContaEspecial.java) |
| `ContaPoupanca` | 9 | [modulo4_heranca_polimorfismo/heranca/exercicios/ContaPoupanca.java](src/modulo4_heranca_polimorfismo/heranca/exercicios/ContaPoupanca.java) |
|  | 10 | [modulo4_heranca_polimorfismo/polimorfismo/conta/ContaPoupanca.java](src/modulo4_heranca_polimorfismo/polimorfismo/conta/ContaPoupanca.java) |
| `Derivada` | 7 | [modulo3_relacionamentos/visibilidade/externo/Derivada.java](src/modulo3_relacionamentos/visibilidade/externo/Derivada.java) |
|  | 11 | [modulo4_heranca_polimorfismo/estatico/inicializacao/Derivada.java](src/modulo4_heranca_polimorfismo/estatico/inicializacao/Derivada.java) |
| `ErroAcessoMaisFraco` | 10 | [modulo4_heranca_polimorfismo/polimorfismo/erros/ErroAcessoMaisFraco.java](src/modulo4_heranca_polimorfismo/polimorfismo/erros/ErroAcessoMaisFraco.java) |
|  | 13 | [modulo5_abstracao/app/erros/ErroAcessoMaisFraco.java](src/modulo5_abstracao/app/erros/ErroAcessoMaisFraco.java) |
| `ErroClassCast` | 10 | [modulo4_heranca_polimorfismo/polimorfismo/erros/ErroClassCast.java](src/modulo4_heranca_polimorfismo/polimorfismo/erros/ErroClassCast.java) |
|  | 17 | [modulo6_dados_excecoes_io/app/erros/ErroClassCast.java](src/modulo6_dados_excecoes_io/app/erros/ErroClassCast.java) |
| `ErroMetodoSoDaFilha` | 10 | [modulo4_heranca_polimorfismo/polimorfismo/erros/ErroMetodoSoDaFilha.java](src/modulo4_heranca_polimorfismo/polimorfismo/erros/ErroMetodoSoDaFilha.java) |
|  | 12 | [modulo5_abstracao/app/erros/ErroMetodoSoDaFilha.java](src/modulo5_abstracao/app/erros/ErroMetodoSoDaFilha.java) |
| `ErroNullPointer` | 4 | [modulo2_encapsulamento/app/erros/ErroNullPointer.java](src/modulo2_encapsulamento/app/erros/ErroNullPointer.java) |
|  | 17 | [modulo6_dados_excecoes_io/app/erros/ErroNullPointer.java](src/modulo6_dados_excecoes_io/app/erros/ErroNullPointer.java) |
| `ErroSemSuper` | 9 | [modulo4_heranca_polimorfismo/heranca/erros/ErroSemSuper.java](src/modulo4_heranca_polimorfismo/heranca/erros/ErroSemSuper.java) |
|  | 10 | [modulo4_heranca_polimorfismo/polimorfismo/erros/ErroSemSuper.java](src/modulo4_heranca_polimorfismo/polimorfismo/erros/ErroSemSuper.java) |
| `ErroStaticAcessaInstancia` | 8 | [modulo3_relacionamentos/aninhadas/erros/ErroStaticAcessaInstancia.java](src/modulo3_relacionamentos/aninhadas/erros/ErroStaticAcessaInstancia.java) |
|  | 11 | [modulo4_heranca_polimorfismo/estatico/erros/ErroStaticAcessaInstancia.java](src/modulo4_heranca_polimorfismo/estatico/erros/ErroStaticAcessaInstancia.java) |
| `ErrosFixacao3` | 9 | [modulo4_heranca_polimorfismo/heranca/exercicios/erros/ErrosFixacao3.java](src/modulo4_heranca_polimorfismo/heranca/exercicios/erros/ErrosFixacao3.java) |
|  | 10 | [modulo4_heranca_polimorfismo/polimorfismo/erros/ErrosFixacao3.java](src/modulo4_heranca_polimorfismo/polimorfismo/erros/ErrosFixacao3.java) |
| `ErrosResolvido2` | 10 | [modulo4_heranca_polimorfismo/polimorfismo/erros/ErrosResolvido2.java](src/modulo4_heranca_polimorfismo/polimorfismo/erros/ErrosResolvido2.java) |
|  | 11 | [modulo4_heranca_polimorfismo/estatico/erros/ErrosResolvido2.java](src/modulo4_heranca_polimorfismo/estatico/erros/ErrosResolvido2.java) |
| `Estufa` | 5 | [modulo2_encapsulamento/construtores/Estufa.java](src/modulo2_encapsulamento/construtores/Estufa.java) |
|  | 8 | [modulo3_relacionamentos/exercicios/estufa/Estufa.java](src/modulo3_relacionamentos/exercicios/estufa/Estufa.java) |
| `Experimento` | 8 | [modulo3_relacionamentos/aninhadas/Experimento.java](src/modulo3_relacionamentos/aninhadas/Experimento.java) |
|  | 8 | [modulo3_relacionamentos/composicao/Experimento.java](src/modulo3_relacionamentos/composicao/Experimento.java) |
| `Filha` | 10 | [modulo4_heranca_polimorfismo/polimorfismo/exercicios/Filha.java](src/modulo4_heranca_polimorfismo/polimorfismo/exercicios/Filha.java) |
|  | 14 | [modulo5_abstracao/exercicios/Filha.java](src/modulo5_abstracao/exercicios/Filha.java) |
| `Laboratorio` | 8 | [modulo3_relacionamentos/agregacao/Laboratorio.java](src/modulo3_relacionamentos/agregacao/Laboratorio.java) |
|  | 11 | [modulo4_heranca_polimorfismo/estatico/exercicios/Laboratorio.java](src/modulo4_heranca_polimorfismo/estatico/exercicios/Laboratorio.java) |
| `Lote` | 5 | [modulo2_encapsulamento/construtores/Lote.java](src/modulo2_encapsulamento/construtores/Lote.java) |
|  | 11 | [modulo4_heranca_polimorfismo/estatico/exercicios/Lote.java](src/modulo4_heranca_polimorfismo/estatico/exercicios/Lote.java) |
| `Microscopio` | 8 | [modulo3_relacionamentos/agregacao/Microscopio.java](src/modulo3_relacionamentos/agregacao/Microscopio.java) |
|  | 11 | [modulo4_heranca_polimorfismo/estatico/metodos/Microscopio.java](src/modulo4_heranca_polimorfismo/estatico/metodos/Microscopio.java) |
| `Organismo` | 9 | [modulo4_heranca_polimorfismo/heranca/construcao/Organismo.java](src/modulo4_heranca_polimorfismo/heranca/construcao/Organismo.java) |
|  | 9 | [modulo4_heranca_polimorfismo/heranca/seres/Organismo.java](src/modulo4_heranca_polimorfismo/heranca/seres/Organismo.java) |
|  | 10 | [modulo4_heranca_polimorfismo/polimorfismo/despacho/Organismo.java](src/modulo4_heranca_polimorfismo/polimorfismo/despacho/Organismo.java) |
| `Planta` | 4 | [modulo2_encapsulamento/classes_e_objetos/Planta.java](src/modulo2_encapsulamento/classes_e_objetos/Planta.java) |
|  | 4 | [modulo2_encapsulamento/pilares/Planta.java](src/modulo2_encapsulamento/pilares/Planta.java) |
|  | 5 | [modulo2_encapsulamento/construtores/Planta.java](src/modulo2_encapsulamento/construtores/Planta.java) |
|  | 6 | [modulo2_encapsulamento/encapsulamento/Planta.java](src/modulo2_encapsulamento/encapsulamento/Planta.java) |
|  | 9 | [modulo4_heranca_polimorfismo/heranca/construcao/Planta.java](src/modulo4_heranca_polimorfismo/heranca/construcao/Planta.java) |
|  | 9 | [modulo4_heranca_polimorfismo/heranca/seres/Planta.java](src/modulo4_heranca_polimorfismo/heranca/seres/Planta.java) |
|  | 10 | [modulo4_heranca_polimorfismo/polimorfismo/despacho/Planta.java](src/modulo4_heranca_polimorfismo/polimorfismo/despacho/Planta.java) |
| `Produto` | 14 | [modulo5_abstracao/exercicios/Produto.java](src/modulo5_abstracao/exercicios/Produto.java) |
|  | 15 | [modulo6_dados_excecoes_io/colecoes/estoque/Produto.java](src/modulo6_dados_excecoes_io/colecoes/estoque/Produto.java) |
|  |  | [modulo5_abstracao/compras/Produto.java](src/modulo5_abstracao/compras/Produto.java) |
| `Semente` | 5 | [modulo2_encapsulamento/exercicios/Semente.java](src/modulo2_encapsulamento/exercicios/Semente.java) |
|  | 9 | [modulo4_heranca_polimorfismo/heranca/exercicios/Semente.java](src/modulo4_heranca_polimorfismo/heranca/exercicios/Semente.java) |
| `Sensor` | 7 | [modulo3_relacionamentos/exercicios/estacao/coleta/Sensor.java](src/modulo3_relacionamentos/exercicios/estacao/coleta/Sensor.java) |
|  | 9 | [modulo4_heranca_polimorfismo/heranca/exercicios/Sensor.java](src/modulo4_heranca_polimorfismo/heranca/exercicios/Sensor.java) |
|  | 12 | [modulo5_abstracao/abstrata/medicao/Sensor.java](src/modulo5_abstracao/abstrata/medicao/Sensor.java) |
