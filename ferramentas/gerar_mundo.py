"""Gera os dados de mundo da 1.20.1 do The Strongest a partir do código/JSON 1.18.2.
Dimensões (slide -> gradientes), tipos de dimensão, biomas (JSON), árvores/grama (configured+placed),
minérios e estruturas (configured+placed+biome modifiers)."""
import json, os, re, glob
P = '/home/claude/strongest-1201'
J = P + '/src/main/java/net/mcreator/overpoweredbossesmod'
D = P + '/src/main/resources/data/the_strongest'
os.makedirs(D + '/worldgen/biome', exist_ok=True)
os.makedirs(D + '/worldgen/configured_feature', exist_ok=True)
os.makedirs(D + '/worldgen/placed_feature', exist_ok=True)
os.makedirs(D + '/forge/biome_modifier', exist_ok=True)

def salvar(caminho, obj):
    with open(caminho, 'w', encoding='utf-8') as f:
        json.dump(obj, f, indent=2, ensure_ascii=False)

def snake(nome):
    return re.sub(r'(?<!^)(?=[A-Z])', '_', nome).lower()

# ---------- registros: campo -> nome ----------
def registro(arquivo):
    s = open(arquivo, encoding='utf-8').read()
    return dict(re.findall(r'RegistryObject<[^>]*>+ (\w+) = (?:\w+\.)?(?:REGISTRY\.)?register\(\s*"([a-z0-9_./]+)"', s))
BLOCOS = registro(J + '/init/TheStrongestModBlocks.java')
ENTIDADES = registro(J + '/init/TheStrongestModEntities.java')

def bloco(expr):
    m = re.search(r'TheStrongestModBlocks\.(\w+)', expr)
    if m:
        return 'the_strongest:' + BLOCOS[m.group(1)]
    m = re.search(r'Blocks\.(\w+)', expr)
    return 'minecraft:' + m.group(1).lower()

# ---------- dimensões ----------
def lerp(g, alvo, f):
    return {"type": "minecraft:add", "argument1": alvo,
            "argument2": {"type": "minecraft:mul", "argument1": g, "argument2": {"type": "minecraft:add", "argument1": f, "argument2": -alvo}}}

def grad(fy, fv, ty, tv):
    return {"type": "minecraft:y_clamped_gradient", "from_y": fy, "from_value": fv, "to_y": ty, "to_value": tv}

def tirar_slide(no, n):
    if isinstance(no, dict):
        if no.get('type') == 'minecraft:slide':
            f = tirar_slide(no['argument'], n)
            ch = n['size_vertical'] * 4
            cy = n['height'] // ch
            y0 = n['min_y']
            top, bot = n['top_slide'], n['bottom_slide']
            if top['size'] > 0:
                f = lerp(grad(y0 + (cy - top['offset'] - top['size']) * ch, 1.0, y0 + (cy - top['offset']) * ch, 0.0), top['target'], f)
            if bot['size'] > 0:
                f = lerp(grad(y0 + bot['offset'] * ch, 0.0, y0 + (bot['offset'] + bot['size']) * ch, 1.0), bot['target'], f)
            return f
        return {k: tirar_slide(v, n) for k, v in no.items()}
    if isinstance(no, list):
        return [tirar_slide(v, n) for v in no]
    return no

BIOMAS_DA_DIMENSAO = {}
ORDEM_ROTEADOR = ["barrier", "fluid_level_floodedness", "fluid_level_spread", "lava", "temperature", "vegetation", "continents",
                  "erosion", "depth", "ridges", "initial_density_without_jaggedness", "final_density", "vein_toggle", "vein_ridged", "vein_gap"]
for f in sorted(glob.glob(D + '/dimension/*.json')):
    d = json.load(open(f))
    g = d['generator']
    s = g['settings']
    n = s['noise']
    r = tirar_slide(s['noise_router'], n)
    novo = {
        "sea_level": s['sea_level'], "disable_mob_generation": s['disable_mob_generation'],
        "aquifers_enabled": s.get('aquifers_enabled', False), "ore_veins_enabled": s.get('ore_veins_enabled', False),
        "legacy_random_source": s.get('legacy_random_source', False),
        "default_block": s['default_block'], "default_fluid": s['default_fluid'],
        "noise": {"min_y": n['min_y'], "height": n['height'], "size_horizontal": n['size_horizontal'], "size_vertical": n['size_vertical']},
        "noise_router": {k: r[k] for k in ORDEM_ROTEADOR},
        "spawn_target": [],
        "surface_rule": s['surface_rule'],
    }
    bs = g['biome_source']
    for b in bs.get('biomes', []):
        if ':' not in b['biome']:
            b['biome'] = 'minecraft:' + b['biome']
    BIOMAS_DA_DIMENSAO[os.path.basename(f)[:-5]] = [b['biome'] for b in bs.get('biomes', [])]
    d['generator'] = {"type": "minecraft:noise", "biome_source": bs, "settings": novo}
    salvar(f, d)
for f in glob.glob(D + '/dimension_type/*.json'):
    t = json.load(open(f))
    t.setdefault("monster_spawn_light_level", {"type": "minecraft:uniform", "value": {"min_inclusive": 0, "max_inclusive": 7}})
    t.setdefault("monster_spawn_block_light_limit", 0)
    salvar(f, t)

# ---------- modificadores de posição ----------
def modificadores(texto):
    out = []
    for m in re.finditer(r'CountPlacement\.of\((\d+)\)|InSquarePlacement\.spread\(\)|SurfaceWaterDepthFilter\.forMaxDepth\((\d+)\)|PlacementUtils\.(HEIGHTMAP\w*)\b|'
                         r'PlacementUtils\.filteredByBlockSurvival\(([^)]*)\)|BiomeFilter\.biome\(\)|NoiseThresholdCountPlacement\.of\(([-\d.]+),\s*(\d+),\s*(\d+)\)|'
                         r'RarityFilter\.onAverageOnceEvery\((\d+)\)|HeightRangePlacement\.(uniform|triangle)\(VerticalAnchor\.absolute\((-?\d+)\),\s*VerticalAnchor\.absolute\((-?\d+)\)\)', texto):
        t = m.group(0)
        if t.startswith('CountPlacement'):
            out.append({"type": "minecraft:count", "count": int(m.group(1))})
        elif t.startswith('InSquare'):
            out.append({"type": "minecraft:in_square"})
        elif t.startswith('SurfaceWater'):
            out.append({"type": "minecraft:surface_water_depth_filter", "max_water_depth": int(m.group(2))})
        elif t.startswith('PlacementUtils.HEIGHTMAP'):
            hm = {"HEIGHTMAP": "MOTION_BLOCKING", "HEIGHTMAP_TOP_SOLID": "OCEAN_FLOOR_WG", "HEIGHTMAP_WORLD_SURFACE": "WORLD_SURFACE_WG", "HEIGHTMAP_OCEAN_FLOOR": "OCEAN_FLOOR"}[m.group(3)]
            out.append({"type": "minecraft:heightmap", "heightmap": hm})
        elif t.startswith('PlacementUtils.filtered'):
            st = {"Name": bloco(m.group(4))}
            if st["Name"].endswith('_sapling'):
                st["Properties"] = {"stage": "0"}
            out.append({"type": "minecraft:block_predicate_filter", "predicate": {"type": "minecraft:would_survive", "state": st}})
        elif t.startswith('BiomeFilter'):
            out.append({"type": "minecraft:biome"})
        elif t.startswith('NoiseThreshold'):
            out.append({"type": "minecraft:noise_threshold_count", "noise_level": float(m.group(5)), "below_noise": int(m.group(6)), "above_noise": int(m.group(7))})
        elif t.startswith('RarityFilter'):
            out.append({"type": "minecraft:rarity_filter", "chance": int(m.group(8))})
        elif t.startswith('HeightRange'):
            out.append({"type": "minecraft:height_range", "height": {"type": "minecraft:" + {"uniform": "uniform", "triangle": "trapezoid"}[m.group(9)], "min_inclusive": {"absolute": int(m.group(10))}, "max_inclusive": {"absolute": int(m.group(11))}}})
    return out

# ---------- decoradores de árvore ----------
DECORADORES = {}
for f in glob.glob(J + '/world/features/treedecorators/*.java'):
    s = open(f).read()
    nome = re.search(r'setRegistryName\("([a-z0-9_]+)"\)', s).group(1)
    DECORADORES[os.path.basename(f)[:-5]] = 'the_strongest:' + nome

# ---------- biomas ----------
PASSOS = ["raw_generation", "lakes", "local_modifications", "underground_structures", "surface_structures", "strongholds",
          "underground_ores", "underground_decoration", "fluid_springs", "vegetal_decoration", "top_layer_modification"]
PADRAO = {
    'addDefaultCarversAndLakes': ({"air": ["minecraft:cave", "minecraft:cave_extra_underground", "minecraft:canyon"]},
                                  [("lakes", "minecraft:lake_lava_underground"), ("lakes", "minecraft:lake_lava_surface")]),
    'addDefaultOres': ({}, [("underground_ores", "minecraft:" + x) for x in
                            "ore_coal_upper ore_coal_lower ore_iron_upper ore_iron_middle ore_iron_small ore_gold ore_gold_lower ore_redstone "
                            "ore_redstone_lower ore_diamond ore_diamond_large ore_diamond_buried ore_lapis ore_lapis_buried ore_copper underwater_magma".split()]),
}
BIOMAS = {}
for f in sorted(glob.glob(J + '/world/biome/*.java')):
    s = open(f).read()
    classe = os.path.basename(f)[:-5]
    reg = open(J + '/init/TheStrongestModBiomes.java').read()
    nome = re.search(r'register\(\s*"([a-z0-9_]+)",\s*\(\) -> ' + classe + r'\.createBiome', reg).group(1)
    cor = lambda metodo: int(re.search(r'\.' + metodo + r'\((-?\d+)\)', s).group(1)) & 0xFFFFFF
    efeitos = {"fog_color": cor('fogColor'), "water_color": cor('waterColor'), "water_fog_color": cor('waterFogColor'),
               "sky_color": cor('skyColor'), "foliage_color": cor('foliageColorOverride'), "grass_color": cor('grassColorOverride')}
    mu = re.search(r'backgroundMusic\(new Music\(new SoundEvent\(new ResourceLocation\("([^"]+)"\)\),\s*(\d+),\s*(\d+),\s*(true|false)\)\)', s)
    if mu:
        efeitos["music"] = {"sound": mu.group(1), "min_delay": int(mu.group(2)), "max_delay": int(mu.group(3)), "replace_current_music": mu.group(4) == 'true'}
    feats = {p: [] for p in PASSOS}
    carvers = {}
    for m in re.finditer(r'BiomeDefaultFeatures\.(\w+)\(', s):
        c, fl = PADRAO[m.group(1)]
        for k, v in c.items():
            carvers.setdefault(k, []).extend(v)
        for passo, pf in fl:
            feats[passo].append(pf)
    for m in re.finditer(r'addFeature\(\s*Decoration\.(\w+),\s*PlacementUtils\.register\(\s*"([^"]+)",(.*?)\n         \)\n      \);', s, re.S):
        passo, idp, corpo = m.group(1).lower(), m.group(2), m.group(3)
        base = idp.split(':')[1]
        if 'Feature.TREE' in corpo:
            tp = re.search(r'new MegaJungleTrunkPlacer\((\d+),\s*(\d+),\s*(\d+)\)', corpo)
            fp = re.search(r'new MegaJungleFoliagePlacer\(ConstantInt\.of\((\d+)\),\s*ConstantInt\.of\((\d+)\),\s*(\d+)\)', corpo)
            sz = re.search(r'new TwoLayersFeatureSize\((\d+),\s*(\d+),\s*(\d+)\)', corpo)
            provs = re.findall(r'BlockStateProvider\.simple\(([^;]*?)\.defaultBlockState\(\)\)', corpo)
            decs = re.findall(r'(\w+Decorator)\.INSTANCE', corpo)
            cfg = {"type": "minecraft:tree", "config": {
                "trunk_provider": {"type": "minecraft:simple_state_provider", "state": {"Name": bloco(provs[0])}},
                "trunk_placer": {"type": "minecraft:mega_jungle_trunk_placer", "base_height": int(tp.group(1)), "height_rand_a": int(tp.group(2)), "height_rand_b": int(tp.group(3))},
                "foliage_provider": {"type": "minecraft:simple_state_provider", "state": {"Name": bloco(provs[1])}},
                "foliage_placer": {"type": "minecraft:jungle_foliage_placer", "radius": int(fp.group(1)), "offset": int(fp.group(2)), "height": int(fp.group(3))},
                "minimum_size": {"type": "minecraft:two_layers_feature_size", "limit": int(sz.group(1)), "lower_size": int(sz.group(2)), "upper_size": int(sz.group(3))},
                "decorators": [{"type": DECORADORES[x]} for x in decs],
                "ignore_vines": False, "force_dirt": False,
                "dirt_provider": {"type": "minecraft:simple_state_provider", "state": {"Name": "minecraft:dirt"}}}}
            salvar(f'{D}/worldgen/configured_feature/{base}.json', cfg)
            alvo = idp
            lista = corpo[corpo.index('.build()'):]
        else:
            vm = re.search(r'VegetationFeatures\.(\w+)', corpo)
            alvo = 'minecraft:' + vm.group(1).lower()
            lista = corpo
        salvar(f'{D}/worldgen/placed_feature/{base}.json', {"feature": alvo, "placement": modificadores(lista)})
        feats[passo].append(idp)
    spawners = {k: [] for k in ["monster", "creature", "ambient", "axolotls", "underground_water_creature", "water_creature", "water_ambient", "misc"]}
    for m in re.finditer(r'addSpawn\(MobCategory\.(\w+),\s*new SpawnerData\((?:\(EntityType\))?(?:EntityType\.(\w+)|TheStrongestModEntities\.(\w+)\.get\(\)),\s*(\d+),\s*(\d+),\s*(\d+)\)\)', s):
        tipo = 'minecraft:' + m.group(2).lower() if m.group(2) else 'the_strongest:' + ENTIDADES[m.group(3)]
        spawners[m.group(1).lower()].append({"type": tipo, "weight": int(m.group(4)), "minCount": int(m.group(5)), "maxCount": int(m.group(6))})
    prec = re.search(r'precipitation\(Precipitation\.(\w+)\)', s).group(1)
    bio = {"has_precipitation": prec != 'NONE',
           "temperature": float(re.search(r'\.temperature\((-?[\d.]+)F\)', s).group(1)),
           "downfall": float(re.search(r'\.downfall\((-?[\d.]+)F\)', s).group(1)),
           "effects": efeitos, "spawners": spawners, "spawn_costs": {}, "carvers": carvers,
           "features": [feats[p] for p in PASSOS]}
    if prec == 'SNOW' and bio['temperature'] >= 0.15:
        bio['temperature'] = 0.0
    salvar(f'{D}/worldgen/biome/{nome}.json', bio)
    BIOMAS[nome] = bio

# ---------- minérios e estruturas ----------
def modificador(nome, biomas, passo, placed):
    salvar(f'{D}/forge/biome_modifier/{nome}.json', {"type": "forge:add_features", "biomes": biomas, "features": placed, "step": passo})

ORES = {
    'godly_ore': ('the_strongest:godly_ore', ['the_strongest:quintessence'], 0, 'the_celestial_dimension',
                  [{"type": "minecraft:count", "count": 1}, {"type": "minecraft:in_square"}, {"type": "minecraft:height_range", "height": {"type": "minecraft:trapezoid", "min_inclusive": {"absolute": 1}, "max_inclusive": {"absolute": 7}}}, {"type": "minecraft:biome"}]),
    'omega_ore': ('the_strongest:omega_ore', ['minecraft:stone'], 5, None,
                  [{"type": "minecraft:count", "count": 3}, {"type": "minecraft:in_square"}, {"type": "minecraft:height_range", "height": {"type": "minecraft:uniform", "min_inclusive": {"absolute": -64}, "max_inclusive": {"absolute": 7}}}, {"type": "minecraft:biome"}]),
    'abyssal_ore': ('the_strongest:abyssal_ore', ['minecraft:obsidian', 'minecraft:crying_obsidian'], 2, 'the_abyss',
                    [{"type": "minecraft:count", "count": 3}, {"type": "minecraft:in_square"}, {"type": "minecraft:height_range", "height": {"type": "minecraft:uniform", "min_inclusive": {"absolute": 1}, "max_inclusive": {"absolute": 8}}}, {"type": "minecraft:biome"}]),
}
for nome, (estado, bases, tam, dim, pl) in ORES.items():
    salvar(f'{D}/worldgen/configured_feature/{nome}.json', {"type": "minecraft:ore", "config": {
        "size": tam, "discard_chance_on_air_exposure": 0.0,
        "targets": [{"target": {"predicate_type": "minecraft:block_match", "block": b}, "state": {"Name": estado}} for b in bases]}})
    salvar(f'{D}/worldgen/placed_feature/{nome}.json', {"feature": f"the_strongest:{nome}", "placement": pl})
    modificador(nome, BIOMAS_DA_DIMENSAO[dim] if dim else "#minecraft:is_overworld", "underground_ores", f"the_strongest:{nome}")

ESTRUTURAS = {
    'obsidian_tower': ('surface_structures', BIOMAS_DA_DIMENSAO['the_abyss']),
    'bedrock_tower': ('surface_structures', BIOMAS_DA_DIMENSAO['the_abyss']),
    'sea_king_lair': ('surface_structures', ['minecraft:warm_ocean', 'minecraft:deep_frozen_ocean']),
    'spider_queen_cave': ('underground_structures', ['minecraft:plains']),
    'galactic_guard_island': ('raw_generation', BIOMAS_DA_DIMENSAO['cosmic_dimension']),
    'cosmic_guard_island': ('underground_structures', BIOMAS_DA_DIMENSAO['cosmic_dimension']),
}
for nome, (passo, biomas) in ESTRUTURAS.items():
    salvar(f'{D}/worldgen/configured_feature/{nome}.json', {"type": f"the_strongest:{nome}", "config": {}})
    salvar(f'{D}/worldgen/placed_feature/{nome}.json', {"feature": f"the_strongest:{nome}", "placement": []})
    modificador(nome, biomas, passo, f"the_strongest:{nome}")
print('dimensões:', BIOMAS_DA_DIMENSAO)
print('biomas:', sorted(BIOMAS))
print('decoradores:', DECORADORES)
