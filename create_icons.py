import struct
import zlib

def create_png(size, color=(26, 26, 46)):
    def chunk(name, data):
        c = zlib.crc32(name + data) & 0xffffffff
        return struct.pack('>I', len(data)) + name + data + struct.pack('>I', c)
    
    signature = b'\x89PNG\r\n\x1a\n'
    ihdr = chunk(b'IHDR', struct.pack('>IIBBBBB', size, size, 8, 2, 0, 0, 0))
    
    raw = b''
    for y in range(size):
        raw += b'\x00'
        for x in range(size):
            raw += bytes(color)
    
    idat = chunk(b'IDAT', zlib.compress(raw))
    iend = chunk(b'IEND', b'')
    return signature + ihdr + idat + iend

sizes = {
    'mipmap-mdpi': 48,
    'mipmap-hdpi': 72,
    'mipmap-xhdpi': 96,
    'mipmap-xxhdpi': 144,
    'mipmap-xxxhdpi': 192
}

for folder, size in sizes.items():
    path = f'app/src/main/res/{folder}/ic_launcher.png'
    with open(path, 'wb') as f:
        f.write(create_png(size))
    path2 = f'app/src/main/res/{folder}/ic_launcher_round.png'
    with open(path2, 'wb') as f:
        f.write(create_png(size))
    print(f'Created {folder}: {size}x{size}')

print('All icons created!')
