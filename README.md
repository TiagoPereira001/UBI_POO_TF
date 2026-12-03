![Universidade da Beira Interior](relatorio/imagens/ubi-banner.png)

# Repara Santos

Trabalho prático de Programação Orientada a Objetos, UBI, 2026/2027. Tema 8, oficina de manutenção.

Tiago Bolota (54254) e Tiago Pereira (55019).

Aplicação de gestão de oficina em Java 17 com menu de consola obrigatório (opções 0 a 14 por grupos), estatísticas na opção 13, janela Swing opcional na opção 14, gravação em ficheiro com `File` e `ObjectStreams`, 33 testes unitários em JUnit 4, JavaDoc e executável `ReparaSantos.jar`.

## Estrutura das pastas

No GitHub (e no ZIP de entrega) ficam só:

- `src/`: código-fonte Java (9 classes)
- `test/`: testes unitários JUnit 4 (6 classes de teste)
- `lib/`: bibliotecas JUnit 4 (`junit-4.13.1.jar` e `hamcrest-core-1.3.jar`)
- `relatorio/`: relatório (`main.tex` e `main.pdf`), apresentação (`apresentacao.tex` / `.pdf`), imagens e exemplo do ano passado
- `enunciado/`: enunciado da disciplina
- `README.md`, `COMANDOS.md`, `MANIFEST.MF`, `.gitignore`

Só no computador (ignorados no git): `privado/` (guia da defesa, aulas teóricas, notas), `dados/`, `out/`, `out_test/`, `doc/`, `ReparaSantos.jar`, `.idea/`.

## Correr

Na pasta do projeto, com JDK 17. No Mac, se o `java` não aparecer: `export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"`.

Compilar e correr no Mac:

```bash
mkdir -p out
javac --release 17 -encoding UTF-8 -d out src/*.java
java -cp out Main
```

Compilar e correr no Windows (PowerShell):

```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
javac --release 17 -encoding UTF-8 -d out src\*.java
java -cp out Main
```

Gerar e correr o executável `.jar` (Mac e Windows):

```bash
jar cfm ReparaSantos.jar MANIFEST.MF -C out .
java -jar ReparaSantos.jar
```

Correr os testes JUnit 4 no Mac (no Windows usar `;` em vez de `:`):

```bash
mkdir -p out_test
javac --release 17 -encoding UTF-8 -cp "out:lib/junit-4.13.1.jar" -d out_test test/*.java
java -cp "out:out_test:lib/junit-4.13.1.jar:lib/hamcrest-core-1.3.jar" org.junit.runner.JUnitCore PecaTest PessoaTest ReparacaoTest PedidoPecaTest ValidacoesTest EstatisticasTest
```

Ao arrancar, o programa lê `dados/clientes.dat`, `dados/pecas.dat`, `dados/reparacoes.dat`, `dados/tecnicos.dat` e `dados/pedidos.dat`. A lista completa de comandos (limpar, JavaDoc, LaTeX) está em `COMANDOS.md`.

## Menu (0 a 14, por grupos)

Clientes:
1. Adicionar cliente
2. Listar clientes
3. Consultar reparações por telemóvel

Reparações:
4. Receber aparelho
5. Listar reparações
6. Gerir uma reparação (submenu aberto até 0: 1 orçamento, 2 autorizar em dias/horas/minutos, 3 recusar, 4 técnico, 5 usar peça, 6 horas, 7 mudar estado, 8 ver detalhe do custo, 0 voltar)

Técnicos:
7. Adicionar técnico
8. Listar técnicos (com reparações em curso)

Peças e fornecedores:
9. Adicionar peça
10. Listar peças
11. Stock e preço de uma peça
12. Pedidos a fornecedores (novo pedido, listar, receber pedido)

Estatísticas:
13. Ver estatísticas (peças mais/menos usadas, volume por cliente, faturação dia/semana/mês, reparações por estado)

Outros:
14. Abrir janela Swing
0. Sair

## Docker (opcional)

Também dá para correr a consola em Docker, como alternativa: `docker build -t repara-santos .` e `docker run -it --rm -v "$PWD/dados:/app/dados" repara-santos`. A janela Swing só abre fora do Docker. Mais detalhes em `COMANDOS.md`.

## Classes em `src/`

- `src/Pessoa.java`: classe abstrata serializável com nome, telemóvel, método abstrato `getTipo()` e validações `erroNome`, `erroTelemovel` e `protected static digitosCertos`
- `src/Cliente.java`: estende `Pessoa`, guarda NIF e morada, valida NIF em `erroNif` (usa `digitosCertos` por herança), tem construtor de cópia (sobrecarga) e `@Override` de `getTipo()` e `toString()`
- `src/Tecnico.java`: estende `Pessoa`, guarda especialidade e preço por hora, com `@Override` de `getTipo()` e `toString()`
- `src/Custeavel.java`: interface com `custo()` e método `default custoEmEuros()`
- `src/Reparacao.java`: implementa `Serializable` e `Custeavel`; gere aparelho, tipo (`Telemóvel`, `Computador`, `Eletrodoméstico`, `Outro`), estado, data limite, orçamento, autorização com prazo em dias, horas e minutos (`dd-MM-yyyy HH:mm`), técnico, peças usadas, horas, custo total (com `Locale.US`) e `detalheCusto()` com aviso se passar o orçamento; sobrecarga nos construtores, em `usarPeca` e em `autorizar`
- `src/PedidoPeca.java`: implementa `Serializable` e `Custeavel`; gere pedidos a fornecedores e `receber(Peca)` aumenta o stock
- `src/Peca.java`: nome, preço, stock e contador `vezesUsada` (`getVezesUsada`, `contarUso`); `baixar` não deixa o stock negativo, `aumentar` soma e `setPreco` recusa valores menores ou iguais a zero
- `src/Main.java`: menu 0 a 14 por grupos (submenus de reparação e stock divididos num método por opção), estatísticas (`textoEstatisticas` com `vezesUsada` e arrays simples), `mostrar(Pessoa)` (ligação dinâmica), `reparacoesEmCurso(Tecnico)`, validações de teclado (`erroPreco`, `erroQuantidade`, `erroData`, `erroVazio`) e gravação com `try-with-resources`
- `src/Janela.java`: janela Swing opcional aberta na opção 14, com cinco separadores (Clientes, Reparações, Técnicos, Peças e fornecedores, Estatísticas); usa as validações de `Pessoa`, `Cliente` e `Main`, escolhe o tipo de aparelho e o cliente em listas, tem um calendário para a data limite e volta a ler as listas quando se muda de separador

## Commits

Sem emojis: `tipo: descrição curta`. Por exemplo `feat: adicionar classe cliente`.

## Relatório

LaTeX em `relatorio/main.tex` (máximo 10 páginas). O exemplo do ano passado em `relatorio/exemplo/` não se altera.
