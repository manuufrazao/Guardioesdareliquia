# Guardioes da Reliquia

Projeto academico em Java para uma aventura por turnos. O codigo usa classes, objetos, encapsulamento, heranca, abstracao, polimorfismo, composicao, excecoes, Swing e arquivos locais.

## Requisitos

- Java JDK 17 ou superior.
- Eclipse com suporte a projetos Maven, ou Visual Studio Code com Extension Pack for Java.
- Maven para executar os testes e gerar novamente os artefatos.

O jogo em si usa somente bibliotecas que ja acompanham o Java. O JUnit 5 e usado apenas nos testes.

## Abrir no Eclipse

1. Extraia a pasta `guardioes-da-reliquia`.
2. Abra o Eclipse.
3. Acesse `File > Import > Maven > Existing Maven Projects`.
4. Selecione a pasta extraida e finalize a importacao.
5. Aguarde o Eclipse reconhecer as dependencias do `pom.xml`.
6. Abra `src/main/java/interfacegrafica/Main.java` e execute `Run As > Java Application`.

## Abrir no VS Code

1. Extraia a pasta do projeto.
2. Abra o VS Code e escolha `File > Open Folder`.
3. Selecione a pasta que contem o arquivo `pom.xml`.
4. Instale o `Extension Pack for Java`, caso ainda nao esteja instalado.
5. Aguarde a importacao do projeto Maven.
6. Abra `Main.java` e clique em `Run`, ou use a configuracao `Executar Guardioes da Reliquia` em `Run and Debug`.

O projeto usa Maven para manter a mesma estrutura e as mesmas dependencias nas duas IDEs. Nao mantenha duas copias diferentes das classes.

## Executar o jogo

- Nas IDEs: execute a classe `interfacegrafica.Main`.
- Pelo JAR: abra o terminal na pasta do projeto e execute `java -jar GuardioesDaReliquia.jar`.

O JAR incluido foi compilado com Java 17 e nao precisa de bibliotecas externas para iniciar o jogo.

## Testar e gerar novamente

No terminal, dentro da pasta do projeto:

```bash
mvn test
mvn package
mvn javadoc:javadoc
```

- Os testes ficam em `src/test/java` e nao abrem a interface.
- O JAR gerado pelo Maven fica em `target/guardioes-da-reliquia-1.0.jar`.
- O Javadoc gerado pelo Maven fica em `target/site/apidocs/index.html`.

## Como jogar

1. Informe o nome e escolha Guerreiro, Arqueiro ou Mago.
2. Use os botoes Atacar, Defender, Habilidade especial ou Usar pocao.
3. Depois de uma acao valida, o inimigo responde automaticamente se ainda estiver vivo.
4. Quando derrotar um inimigo, voce pode usar pocoes antes de clicar em `Proximo encontro`.
5. Vença os tres encontros para recuperar a reliquia. Se a vida chegar a zero, a partida termina.
6. Use `Nova partida`, `Salvar`, `Carregar` e `Ranking` conforme necessario.
7. O botao `Pasta de dados` permite escolher onde os arquivos de ranking ficam. Os caminhos podem conter espacos e acentos.

## Regras e formulas

- Guerreiro: 120 de vida, 15 de ataque e 30 de recurso. Habilidade: custa 10 e causa 30 de dano.
- Arqueiro: 90 de vida, 18 de ataque e 20 de recurso. Habilidade: custa 8 e causa 36 de dano.
- Mago: 80 de vida, 12 de ataque e 60 de recurso. Habilidade: custa 15 e causa 36 de dano.
- Inimigos: Goblin (55 de vida e 9 de ataque), Orc (75 e 13) e Guardiao Chefe (110 e 17).
- O ataque normal causa o valor de ataque base do personagem. A habilidade usa o valor definido na subclasse.
- Defender reduz pela metade o proximo dano recebido, arredondando para cima, e depois a defesa termina.
- O Goblin ataca com multiplicador 1; Orc e Chefe usam multiplicador 2. Se o jogador estiver com 30% da vida maxima ou menos, o inimigo ataca. Caso contrario, se o inimigo estiver com 30% ou menos, ele defende. Se nenhuma condicao ocorrer, realiza o ataque normal.
- Cada personagem comeca com duas pocoes, cada uma recuperando 30 pontos de vida. A cura nunca ultrapassa a vida maxima.
- Uma acao valida durante o combate conta um turno. O inimigo responde no mesmo fluxo, se continuar vivo. Uma pocao usada entre encontros nao consome turno nem provoca resposta do inimigo.
- Pontuacao: cada encontro vencido concede `100 x numero do encontro`; a vitoria final concede mais 500 pontos; a vida restante e somada ao total. A pontuacao nunca fica negativa.
- Ranking: pontuacao em ordem decrescente; em caso de empate, nome em ordem alfabetica, sem diferenciar maiusculas e minusculas.

## Arquivos

- Salvamento da partida: arquivo binario com cabecalho `GUARDIOES_DA_RELIQUIA_V1` seguido do objeto `Partida` serializado.
- Ranking: arquivo binario com cabecalho `GUARDIOES_RANKING_V1` seguido da lista de registros.
- Os dois arquivos sao gravados primeiro com extensao `.tmp`; somente depois de terminar a gravacao o arquivo de destino e substituido.
- Por padrao, os dados ficam em `GuardioesDaReliquia` dentro da pasta do usuario. O jogo permite escolher outra pasta para os dados.

## Organizacao das pastas

- `src/main/java/dominio`: personagens, inimigos, partida, inventario e regras.
- `src/main/java/interfacegrafica`: telas e classe principal Swing.
- `src/main/java/persistencia`: salvamento, carregamento e ranking.
- `src/test/java`: testes automatizados JUnit.
- `docs/diagrama-de-classes.md`: diagrama simplificado.
- `docs/apidocs`: documentacao HTML das classes.
- `dados-exemplo`: exemplo de arquivo salvo.

## Conceitos para revisar antes da apresentacao

- `Personagem` e `Inimigo` sao classes abstratas.
- `Guerreiro`, `Arqueiro` e `Mago` herdam de `Personagem` e sobrescrevem os metodos abstratos.
- `Partida` tem um personagem, um inventario e um inimigo atual (composicao).
- O metodo `usarHabilidadeEspecial` e chamado por uma referencia `Personagem`, e a implementacao executada depende da classe concreta (polimorfismo).
- A interface Swing nao calcula o combate: ela chama os metodos de `Partida` e atualiza os componentes na tela.
- As excecoes proprias avisam quando uma acao nao pode ser feita ou quando falta recurso.

**Importante:** a dupla deve executar os testes nas proprias IDEs e revisar o codigo. A professora pode pedir que qualquer parte seja localizada e explicada individualmente.
