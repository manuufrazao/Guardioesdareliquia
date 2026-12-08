# Parte do projeto - comportamento dos inimigos

## Classes envolvidas

- `Goblin.java`: completar a decisao de atacar ou defender.
- `Orc.java`: completar a decisao de atacar ou defender.
- `Chefe.java`: completar a decisao de atacar ou defender.
- `Inimigo.java`: classe base. Ela ja recebeu os recursos de vida maxima e defesa para que as outras classes possam utiliza-los.

## Regra solicitada

1. Se o jogador estiver com 30% da vida ou menos, o inimigo ataca.
2. Caso contrario, se o proprio inimigo estiver com 30% da vida ou menos, ele defende.
3. Se nenhuma das condicoes acontecer, o inimigo realiza seu ataque normal.

A primeira condicao tem prioridade. Portanto, se jogador e inimigo estiverem com pouca vida ao mesmo tempo, o inimigo ataca.

## O que falta fazer

Os metodos `decidirAcao(Personagem jogador)` das classes Goblin, Orc e Chefe possuem comentarios `TODO`. Complete os metodos usando `if`, `else if` e `else`, sem criar estruturas avancadas.

- Goblin: ataque com multiplicador `1`.
- Orc: ataque com multiplicador `2`.
- Chefe: ataque com multiplicador `2`.
- Para defender, utilize `defender()`.

Para calcular 30% da vida, compare a vida atual com `getVidaMaxima() * 0.30`. O jogador possui `getVida()` e `getVidaMaxima()`.

## Importante

Nao altere as outras classes do projeto sem combinar com o responsavel. Depois de completar os metodos, execute os testes e confira os tres comportamentos no combate.
