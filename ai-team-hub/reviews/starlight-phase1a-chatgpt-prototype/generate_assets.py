from PIL import Image, ImageDraw
from pathlib import Path
import json, zipfile

ROOT = Path(__file__).parent
UI = ROOT / 'textures' / 'ui'
UI.mkdir(parents=True, exist_ok=True)

TEAL = (0, 212, 170, 255)
TEAL_DARK = (0, 111, 100, 255)
INK = (20, 25, 35, 255)
INK_LIGHT = (35, 45, 59, 255)
WHITE = (237, 247, 250, 255)
MUTED = (113, 133, 146, 255)

# Pack icon: clean geometric star in a dark square frame.
im = Image.new('RGBA', (256, 256), (14, 19, 29, 255))
d = ImageDraw.Draw(im)
d.rounded_rectangle((12, 12, 244, 244), radius=32, outline=TEAL_DARK, width=5)
d.rounded_rectangle((23, 23, 233, 233), radius=25, outline=(50, 72, 82, 255), width=2)
star = [(128,48),(145,105),(202,82),(169,128),(202,174),(145,151),(128,208),(111,151),(54,174),(87,128),(54,82),(111,105)]
d.polygon(star, fill=TEAL)
d.polygon([(128,76),(139,116),(178,99),(151,128),(178,157),(139,140),(128,180),(117,140),(78,157),(105,128),(78,99),(117,116)], fill=(9,65,69,255))
d.ellipse((119,119,137,137), fill=WHITE)
im.save(ROOT / 'pack_icon.png')

def crosshair(kind):
    im = Image.new('RGBA', (32, 32), (0,0,0,0))
    d = ImageDraw.Draw(im)
    c = TEAL
    shadow = (5, 20, 27, 220)
    if kind == 'dot':
        d.ellipse((12,12,20,20), fill=shadow)
        d.ellipse((13,13,19,19), fill=c)
        d.point((15,15), fill=WHITE)
    elif kind == 'cross':
        for box in [(14,3,17,10),(14,22,17,29),(3,14,10,17),(22,14,29,17)]:
            d.rectangle((box[0]-1,box[1]-1,box[2]+1,box[3]+1), fill=shadow)
            d.rectangle(box, fill=c)
        d.rectangle((14,14,17,17), fill=WHITE)
    elif kind == 'circle':
        d.ellipse((5,5,27,27), outline=shadow, width=4)
        d.ellipse((6,6,26,26), outline=c, width=2)
        d.rectangle((14,13,17,18), fill=c)
        d.rectangle((13,14,18,17), fill=c)
        d.point((15,15), fill=WHITE)
    return im

for name in ('dot','cross','circle'):
    crosshair(name).save(UI / f'crosshair_{name}.png')

hotbar = Image.new('RGBA', (182, 22), (0,0,0,0))
d = ImageDraw.Draw(hotbar)
d.rectangle((0,0,181,21), fill=(13,19,28,220), outline=(98,119,132,255), width=1)
d.line((1,1,180,1), fill=(176,196,205,180), width=1)
for i in range(9):
    x = 2 + i*20
    d.rectangle((x,2,x+18,19), fill=(27,35,47,230), outline=(67,82,96,255), width=1)
    d.line((x+1,3,x+17,3), fill=(73,93,105,180), width=1)
hotbar.save(UI / 'hotbar.png')

selected = Image.new('RGBA', (22,22), (0,0,0,0))
d = ImageDraw.Draw(selected)
d.rectangle((0,0,21,21), fill=(0,212,170,45), outline=TEAL, width=2)
d.rectangle((2,2,19,19), outline=(219,255,248,220), width=1)
d.line((3,3,18,3), fill=WHITE, width=1)
selected.save(UI / 'hotbar_selected.png')

HEART_MASK = [
    '001110110', '011111111', '111111111', '111111111', '011111110', '001111100', '000111000', '000010000', '000000000'
]
HUNGER_MASK = [
    '001111100', '011111110', '111111111', '111111111', '111111111', '011111110', '001111100', '000110000', '000110000'
]
ARMOR_MASK = [
    '000111000', '001111100', '011111110', '011111110', '011111110', '001111100', '001111100', '001001100', '000000000'
]

def make_icon(mask, fill, empty=(58,72,86,255), half=False, outline=(12,20,28,255)):
    im = Image.new('RGBA',(9,9),(0,0,0,0))
    pix = im.load()
    for y,row in enumerate(mask):
        for x,ch in enumerate(row):
            if ch == '1':
                col = fill
                if half and x >= 4:
                    col = empty
                pix[x,y] = col
    if not half:
        pix[2,1] = (255,255,255,220)
    src = im.copy()
    sp = src.load()
    for y in range(9):
        for x in range(9):
            if sp[x,y][3] > 0:
                for dx,dy in ((1,0),(-1,0),(0,1),(0,-1)):
                    nx,ny=x+dx,y+dy
                    if 0<=nx<9 and 0<=ny<9 and sp[nx,ny][3]==0:
                        pix[nx,ny]=outline
    return im

def save_sheet(filename, mask, colors):
    sheet = Image.new('RGBA',(45,9),(0,0,0,0))
    states = [
        make_icon(mask, colors[0]),
        make_icon(mask, colors[0], half=True),
        make_icon(mask, colors[1]),
        make_icon(mask, colors[2]),
        make_icon(mask, colors[3]),
    ]
    for i,state in enumerate(states):
        sheet.alpha_composite(state,(i*9,0))
    sheet.save(UI/filename)

save_sheet('hearts_sheet.png', HEART_MASK, [(238,72,103,255),(65,74,88,255),(255,191,74,255),(165,105,236,255)])
save_sheet('hunger_sheet.png', HUNGER_MASK, [(244,163,74,255),(65,74,88,255),(255,211,95,255),(170,112,225,255)])
save_sheet('armor_sheet.png', ARMOR_MASK, [(191,211,224,255),(65,74,88,255),(105,190,210,255),(255,207,112,255)])

empty = Image.new('RGBA',(182,5),(0,0,0,0))
d=ImageDraw.Draw(empty)
d.rectangle((0,0,181,4), fill=(12,18,27,220), outline=(92,111,124,255), width=1)
d.line((1,1,180,1), fill=(55,74,86,255), width=1)
empty.save(UI/'xp_bar_empty.png')
full = empty.copy()
d=ImageDraw.Draw(full)
d.rectangle((1,1,180,3), fill=(0,145,123,255))
d.line((1,1,180,1), fill=TEAL, width=1)
d.line((1,3,180,3), fill=(0,91,86,255), width=1)
full.save(UI/'xp_bar_full.png')

pack_uuid = '6cd4d856-9373-4ae1-ace1-8122e26e1cf8'
module_uuid = '03b16abc-30d6-4c72-99e4-70755585c37d'
manifest = {
    'format_version': 2,
    'header': {
        'name': 'StarLight Visual Assets — Prototype',
        'description': 'Original UI asset prototype. Not yet wired to Bedrock UI definitions.',
        'uuid': pack_uuid,
        'version': [0, 1, 0],
        'min_engine_version': [1, 21, 0]
    },
    'modules': [{
        'type': 'resources',
        'uuid': module_uuid,
        'version': [0, 1, 0]
    }]
}
(ROOT/'manifest.json').write_text(json.dumps(manifest, indent=2)+'\n', encoding='utf-8')

# Contact sheet for local visual review.
canvas=Image.new('RGB',(900,610),(22,28,38))
cd=ImageDraw.Draw(canvas)
cd.text((24,18),'STARLIGHT - PHASE 1A / CHATGPT PROTOTYPE',fill=(230,245,248))
icon=Image.open(ROOT/'pack_icon.png').convert('RGBA').resize((128,128),Image.Resampling.NEAREST)
canvas.paste(icon,(28,60),icon)
cd.text((180,70),'PACK ICON | 256x256',fill=(0,212,170))
x=180
for name in ('dot','cross','circle'):
    a=Image.open(UI/f'crosshair_{name}.png').convert('RGBA').resize((96,96),Image.Resampling.NEAREST)
    canvas.paste(a,(x,110),a)
    cd.text((x+5,213),f'{name} | 32x32',fill=(220,235,239))
    x+=130
hb=Image.open(UI/'hotbar.png').convert('RGBA').resize((728,88),Image.Resampling.NEAREST)
canvas.paste(hb,(28,258),hb)
sel=Image.open(UI/'hotbar_selected.png').convert('RGBA').resize((88,88),Image.Resampling.NEAREST)
canvas.paste(sel,(28+2+4*80,258),sel)
cd.text((28,235),'HOTBAR | 182x22 (4x PREVIEW)',fill=(0,212,170))
for row,(fn,lab) in enumerate([('hearts_sheet.png','HEARTS'),('hunger_sheet.png','HUNGER'),('armor_sheet.png','ARMOR')]):
    a=Image.open(UI/fn).convert('RGBA').resize((450,90),Image.Resampling.NEAREST)
    y=370+row*72
    canvas.paste(a,(300,y),a)
    cd.text((28,y+30),f'{lab} | 45x9',fill=(220,235,239))
for y,fn,lab in [(585,'xp_bar_empty.png','XP EMPTY'),(597,'xp_bar_full.png','XP FULL')]:
    a=Image.open(UI/fn).convert('RGBA').resize((546,15),Image.Resampling.NEAREST)
    canvas.paste(a,(300,y-1),a)
    cd.text((28,y-1),lab,fill=(220,235,239))
canvas.save(ROOT/'preview.png')

# Create a ZIP beside this folder when running locally.
zip_path = ROOT.parent / 'starlight-phase1a-chatgpt-prototype.zip'
with zipfile.ZipFile(zip_path,'w',compression=zipfile.ZIP_DEFLATED) as z:
    for p in sorted(ROOT.rglob('*')):
        if p.is_file() and p.name != zip_path.name:
            z.write(p, p.relative_to(ROOT.parent))
print(f'Created {zip_path}')
print(f'Pack UUID: {pack_uuid}')
