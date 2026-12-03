# TheStrongestBosses (Final version, descontinuado) — porte não oficial para Minecraft 1.20.1 (Forge)

Este branch é um **porte não oficial, só para testes**, do mod **TheStrongestBosses** ("The Strongest", versão final, descontinuada), feito por **RandomDude** com o MCreator para o Minecraft **1.18.2**. Aqui ele foi adaptado para o **Minecraft 1.20.1 com Forge 47**.

- Autor original: RandomDude (feito com o MCreator — https://mcreator.net)
- Licença do mod original: **Academic Free License v3.0** (declarada no próprio mod). Este porte segue a mesma licença e não é endossado pelo autor original.
- O código veio do `.jar` 1.18.2 descompilado (Vineflower; os modelos com CFR). Os nomes internos (SRG) foram traduzidos para os oficiais com o MCPConfig + mapeamentos da Mojang (`ferramentas/mapear.py`, workflow "Mapas"), e então adaptado à API da 1.20.1 (`ferramentas/portar_mcreator*.py` para a parte mecânica).

## O que mudou no porte
- **Mundo:** as 6 dimensões, os 11 biomas, as árvores dos biomas míticos, os minérios e as estruturas foram refeitos no formato de dados da 1.20 (`data/the_strongest/worldgen`, `data/the_strongest/forge/biome_modifier`), gerados a partir do código original (`ferramentas/gerar_mundo.py`): mesmas cores, músicas, criaturas, árvores, terreno e chances.
- Minérios usam o tipo `minecraft:ore` direto nos dados (mesmos blocos base, tamanhos e alturas).
- Portais: o ponto de interesse de cada portal é registrado do jeito da 1.20.
- Abas do criativo do jeito da 1.20 (a aba "Infinite Power Tools" e os itens que iam nas abas do jogo continuam nelas; os ovos vão para a aba de ovos).
- Danos, explosões, telas, sobreposições da tela (barras de vida dos chefes), armaduras, blocos (sem `Material`) e sons atualizados para a API da 1.20.

## Atenção
Como no original, os chefes deste mod são extremamente fortes e alguns mexem no mundo inteiro. Teste num mundo de testes.

## Compilar
O GitHub Actions compila a cada push (workflow "Compilar mod"); o `.jar` fica em *Artifacts* da execução.
