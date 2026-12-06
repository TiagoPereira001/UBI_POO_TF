# Comandos

Tudo isto corre na pasta raiz do projeto (`UBI_POO_TF`). O programa é um menu no terminal. Não fica à escuta numa porta, por isso não há um comando separado para o parar.

## Java

O Tiago Pereira usa macOS e o Tiago Bolota usa Windows. Os comandos correm no Terminal dos dois (no Windows o Terminal abre o PowerShell, por isso alguns comandos são diferentes). Os dois precisam de JDK 17 (ou superior). Confirmar com:

```bash
java -version
javac -version
```

No Mac, se o `java` não aparecer:

```bash
export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"
```

## Compilar

Depois de mudar algum `.java`, compilar outra vez antes de iniciar. Compilamos com `--release 17` e `-Xlint:all` para correr em Java 17 nos nossos computadores e nos da UBI, sem avisos do compilador.

No Mac (Terminal):

```bash
mkdir -p out
javac --release 17 -encoding UTF-8 -Xlint:all -d out src/app/*.java src/modelo/*.java src/gui/*.java src/persistencia/*.java
```

No Windows (Terminal):

```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
javac --release 17 -encoding UTF-8 -Xlint:all -d out src\app\*.java src\modelo\*.java src\gui\*.java src\persistencia\*.java
```

Os `.class` ficam em `out/`, organizados por pacote (`out/app/`, `out/modelo/`, `out/gui/`, `out/persistencia/`). Essa pasta não vai para o git.

## Iniciar

Há duas formas, as duas no Terminal (Mac e Windows), na pasta do projeto.

Pelo jar, que é o que se entrega (ver como se cria na secção "Ficheiro `.jar` executável"):

```bash
java -jar ReparaSantos.jar
```

Pelas classes compiladas em `out/`:

```bash
java -cp out app.Main
```

O jar não abre com duplo clique, nem no Finder nem no Explorador do Windows. Assim abre sem terminal, o menu não tem onde ler as opções e o programa fecha logo (no Mac aparece "Java Application launch failed"). Tem de ser sempre pelo Terminal.

O jar também funciona sozinho, noutra pasta qualquer: a pasta `dados/` é criada na pasta onde se corre o comando.

Ao abrir, lê `dados/clientes.dat`, `dados/pecas.dat`, `dados/reparacoes.dat`, `dados/tecnicos.dat` e `dados/pedidos.dat`. Se algum ficheiro não existir, a lista começa vazia.

Nota: ficheiros `.dat` gravados antes da divisão em pacotes deixam de abrir, porque os nomes das classes passaram a `modelo.Cliente`, `modelo.Peca`, etc. Se houver `.dat` antigos em `dados/`, apagar a pasta `dados/` antes de arrancar.

## Ficheiro `.jar` executável

Depois de compilar `src/` para `out/` com `--release 17`, gerar e correr `ReparaSantos.jar` (Mac e Windows):

```bash
jar cfm ReparaSantos.jar MANIFEST.MF -C out .
java -jar ReparaSantos.jar
```

O `MANIFEST.MF` na raiz tem `Main-Class: app.Main` e uma linha final em branco.

O que quer dizer `jar cfm ReparaSantos.jar MANIFEST.MF -C out .`:
- `c` cria um jar novo;
- `f` dá o nome do ficheiro (`ReparaSantos.jar`);
- `m` junta o manifesto (`MANIFEST.MF`), que diz qual é a classe com o `main`;
- `-C out .` entra na pasta `out/` e mete lá dentro tudo o que lá está (as pastas `app/`, `modelo/`, `gui/` e `persistencia/` com os `.class`).

O jar é uma cópia do código no momento em que é criado. Sempre que o código mudar, é preciso compilar outra vez e voltar a criar o jar.

## Testes unitários (JUnit 4)

As bibliotecas estão em `lib/junit-4.13.1.jar` e `lib/hamcrest-core-1.3.jar`. Os testes ficam em `test/` no pacote por omissão, com `import` dos pacotes de `src/`.

Antes dos testes é preciso compilar o `src/` para `out/` (secção "Compilar"). Se aparecer `package app does not exist`, a pasta `out/` tem classes antigas: apaga `out/` e `out_test/` (`rm -rf out out_test`) e compila tudo de novo.

No Mac (separador de classpath `:`):

```bash
mkdir -p out_test
javac --release 17 -encoding UTF-8 -cp "out:lib/junit-4.13.1.jar" -d out_test test/*.java
java -cp "out:out_test:lib/junit-4.13.1.jar:lib/hamcrest-core-1.3.jar" org.junit.runner.JUnitCore EstatisticasTest PecaTest PessoaTest ReparacaoTest PedidoPecaTest ValidacoesTest
```

No Windows (Terminal, separador de classpath `;`):

```powershell
New-Item -ItemType Directory -Force -Path out_test | Out-Null
javac --release 17 -encoding UTF-8 -cp "out;lib\junit-4.13.1.jar" -d out_test test\*.java
java -cp "out;out_test;lib\junit-4.13.1.jar;lib\hamcrest-core-1.3.jar" org.junit.runner.JUnitCore EstatisticasTest PecaTest PessoaTest ReparacaoTest PedidoPecaTest ValidacoesTest
```

## Parar

No menu, a opção `0` grava os cinco ficheiros, fecha a janela Swing (se estiver aberta) e escreve "Até à próxima."

`Ctrl+C` mata o processo. O que já tinha sido gravado depois de cada alteração fica no disco. A gravação do sair não chega a correr.

## Menu (opções 0 a 17, por grupos)

```text
Clientes:
  1   adicionar cliente
  2   listar clientes
  3   consultar reparações por telemóvel

Reparações:
  4   receber aparelho (tipo: Telemóvel, Computador, Eletrodoméstico ou Outro)
  5   listar reparações
  6   gerir uma reparação (1 orçamento, 2 autorizar em dias/horas/minutos, 3 recusar, 4 técnico, 5 usar peça, 6 horas, 7 mudar estado, 8 ver detalhe do custo, 0 voltar; peças e horas só depois de autorizar)

Técnicos:
  7   adicionar técnico
  8   listar técnicos (com reparações em curso)

Peças e fornecedores:
  9   adicionar peça
  10  listar peças
  11  stock e preço de uma peça
  12  pedidos a fornecedores (novo pedido, listar, receber pedido)

Estatísticas:
  13  peças usadas, volume clientes, faturação, estados

Outros:
  14  abrir janela Swing

Apagar:
  15  apagar cliente (só se não tiver reparações)
  16  apagar reparação
  17  apagar técnico (só se não tiver reparações em curso)

0   sair
```

Os submenus ficam abertos até escrever `0` (voltar). Dentro de qualquer pergunta, `0` ou `sair` cancela sem gravar o que ficou a meio. Nos dias, horas e minutos do prazo, `0` conta como valor e `s` ou `sair` volta atrás.

## Limpar

Apagar compilação e jar (os dados ficam):

No Mac:

```bash
rm -rf out out_test ReparaSantos.jar
```

No Windows (Terminal):

```powershell
Remove-Item -Recurse -Force out, out_test, ReparaSantos.jar -ErrorAction SilentlyContinue
```

Apagar os dados gravados (da próxima vez o menu abre vazio): `rm -rf dados` no Mac ou `Remove-Item -Recurse -Force dados` no Windows.

## JavaDoc

Gera o HTML para a pasta `doc/` (não vai para o git), com os quatro pacotes e os respetivos `package-info.java`.

No Mac e no Windows:

```bash
javadoc -encoding UTF-8 -private -sourcepath src -subpackages app:modelo:gui:persistencia -d doc
```

Abrir `doc/index.html`.

## Diagrama de classes (PlantUML)

Fonte: `relatorio/imagens/diagrama_classes.puml`.

No IntelliJ (PlantUML4idea), como descrito no relatório:

1. Plugins -> instalar **PlantUML integration** (PlantUML4idea).
2. Abrir `relatorio/imagens/diagrama_classes.puml` (pré-visualização à direita).
3. Exportar: botão direito no preview -> **Export Diagram** -> PNG e/ou SVG para a mesma pasta (`diagrama_classes.png` / `.svg`).

Na linha de comandos (alternativa, com Graphviz):

```bash
brew install plantuml
cd relatorio/imagens
plantuml -tpng diagrama_classes.puml
plantuml -tsvg diagrama_classes.puml
```

Depois regenerar o PDF do relatório.

## Docker (opcional, forma secundária)

A forma principal de correr o projeto continua a ser `javac` e `java` (secções acima). O Docker é só uma alternativa, para correr com o JDK 17 certo sem o instalar. Precisa do Docker Desktop aberto.

```bash
docker build -t repara-santos .
docker run -it --rm -v "$PWD/dados:/app/dados" repara-santos
```

No Windows, o segundo comando fica:

```powershell
docker run -it --rm -v "${PWD}/dados:/app/dados" repara-santos
```

- O `docker build` compila, corre os testes JUnit e gera o `ReparaSantos.jar`. Se algum teste falhar, a imagem não é criada.
- O `-v` liga a pasta `dados/` do computador à do container, por isso os `.dat` ficam gravados fora do Docker.
- A janela Swing (opção 14) não abre no Docker, porque o container não tem ecrã. O programa avisa e o menu continua.

## Relatório e apresentação (LaTeX)

```bash
tectonic -o relatorio relatorio/main.tex
tectonic -o relatorio relatorio/apresentacao.tex
```

Os PDFs ficam em `relatorio/main.pdf` e `relatorio/apresentacao.pdf`. A pasta `relatorio/exemplo/` não se mexe.
