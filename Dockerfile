# Forma secundária de correr o projeto: compila, corre os testes JUnit e abre o menu da consola.
# A janela Swing não abre aqui, porque o container não tem ecrã.
FROM eclipse-temurin:17-jdk
# para os acentos do menu aparecerem bem no terminal
ENV LANG=C.UTF-8
WORKDIR /app
COPY src/ src/
COPY test/ test/
COPY lib/ lib/
COPY MANIFEST.MF .
# se algum teste falhar, a imagem não é criada
RUN javac -encoding UTF-8 -d out src/app/*.java src/modelo/*.java src/gui/*.java src/persistencia/*.java \
 && javac -encoding UTF-8 -cp "out:lib/junit-4.13.1.jar" -d out_test test/*.java \
 && java -cp "out:out_test:lib/junit-4.13.1.jar:lib/hamcrest-core-1.3.jar" org.junit.runner.JUnitCore EstatisticasTest PecaTest PessoaTest ReparacaoTest PedidoPecaTest ValidacoesTest \
 && jar cfm ReparaSantos.jar MANIFEST.MF -C out .
CMD ["java", "-jar", "ReparaSantos.jar"]
