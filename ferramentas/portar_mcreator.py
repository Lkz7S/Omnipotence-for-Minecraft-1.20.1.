"""Porte automático de um mod MCreator 1.18.2 (descompilado) para Forge 1.20.1: a parte mecânica.

Uso: python3 portar_mcreator.py <projeto> <pasta descompilada original> <tabela.tsv> [<tabela2.tsv> ...]

1) troca os nomes SRG (m_/f_) pelos oficiais (os da 1.20.1 quando o membro ainda existe; senão os da 1.18.2);
2) reescritas de API que são sempre iguais (textos, danos, explosões, comandos, pacote de criação...);
3) tira o .tab(...) dos itens e guarda em abas.json qual aba cada classe usava;
4) põe @Override nos métodos que eram SRG no original (sobrescreviam o jogo), para o javac acusar os que mudaram.
"""
import glob
import json
import os
import re
import sys

MANUAL = {
    'm_129880_': 'getLevel', 'm_129892_': 'getCommands', 'm_157427_': 'setShader', 'm_157429_': 'setShaderColor',
    'm_157456_': 'setShaderTexture', 'm_69416_': 'blendFuncSeparate', 'm_69453_': 'defaultBlendFunc',
    'm_69458_': 'depthMask', 'm_69461_': 'disableBlend', 'm_69465_': 'disableDepthTest', 'm_69478_': 'enableBlend',
    'm_69482_': 'enableDepthTest',
}
DT = {'FALL': 'FALL', 'CACTUS': 'CACTUS', 'DROWN': 'DROWN', 'LIGHTNING_BOLT': 'LIGHTNING_BOLT',
      'ANVIL': 'FALLING_ANVIL', 'DRAGON_BREATH': 'DRAGON_BREATH', 'WITHER': 'WITHER',
      'OUT_OF_WORLD': 'FELL_OUT_OF_WORLD', 'GENERIC': 'GENERIC', 'IN_FIRE': 'IN_FIRE', 'ON_FIRE': 'ON_FIRE',
      'LAVA': 'LAVA', 'HOT_FLOOR': 'HOT_FLOOR', 'IN_WALL': 'IN_WALL', 'CRAMMING': 'CRAMMING',
      'STARVE': 'STARVE', 'MAGIC': 'MAGIC', 'FLY_INTO_WALL': 'FLY_INTO_WALL', 'SWEET_BERRY_BUSH': 'SWEET_BERRY_BUSH',
      'FREEZE': 'FREEZE', 'FALLING_BLOCK': 'FALLING_BLOCK', 'FALLING_STALACTITE': 'FALLING_STALACTITE',
      'STALAGMITE': 'STALAGMITE', 'DRY_OUT': 'DRY_OUT'}
DS = {'GENERIC': 'generic', 'OUT_OF_WORLD': 'fellOutOfWorld', 'MAGIC': 'magic', 'IN_FIRE': 'inFire',
      'ON_FIRE': 'onFire', 'LAVA': 'lava', 'FALL': 'fall', 'WITHER': 'wither', 'LIGHTNING_BOLT': 'lightningBolt',
      'DROWN': 'drown', 'STARVE': 'starve', 'CACTUS': 'cactus', 'IN_WALL': 'inWall', 'DRAGON_BREATH': 'dragonBreath',
      'FREEZE': 'freeze', 'HOT_FLOOR': 'hotFloor', 'CRAMMING': 'cramming', 'FLY_INTO_WALL': 'flyIntoWall',
      'ANVIL': 'anvil', 'SWEET_BERRY_BUSH': 'sweetBerryBush', 'DRY_OUT': 'dryOut'}


def add_import(s, imp):
    if re.search(r'^import ' + re.escape(imp) + ';', s, re.M):
        return s
    m = re.search(r'^package [^;]+;\n', s, re.M)
    return s[:m.end()] + '\nimport ' + imp + ';' + s[m.end():]


def rm_import(s, imp):
    return re.sub(r'^import ' + re.escape(imp) + ';\n', '', s, flags=re.M)


def ler_tabelas(arquivos):
    m18, m20 = {}, {}
    for a in arquivos:
        for l in open(a, encoding='utf-8'):
            p = l.rstrip('\n').split('\t')
            if p[0] == 'MAPA':
                (m18 if p[1] == '1.18.2' else m20)[p[2]] = p[3]
    return m18, m20


def main():
    proj, orig, tabelas = sys.argv[1], sys.argv[2], sys.argv[3:]
    m18, m20 = ler_tabelas(tabelas)
    nome = lambda srg: m20.get(srg) or m18.get(srg) or MANUAL.get(srg) or srg
    java = os.path.join(proj, 'src/main/java')
    abas = {}
    for f in glob.glob(java + '/**/*.java', recursive=True):
        s = open(f, encoding='utf-8').read()
        o = s
        s = re.sub(r'^/\*\n \* Decompiled with CFR.*?\*/\n', '', s, flags=re.S)
        s = re.sub(r'\b[mf]_\d+_\b', lambda mm: nome(mm.group(0)), s)
        if 'TextComponent' in s or 'TranslatableComponent' in s:
            s = re.sub(r'new TextComponent\(', 'Component.literal(', s)
            s = re.sub(r'new TranslatableComponent\(', 'Component.translatable(', s)
            s = rm_import(s, 'net.minecraft.network.chat.TextComponent')
            s = rm_import(s, 'net.minecraft.network.chat.TranslatableComponent')
            s = add_import(s, 'net.minecraft.network.chat.Component')
        s = re.sub(r'\.broadcastMessage\(((?:[^;])*?), ChatType\.SYSTEM, Util\.NIL_UUID\)', r'.broadcastSystemMessage(\1, false)', s)
        s = re.sub(r'\(\w+\)\s*source == DamageSource\.(\w+)', lambda m: 'source.is(DamageTypes.%s)' % DT[m.group(1)], s)
        s = re.sub(r'source == DamageSource\.(\w+)', lambda m: 'source.is(DamageTypes.%s)' % DT[m.group(1)], s)
        s = s.replace('source.isExplosion()', 'source.is(DamageTypeTags.IS_EXPLOSION)')
        s = s.replace('source.isFire()', 'source.is(DamageTypeTags.IS_FIRE)')
        s = s.replace('source.isProjectile()', 'source.is(DamageTypeTags.IS_PROJECTILE)')
        # alvo.hurt(DamageSource.X, n)  ->  alvo.hurt(alvo.damageSources().x(), n)
        s = re.sub(r'\b(\w+)\.hurt\(\(?(?:DamageSource\))?DamageSource\.(\w+),',
                   lambda m: '%s.hurt(%s.damageSources().%s(),' % (m.group(1), m.group(1), DS[m.group(2)]) if m.group(2) in DS else m.group(0), s)
        if 'DamageTypes.' in s:
            s = add_import(s, 'net.minecraft.world.damagesource.DamageTypes')
        if 'DamageTypeTags.' in s:
            s = add_import(s, 'net.minecraft.tags.DamageTypeTags')
        s = s.replace('Explosion.BlockInteraction.BREAK', 'Level.ExplosionInteraction.TNT')
        s = s.replace('Explosion.BlockInteraction.DESTROY', 'Level.ExplosionInteraction.TNT')
        s = s.replace('Explosion.BlockInteraction.NONE', 'Level.ExplosionInteraction.NONE')
        if 'Level.ExplosionInteraction' in s:
            s = add_import(s, 'net.minecraft.world.level.Level')
        s = s.replace('.performCommand(', '.performPrefixedCommand(')
        if 'getAddEntityPacket' in s:
            s = re.sub(r'public Packet<\?> getAddEntityPacket\(\)', 'public Packet<ClientGamePacketListener> getAddEntityPacket()', s)
            s = add_import(s, 'net.minecraft.network.protocol.game.ClientGamePacketListener')
        s = s.replace('ForgeRegistries.ENTITIES', 'ForgeRegistries.ENTITY_TYPES')
        s = s.replace('ForgeRegistries.CONTAINERS', 'ForgeRegistries.MENU_TYPES')
        s = s.replace('ForgeRegistries.BLOCK_ENTITIES', 'ForgeRegistries.BLOCK_ENTITY_TYPES')
        s = re.sub(r'EntityType\.Builder\.of\((\w+)::new, \(MobCategory\)', r'EntityType.Builder.<\1>of(\1::new, ', s)
        tabs = re.findall(r'\.tab\(([^)]*)\)', s)
        if tabs:
            abas[os.path.relpath(f, java)] = sorted(set(tabs))
        s = re.sub(r'\.tab\([^)]*\)', '', s)
        if s != o:
            open(f, 'w', encoding='utf-8').write(s)
    json.dump(abas, open(os.path.join(proj, 'abas.json'), 'w'), indent=1)
    # @Override no que era SRG no original
    total = 0
    for f in glob.glob(orig + '/**/*.java', recursive=True):
        rel = os.path.relpath(f, orig)
        p = os.path.join(java, rel)
        if not os.path.exists(p):
            continue
        s = open(f, encoding='utf-8').read()
        nomes = set()
        for m in re.finditer(r'^\s+(?:public|protected)\s+(?:final\s+)?[\w<>\[\]?,. ]+\s+(m_\d+_)\(', s, re.M):
            nomes.add(nome(m.group(1)))
        if not nomes:
            continue
        t = open(p, encoding='utf-8').read()
        for n in nomes:
            def anotar(mm, t=t):
                nonlocal total
                if t[max(0, mm.start() - 40):mm.start()].rstrip().endswith('@Override'):
                    return mm.group(0)
                total += 1
                return mm.group(1) + '@Override' + mm.group(1) + mm.group(2)
            t = re.sub(r'(\n[ \t]+)((?:public|protected)\s+(?!static)[\w<>\[\]?,. ]+\s+' + re.escape(n) + r'\()', anotar, t)
        open(p, 'w', encoding='utf-8').write(t)
    print('abas:', len(abas), ' @Override:', total)


if __name__ == '__main__':
    main()
