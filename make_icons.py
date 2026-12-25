"""Builds the launcher icons for the Whack-a-Mole app from the supplied mole artwork.

Run from the project root:

    python make_icons.py

It writes ic_launcher.png / ic_launcher_round.png into res/mipmap-*dpi and the
transparent foreground used by res/mipmap-anydpi-v26/ic_launcher.xml.
"""

from pathlib import Path

from PIL import Image, ImageDraw

PROJECT = Path(__file__).resolve().parent
RES = PROJECT / "app" / "src" / "main" / "res"
SOURCE = RES / "drawable" / "img_with_mole.png"

PURPLE = (103, 80, 164, 255)

# Launcher icon sizes, in pixels, per density bucket.
LEGACY_SIZES = {
    "mdpi": 48,
    "hdpi": 72,
    "xhdpi": 96,
    "xxhdpi": 144,
    "xxxhdpi": 192,
}

# Adaptive icon foregrounds are 108dp, of which the middle 72dp is safe.
FOREGROUND_SIZES = {
    "mdpi": 108,
    "hdpi": 162,
    "xhdpi": 216,
    "xxhdpi": 324,
    "xxxhdpi": 432,
}


def circular_mole(diameter: int) -> Image.Image:
    """Returns the mole artwork cropped to a circle of the given diameter."""
    mole = Image.open(SOURCE).convert("RGBA")

    # Centre square crop, then scale to the requested size.
    side = min(mole.size)
    left = (mole.width - side) // 2
    top = (mole.height - side) // 2
    mole = mole.crop((left, top, left + side, top + side)).resize(
        (diameter, diameter), Image.LANCZOS
    )

    mask = Image.new("L", (diameter, diameter), 0)
    ImageDraw.Draw(mask).ellipse((0, 0, diameter - 1, diameter - 1), fill=255)
    mole.putalpha(mask)
    return mole


def rounded_square(size: int, radius_ratio: float = 0.22) -> Image.Image:
    """Purple rounded square that the mole sits on."""
    base = Image.new("RGBA", (size, size), (0, 0, 0, 0))
    radius = int(size * radius_ratio)
    ImageDraw.Draw(base).rounded_rectangle(
        (0, 0, size - 1, size - 1), radius=radius, fill=PURPLE
    )
    return base


def circle_background(size: int) -> Image.Image:
    base = Image.new("RGBA", (size, size), (0, 0, 0, 0))
    ImageDraw.Draw(base).ellipse((0, 0, size - 1, size - 1), fill=PURPLE)
    return base


def build():
    for bucket, size in LEGACY_SIZES.items():
        folder = RES / f"mipmap-{bucket}"
        folder.mkdir(parents=True, exist_ok=True)

        for name, background in (
            ("ic_launcher.png", rounded_square(size)),
            ("ic_launcher_round.png", circle_background(size)),
        ):
            mole = circular_mole(int(size * 0.80))
            offset = (size - mole.width) // 2
            background.alpha_composite(mole, (offset, offset))
            background.save(folder / name)

    for bucket, size in FOREGROUND_SIZES.items():
        folder = RES / f"drawable-{bucket}"
        folder.mkdir(parents=True, exist_ok=True)

        canvas = Image.new("RGBA", (size, size), (0, 0, 0, 0))
        mole = circular_mole(int(size * 0.58))
        offset = (size - mole.width) // 2
        canvas.alpha_composite(mole, (offset, offset))
        canvas.save(folder / "ic_launcher_foreground.png")

    print("Launcher icons written to", RES)


if __name__ == "__main__":
    build()