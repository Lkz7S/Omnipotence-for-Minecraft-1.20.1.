"""Gera a tabela SRG -> nomes oficiais (Mojang) para as versões pedidas, só dos nomes listados.
Uso: python3 mapear.py <pasta do MCPConfig> <lista de nomes SRG> <versão>...
Junta o joined.tsrg do MCPConfig (ofuscado -> SRG) com o client_mappings da Mojang (oficial -> ofuscado)."""
import json, sys, urllib.request

def baixar(url):
    with urllib.request.urlopen(url) as r:
        return r.read()

PRIM = {'int': 'I', 'long': 'J', 'float': 'F', 'double': 'D', 'boolean': 'Z', 'byte': 'B', 'short': 'S', 'char': 'C', 'void': 'V'}

def mojang(versao):
    man = json.loads(baixar('https://piston-meta.mojang.com/mc/game/version_manifest_v2.json'))
    url = next(v['url'] for v in man['versions'] if v['id'] == versao)
    vj = json.loads(baixar(url))
    txt = baixar(vj['downloads']['client_mappings']['url']).decode('utf-8')
    classes = {}  # oficial -> ofuscado
    membros = {}  # ofuscado da classe -> lista
    atual = None
    for linha in txt.splitlines():
        if not linha or linha.startswith('#'):
            continue
        if not linha.startswith(' '):
            of, ob = linha.rstrip(':').split(' -> ')
            classes[of] = ob
            atual = (of, ob)
            membros[ob] = []
        else:
            esq, obf = linha.strip().split(' -> ')
            if '(' in esq:
                tipo_nome, args = esq.split('(', 1)
                args = args.rstrip(')')
                tipo, nome = tipo_nome.split(' ')
                if ':' in tipo:
                    tipo = tipo.split(':')[-1]
                membros[atual[1]].append(('m', nome, tipo, [a for a in args.split(',') if a], obf, atual[0]))
            else:
                tipo, nome = esq.split(' ')
                membros[atual[1]].append(('f', nome, tipo, None, obf, atual[0]))
    return classes, membros

def desc(tipo, classes):
    arr = ''
    while tipo.endswith('[]'):
        arr += '['
        tipo = tipo[:-2]
    if tipo in PRIM:
        return arr + PRIM[tipo]
    return arr + 'L' + classes.get(tipo, tipo).replace('.', '/') + ';'

def tabela(mcp, versao, precisa):
    classes, membros = mojang(versao)
    saida = {}
    atual = None
    for linha in open(f'{mcp}/versions/release/{versao}/joined.tsrg', encoding='utf-8'):
        linha = linha.rstrip('\n')
        if linha.startswith('tsrg2') or linha.startswith('\t\t'):
            continue
        if not linha.startswith('\t'):
            atual = linha.split(' ')[0]
            continue
        p = linha.strip().split(' ')
        if len(p) == 3:  # campo: obf srg id
            obf, srg = p[0], p[1]
            if srg not in precisa or srg in saida:
                continue
            for m in membros.get(atual, []):
                if m[0] == 'f' and m[4] == obf:
                    saida[srg] = (m[1], m[5])
                    break
        elif len(p) == 4:  # método: obf desc srg id
            obf, d, srg = p[0], p[1], p[2]
            if srg not in precisa or srg in saida:
                continue
            for m in membros.get(atual, []):
                if m[0] != 'm' or m[4] != obf:
                    continue
                dm = '(' + ''.join(desc(a, classes) for a in m[3]) + ')' + desc(m[2], classes)
                if dm == d:
                    saida[srg] = (m[1], m[5])
                    break
    return saida

if __name__ == '__main__':
    mcp, lista = sys.argv[1], sys.argv[2]
    precisa = set(open(lista).read().split())
    for versao in sys.argv[3:]:
        t = tabela(mcp, versao, precisa)
        print(f'### {versao}: {len(t)} de {len(precisa)}')
        for srg in sorted(t):
            print(f'MAPA\t{versao}\t{srg}\t{t[srg][0]}\t{t[srg][1]}')
        for srg in sorted(precisa - set(t)):
            print(f'FALTA\t{versao}\t{srg}')
