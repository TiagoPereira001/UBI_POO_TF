![Universidade da Beira Interior](relatorio/imagens/ubi-banner.png)

# Repara Santos

Trabalho prático de Programação Orientada a Objetos, UBI, 2026/2027. Tema 8, oficina de manutenção.

Tiago Bolota (54254) e Tiago Pereira (55019).

Aplicação de gestão de oficina em Java 17 com menu de consola obrigatório (opções 0 a 14), janela Swing opcional na opção 9, gravação em ficheiro com `File` e `ObjectStreams`, testes unitários em JUnit 4, JavaDoc e executável `ReparaSantos.jar`.

## Estrutura das pastas

- `src/`: código-fonte Java (9 classes)
- `test/`: testes unitários JUnit 4 (5 classes de teste)
- `lib/`: bibliotecas JUnit 4 (`junit-4.13.1.jar` e `hamcrest-core-1.3.jar`)
- `MANIFEST.MF`: manifesto para gerar o `ReparaSantos.jar`
- `relatorio/`: relatório (`main.tex` e `main.pdf`), apresentação (`apresentacao.tex`), imagens (`relatorio/imagens/`) e exemplo do ano passado (`relatorio/exemplo/`)
- `enunciado/`: enunciado da disciplina
- `dados/`, `out/`, `out_test/`, `doc/`, `ReparaSantos.jar`, `privado/`: gerados localmente e ignorados no git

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
java -cp "out:out_test:lib/junit-4.13.1.jar:lib/hamcrest-core-1.3.jar" org.junit.runner.JUnitCore PecaTest PessoaTest ReparacaoTest PedidoPecaTest ValidacoesTest
```

Ao arrancar, o programa lê `dados/clientes.dat`, `dados/pecas.dat`, `dados/reparacoes.dat`, `dados/tecnicos.dat` e `dados/pedidos.dat`. A lista completa de comandos (limpar, JavaDoc, LaTeX) está em `COMANDOS.md`.

## Menu (0 a 14)

1. Adicionar cliente
2. Listar clientes
3. Adicionar peça
4. Listar peças
5. Adicionar reparação (com tipo de aparelho)
6. Listar reparações
7. Mudar estado de uma reparação
8. Stock e preço de uma peça
9. Abrir janela Swing
10. Adicionar técnico
11. Listar técnicos
12. Gerir uma reparação (orçamento, autorizar, recusar, atribuir técnico, usar peça, registar horas, ver custo)
13. Consultar reparações por telemóvel
14. Pedidos a fornecedores (novo pedido, listar pedidos, receber pedido)
0. Sair

## Classes em `src/`

- `src/Pessoa.java`: classe abstrata serializável com nome, telemóvel e método abstrato `getTipo()`
- `src/Cliente.java`: estende `Pessoa`, guarda NIF e morada, tem construtor de cópia (sobrecarga) e `@Override` de `getTipo()` e `toString()`
- `src/Tecnico.java`: estende `Pessoa`, guarda especialidade e preço por hora, com `@Override` de `getTipo()` e `toString()`
- `src/Custeavel.java`: interface com `custo()` e método `default custoEmEuros()`
- `src/Reparacao.java`: implementa `Serializable` e `Custeavel`; gere aparelho, tipo, estado, data limite, orçamento, autorização, data prevista, técnico, peças usadas, horas e custo total; sobrecarga nos construtores e em `usarPeca`
- `src/PedidoPeca.java`: implementa `Serializable` e `Custeavel`; gere pedidos a fornecedores e `receber(Peca)` aumenta o stock
- `src/Peca.java`: nome, preço e stock; `baixar` não deixa o stock negativo, `aumentar` soma e `setPreco` recusa valores menores ou iguais a zero
- `src/Main.java`: menu 0 a 14, método `mostrar(Pessoa)` (ligação dinâmica), validações `erro*` e gravação com `try-with-resources`
- `src/Janela.java`: janela Swing opcional ligada às listas e validações do `Main`

## O que ainda falta

- Reuniões de validação com a docente nas aulas práticas (funcionalidades, arquitetura e diagrama de classes).
- Capturas de ecrã novas da consola e da janela Swing para o relatório.
- Confirmar com o docente se as estatísticas gerais do enunciado também entram no tema 8.
- Atualização automática da janela Swing quando alteramos dados pela consola.

## Commits

Sem emojis: `tipo: descrição curta`. Por exemplo `feat: adicionar classe cliente`.

## Relatório

LaTeX em `relatorio/main.tex` (máximo 10 páginas). O exemplo do ano passado em `relatorio/exemplo/` não se altera.
