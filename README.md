# The Omnipotent Mod (I AM THAT I AM) V.2.0 — porte não oficial para Minecraft 1.20.1 (Forge)

Este branch é um **porte não oficial, só para testes**, do mod **The Omnipotent Mod (I AM THAT I AM) V.2.0**, feito por **ACER** com o MCreator para o Minecraft **1.18.2**. O mod original foi descontinuado; aqui ele foi adaptado para o **Minecraft 1.20.1 com Forge 47**.

- Autor original: ACER (feito com o MCreator — https://mcreator.net)
- Licença do mod original: **Academic Free License v3.0** (declarada no próprio mod). Este porte segue a mesma licença e não é endossado pelo autor original.
- O código veio do `.jar` 1.18.2 descompilado; os nomes internos (SRG) foram traduzidos para os nomes oficiais com o MCPConfig + mapeamentos da Mojang (`ferramentas/mapear.py`), e então adaptado à API da 1.20.1.

## O que mudou no porte
- Abas do criativo registradas do jeito da 1.20 (as mesmas duas abas, mais as armaduras na aba de Combate).
- Danos (queda, cacto, raio, explosão...) passaram a usar os tipos de dano da 1.20; os dois danos com nome próprio do mod viraram tipos de dano em JSON (`data/the_omnipotent_mod/damage_type`).
- Telas, sobreposições da tela e efeitos usam a API de desenho da 1.20 (`GuiGraphics`).
- Armaduras usam `ArmorItem.Type`.
- A dimensão "The Creator Dimension" foi reescrita no formato de geração de mundo da 1.20.1 (mesmo terreno do End, mesmo bioma e mesmas regras de superfície).
- Ovos novos para os 11 chefes que no original só apareciam com `/summon` (The Creator, The Destroyer, I AM THAT I AM, Error, The Omnipotent God, Hacker324, Xtrotost, God of Story, Transcendent God, Stairway to Heaven Final Form e The Terminus), na aba dos chefes. Os nomes já estavam nas traduções do mod original.
- O "Dummy" nasce naturalmente no Overworld por um biome modifier (antes era pelo `BiomeLoadingEvent`, que não existe mais).

## Atenção
Como no original, alguns chefes executam comandos fortes no mundo: `kill @a`, `kill @e`, `clear @a`, `gamemode adventure @a`, `difficulty hard`, `kick @a` e outros. Teste num mundo de testes.

## Compilar
O GitHub Actions compila a cada push (workflow "Compilar mod"); o `.jar` fica em *Artifacts* da execução.
