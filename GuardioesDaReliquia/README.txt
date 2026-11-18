GUARDIOES DA RELIQUIA — ESTRUTURA SIMPLES

A estrutura foi simplificada: existe apenas a pasta src e, dentro dela,
somente três pacotes diretamente acessíveis:
- dominio
- interfacegrafica
- persistencia

Isso mantém a separação de responsabilidades exigida pela professora,
sem criar várias subpastas dentro dos pacotes.

COMO ABRIR NO ECLIPSE
1. Extraia o ZIP.
2. No Eclipse, escolha File > New > Java Project.
3. Nome: GuardioesDaReliquia.
4. Desmarque a opção de criar module-info.java, se aparecer.
5. Clique em Finish.
6. Copie a pasta src que veio no ZIP para dentro do projeto criado.
7. Se o Eclipse perguntar, confirme a cópia.

IMPORTANTE
Esta é uma estrutura inicial com classes e métodos-base. Os comentários TODO
indicam onde implementar as regras. Ainda não é o jogo completo.
Os testes JUnit devem ser adicionados depois, configurando JUnit 5 no projeto.

A estrutura respeita os três pacotes principais pedidos:
domínio, interface gráfica e persistência.
