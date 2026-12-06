![Universidade da Beira Interior](relatorio/imagens/ubi-banner.png)

# Repara Santos

Trabalho prático de Programação Orientada a Objetos, UBI, 2026/2027. Tema 8, oficina de manutenção.

Tiago Bolota (54254) e Tiago Pereira (55019).

Aplicação de gestão de oficina em Java 17 organizada em quatro pacotes (`app`, `modelo`, `gui`, `persistencia`, 22 classes), com menu de consola obrigatório (opções 0 a 17 por grupos), estatísticas na opção 13, janela Swing opcional na opção 14, apagar clientes, reparações e técnicos nas opções 15 a 17, gravação em ficheiro com `File` e `ObjectStreams`, 35 testes unitários em JUnit 4, JavaDoc sem avisos e executável `ReparaSantos.jar`.

## Estrutura das pastas

No GitHub (e no ZIP de entrega) ficam só:

- `src/`: código-fonte Java (22 classes divididas por 4 pacotes, mais `package-info.java` em cada pacote)
  - `src/app/`: menu da consola, leituras do teclado e estatísticas (7 classes)
  - `src/modelo/`: classes de dados (POJOs) e interface `Custeavel` (7 classes/tipos)
  - `src/gui/`: janela Swing, 5 separadores e componentes comuns (7 classes)
  - `src/persistencia/`: gravação e leitura em ficheiro (1 classe)
- `test/`: testes unitários JUnit 4 no pacote por omissão com `import` (6 classes, 35 testes)
- `lib/`: bibliotecas JUnit 4 (`junit-4.13.1.jar` e `hamcrest-core-1.3.jar`)
- `relatorio/`: relatório (`main.tex` e `main.pdf`), apresentação (`apresentacao.tex` / `.pdf`), imagens e exemplo do ano passado
- `enunciado/`: enunciado da disciplina
- `README.md`, `COMANDOS.md`, `MANIFEST.MF`, `Dockerfile`, `.gitignore`

Só no computador (ignorados no git): `privado/` (guia da defesa, notas), `Aulas teoricas/`, `dados/`, `out/`, `out_test/`, `doc/`, `ReparaSantos.jar`, `.idea/`.

## Pacotes, classes e opções do menu

| Pacote | Classes | Opção do menu / papel |
|---|---|---|
| `app` | `Main` | Arranque, menu 0 a 17, cinco listas `public`, `reparacoesEmCurso`, `apagarCliente` e `apagarTecnico` |
| `app` | `Teclado` | Leituras do teclado e validações `erroVazio`, `erroPreco`, `erroQuantidade`, `erroData` |
| `app` | `MenuClientes` | Opções 1 a 3 e 15 (adicionar, listar com `mostrar(Pessoa)`, consultar por telemóvel e apagar) |
| `app` | `MenuReparacoes` | Opções 4 a 6 e 16 (receber, listar, gerir com as 8 ações e apagar) |
| `app` | `MenuTecnicos` | Opções 7, 8 e 17 (adicionar, listar e apagar técnicos) |
| `app` | `MenuPecas` | Opções 9 a 12 (peças, stock, preço e pedidos a fornecedores) |
| `app` | `Estatisticas` | Opção 13 (peças usadas, volume por cliente, faturação dia/semana/mês, estados) |
| `modelo` | `Pessoa` (abstrata), `Cliente`, `Tecnico`, `Custeavel` (interface), `Peca`, `Reparacao`, `PedidoPeca` | Dados da oficina (POJOs), regras de validação de pessoas (`erroNome`, `erroTelemovel`, `erroNif` oficial) e cálculos |
| `gui` | `Janela`, `PainelClientes`, `PainelReparacoes`, `PainelTecnicos`, `PainelPecas`, `PainelEstatisticas`, `Componentes` | Opção 14 (janela Swing `JFrame` com 5 separadores `extends JPanel`) |
| `persistencia` | `Ficheiros` | Gravação e leitura (`gravar`/`carregar`) dos 5 ficheiros `.dat` em `dados/` |

## Correr

Na pasta do projeto, com JDK 17. No Mac, se o `java` não aparecer: `export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"`.

Compilar e correr no Mac:

```bash
mkdir -p out
javac --release 17 -encoding UTF-8 -Xlint:all -d out src/app/*.java src/modelo/*.java src/gui/*.java src/persistencia/*.java
java -cp out app.Main
```

Compilar e correr no Windows (Terminal):

```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
javac --release 17 -encoding UTF-8 -Xlint:all -d out src\app\*.java src\modelo\*.java src\gui\*.java src\persistencia\*.java
java -cp out app.Main
```

Gerar e correr o executável `.jar` (Mac e Windows):

```bash
jar cfm ReparaSantos.jar MANIFEST.MF -C out .
java -jar ReparaSantos.jar
```

Correr os testes JUnit 4 no Mac (no Windows usar `;` em vez de `:` e `\` em vez de `/`):

```bash
mkdir -p out_test
javac --release 17 -encoding UTF-8 -cp "out:lib/junit-4.13.1.jar" -d out_test test/*.java
java -cp "out:out_test:lib/junit-4.13.1.jar:lib/hamcrest-core-1.3.jar" org.junit.runner.JUnitCore EstatisticasTest PecaTest PessoaTest ReparacaoTest PedidoPecaTest ValidacoesTest
```

Gerar o JavaDoc (Mac e Windows):

```bash
javadoc -encoding UTF-8 -private -sourcepath src -subpackages app:modelo:gui:persistencia -d doc
```

Ao arrancar, o programa lê `dados/clientes.dat`, `dados/pecas.dat`, `dados/reparacoes.dat`, `dados/tecnicos.dat` e `dados/pedidos.dat`. Ficheiros `.dat` gravados antes da divisão em pacotes deixam de abrir, porque o nome das classes mudou para `modelo.*`. A lista completa de comandos (limpar, LaTeX, Docker) está em `COMANDOS.md`.

## Menu (0 a 17, por grupos)

Clientes:
1. Adicionar cliente
2. Listar clientes
3. Consultar reparações por telemóvel

Reparações:
4. Receber aparelho
5. Listar reparações
6. Gerir uma reparação (submenu aberto até 0: 1 orçamento, 2 autorizar em dias/horas/minutos, 3 recusar, 4 técnico, 5 usar peça, 6 horas, 7 mudar estado, 8 ver detalhe do custo, 0 voltar). As peças e as horas só se registam depois de autorizar.

Técnicos:
7. Adicionar técnico
8. Listar técnicos (com reparações em curso)

Peças e fornecedores:
9. Adicionar peça
10. Listar peças
11. Stock e preço de uma peça
12. Pedidos a fornecedores (novo pedido, listar, receber pedido)

Estatísticas:
13. Ver estatísticas (peças mais/menos usadas, volume por cliente, faturação dia/semana/mês a começar à segunda-feira, reparações por estado)

Outros:
14. Abrir janela Swing

Apagar:
15. Apagar cliente (só se não tiver reparações)
16. Apagar reparação
17. Apagar técnico (só se não tiver reparações em curso)

0. Sair

## Docker (opcional)

Também dá para correr a consola em Docker, como alternativa: `docker build -t repara-santos .` e `docker run -it --rm -v "$PWD/dados:/app/dados" repara-santos`. A janela Swing só abre fora do Docker. Mais detalhes em `COMANDOS.md`.

## Resumo dos pacotes em `src/`

- `src/modelo/`: `Pessoa` (classe abstrata serializável com `getTipo()`, `erroNome`, `erroTelemovel` e `protected static digitosCertos`), `Cliente` (`extends Pessoa`, NIF com validação pelo algoritmo oficial português em `erroNif`, morada, construtor de cópia e `@Override`), `Tecnico` (`extends Pessoa`, especialidade e preço por hora), `Custeavel` (interface com `custo()` e `default custoEmEuros()`), `Peca` (nome, preço, stock e contador `vezesUsada`), `Reparacao` (`Serializable` e `Custeavel`, `TIPOS`, `ESTADOS`, orçamento, `autorizar` sobrecarregado com prazo em dias/horas/minutos em `dd-MM-yyyy HH:mm`, `usarPeca` sobrecarregado, `detalheCusto()` com aviso de orçamento e `Locale.US`) e `PedidoPeca` (`Serializable` e `Custeavel`, `receber(Peca)`).
- `src/app/`: `Main` (menu 0 a 17, cinco `ArrayList` públicos, `reparacoesEmCurso`, `apagarCliente` e `apagarTecnico`), `Teclado` (leituras do teclado com acesso de pacote e validações `public` `erroVazio`, `erroPreco`, `erroQuantidade`, `erroData`), `MenuClientes` (opções 1 a 3 e 15, e `mostrar(Pessoa)` por ligação dinâmica), `MenuReparacoes` (opções 4 a 6 e 16, e um método por cada uma das 8 ações), `MenuTecnicos` (opções 7, 8 e 17), `MenuPecas` (opções 9 a 12, stock/preço e pedidos) e `Estatisticas` (opção 13, semana a começar à segunda-feira).
- `src/gui/`: `Janela` (`extends JFrame`, cinco separadores e atualização via `ChangeListener`), `PainelClientes`, `PainelReparacoes` (com calendário e prazo em dias/horas/minutos), `PainelTecnicos`, `PainelPecas`, `PainelEstatisticas` (todos `extends JPanel` com `super(...)`) e `Componentes` (métodos `static` de pacote para botões, linhas, secções e avisos).
- `src/persistencia/`: `Ficheiros` (`gravar` e `carregar` com `try-with-resources` nos cinco ficheiros `.dat` de `dados/`).

## Commits

Sem emojis: `tipo: descrição curta`. Por exemplo `feat: adicionar classe cliente`.

## Relatório

LaTeX em `relatorio/main.tex` (máximo 10 páginas). O exemplo do ano passado em `relatorio/exemplo/` não se altera.
