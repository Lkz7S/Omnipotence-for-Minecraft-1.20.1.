"""Segunda passada genérica (depois do portar_mcreator.py): Random, listas, registros, modelos, camadas de armadura."""
import re,glob,sys,os
def add_import(s, imp):
    if re.search(r'^import '+re.escape(imp)+';', s, re.M): return s
    m=re.search(r'^package [^;]+;\n', s, re.M)
    return s[:m.end()]+'\nimport '+imp+';'+s[m.end():]
def rm_import(s, imp):
    return re.sub(r'^import '+re.escape(imp)+';\n', '', s, flags=re.M)
base=sys.argv[1]
n=0
for f in glob.glob(base+'/**/*.java',recursive=True):
    s=open(f).read(); o=s
    if '/client/model/' in f:
        s=re.sub(r'^(\s+)void (\w+);', r'\1PartDefinition \2;', s, flags=re.M)
    if re.search(r'\bRandom\b', s):
        s=re.sub(r'new Random\(\)', 'RandomSource.create()', s)
        s=re.sub(r'\(Random\)', '(RandomSource)', s)
        s=re.sub(r'\bRandom (\w+)([,)])', r'RandomSource \1\2', s)
        s=re.sub(r'\bRandom (\w+) =', r'RandomSource \1 =', s)
        s=rm_import(s,'java.util.Random')
        if 'RandomSource' in s: s=add_import(s,'net.minecraft.util.RandomSource')
    s=re.sub(r'\bList (_entfound|_ents\w*|entities)\b = ', r'List<? extends Entity> \1 = ', s)
    for a,b in [('Registry.DIMENSION_REGISTRY','Registries.DIMENSION'),('Registry.ENTITY_TYPE_REGISTRY','Registries.ENTITY_TYPE'),('Registry.BIOME_REGISTRY','Registries.BIOME'),('Registry.ITEM_REGISTRY','Registries.ITEM'),('Registry.BLOCK_REGISTRY','Registries.BLOCK')]:
        if a in s: s=s.replace(a,b); s=add_import(s,'net.minecraft.core.registries.Registries')
    s=re.sub(r'new HumanoidModel\(context\.bakeLayer\(ModelLayers\.PLAYER_OUTER_ARMOR\)\)\)\);', 'new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)), context.getModelManager()));', s)
    s=re.sub(r'if \((entityToSpawn) instanceof Mob _mobToSpawn\)', r'if ((Object) \1 instanceof Mob _mobToSpawn)', s)
    if s!=o: open(f,'w').write(s); n+=1
print('arquivos:',n)
