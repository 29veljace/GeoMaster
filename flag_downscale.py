from pathlib import Path
from PIL import Image

ORIGINAL_DIR = Path("assets_original")
RESOURCES_DIR = Path("src/main/resources")

JOBS = [
    ("flags", "flags", 640),
    ("outlines", "outlines", 640),
    ("flags", "flags_small", 128),
    ("outlines", "outlines_small", 128),
]

for source_name, target_name, max_width in JOBS:
    source_dir = ORIGINAL_DIR / source_name
    target_dir = RESOURCES_DIR / target_name
    target_dir.mkdir(exist_ok=True)
    for source_file in source_dir.glob("*.png"):
        with Image.open(source_file) as image:
            image = image.convert("RGBA")
            ratio = max_width / image.width
            if ratio < 1:
                new_size = (max_width, round(image.height * ratio))
                image = image.resize(new_size, Image.LANCZOS)
            image.save(target_dir / source_file.name, optimize=True)
        print("Processed", target_name, source_file.name)