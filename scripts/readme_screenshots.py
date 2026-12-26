#!/usr/bin/env python3
"""Build the README images in docs/screenshots/ from the Roborazzi screenshots.

The source images are the ones the screenshot tests record (Robolectric, not a device):

    ./gradlew :app:recordRoborazziDebug :wear:recordRoborazziDebug
    python3 scripts/readme_screenshots.py

Phone shots are downscaled to 360 px wide. Watch shots are scaled to 300 x 300 and masked to a
circle (transparent outside), as a round watch shows them. The README is in English, so only the English
(en) shots are used. The set is curated: one image per state the README shows, not every recorded state.
Needs Pillow (pip install Pillow).
"""

from __future__ import annotations

import argparse
import shutil
import sys
from pathlib import Path

from PIL import Image, ImageDraw

ROOT = Path(__file__).resolve().parent.parent
LANGS = ("en",)
PHONE_WIDTH = 360
WATCH_SIZE = 300
# The circle mask is drawn this many times larger and scaled down, for a smooth (anti-aliased) edge.
MASK_SUPERSAMPLE = 4

# Recorded file (app/screenshots/<lang>/) -> README file (docs/screenshots/<lang>/phone-<name>.png).
PHONE = {
    "01-home-night.png": "home-night",
    "02-home-day.png": "home-day",
    "02b-home-forecast-passed.png": "home-forecast-passed",
    "03-home-asleep-night.png": "home-asleep",
    "04-home-breast-logged.png": "home-breast-logged",
    "03-home-adjust-start.png": "home-adjust-start",
    "05-home-receipt.png": "home-receipt",
    "05b-home-receipt-expected.png": "home-receipt-expected",
    "35-home-sync-errors.png": "home-sync-errors",
    "06-feed-sheet.png": "feed-sheet",
    "06b-feed-sheet-expected.png": "feed-sheet-expected",
    "07-breast-sheet-ticked.png": "breast-sheet",
    "07b-bottle-sheet.png": "bottle-sheet",
    "08-diaper-sheet.png": "diaper-sheet",
    "09-diaper-sheet-hint.png": "diaper-sheet-hint",
    "08b-diaper-sheet-nudged.png": "diaper-sheet-nudged",
    "08c-feed-sheet-asleep.png": "feed-sheet-asleep",
    "08d-diaper-sheet-asleep.png": "diaper-sheet-asleep",
    "10-history-day.png": "history",
    "11-history-night.png": "history-night",
    "12-edit-sleep.png": "edit-sleep",
    "13-edit-breastfeed.png": "edit-feed",
    "13b-edit-bottle.png": "edit-bottle",
    "14-edit-diaper.png": "edit-diaper",
    "15-add-past-entry.png": "add-past-entry",
    "16-settings.png": "settings",
    "17-widget-4x2.png": "widget-4x2",
    "18-widget-3x1.png": "widget-3x1",
    "19-widget-cover.png": "widget-cover",
    "20-notifications.png": "notifications",
    "20b-notification-woke-by-feed.png": "notification-woke-by-feed",
    "21-statistics.png": "statistics",
    "53-statistics-bar.png": "statistics-bar",
    "54-statistics-unusual.png": "statistics-unusual",
    "62-statistics-feeds.png": "statistics-feeds",
    "45-statistics-typical-day.png": "statistics-typical-day",
    "22-statistics-night.png": "statistics-night",
    "23-home-twins.png": "home-twins",
    "24-switch-baby-sheet.png": "switch-baby",
    "25-history-twins.png": "history-twins",
    "26-settings-babies.png": "settings-babies",
    "44-settings-remove-baby.png": "settings-remove-baby",
    "27-welcome.png": "welcome",
    "28-account-signed-out.png": "account",
    "29-account-signed-in.png": "account-signed-in",
    "30-widget-twins.png": "widget-twins",
    "31-notification-twins.png": "notification-twins",
    "37-settings-family.png": "settings-family",
    "38-join-family.png": "join-family",
    "39-account-link-sent.png": "account-link-sent",
    "40-consent.png": "consent",
    "41-family-remove.png": "family-remove",
    "42-account-delete-link.png": "account-delete-link",
    "43-settings-about.png": "settings-about",
    "46-settings-watch-install.png": "settings-watch-install",
    "47-settings-no-watch.png": "settings-no-watch",
    "48-settings-birth-date.png": "settings-birth-date",
    "49-settings-predictions.png": "settings-predictions",
    "50-notification-forecasts.png": "notification-forecasts",
    "51-settings-add-baby.png": "settings-add-baby",
    "52-baby-intro.png": "baby-intro",
    "56-intro-welcome.png": "intro-welcome",
    "57-intro-sleep.png": "intro-sleep",
    "58-intro-log.png": "intro-log",
    "59-intro-fix.png": "intro-fix",
    "60-intro-patterns.png": "intro-patterns",
    "61-intro-everywhere.png": "intro-everywhere",
    "55-review-prompt.png": "review-prompt",
}

# Recorded file (wear/screenshots/<lang>/) -> README file (docs/screenshots/<lang>/watch-<name>.png).
WATCH = {
    "01-main-idle.png": "main-idle",
    "02-main-asleep.png": "main-asleep",
    "03-main-after-breast.png": "main-after-breast",
    "05-feed-type.png": "feed-type",
    "06-side-ticked.png": "side",
    "06c-bottle.png": "bottle",
    "06d-bottle-amount.png": "bottle-amount",
    "09d-logged-bottle.png": "logged-bottle",
    "07-diaper.png": "diaper",
    "07b-diaper-options.png": "diaper-options",
    "08-diaper-texture.png": "diaper-texture",
    "09-logged.png": "logged",
    "09e-logged-woke-up.png": "logged-woke-up",
    "09f-logged-diaper-woke-up.png": "logged-diaper-woke-up",
    "09j-logged-diaper-12-hour.png": "logged-diaper-12-hour",
    "09g-logged-sleep-started.png": "logged-sleep-started",
    "09h-time-sleep-started.png": "time-sleep-started",
    "09b-time.png": "time",
    "15-undone.png": "undone",
    "12-tile.png": "tile",
    "12b-tile-asleep.png": "tile-asleep",
    "13-complications.png": "complications",
    "13b-complications-asleep.png": "complications-asleep",
    "16-main-idle-large-font.png": "main-large-font",
    "19-main-idle-small.png": "main-small",
    "22-main-twins.png": "main-twins",
    "23-baby-picker.png": "baby-picker",
    "12j-tile-second-baby.png": "tile-second-baby",
}


def phone(src: Path, dst: Path) -> None:
    with Image.open(src) as im:
        im = im.convert("RGBA")
        if im.getchannel("A").getextrema() == (255, 255):
            im = im.convert("RGB")  # fully opaque: no alpha channel, smaller file
        height = round(im.height * PHONE_WIDTH / im.width)
        im.resize((PHONE_WIDTH, height), Image.LANCZOS).save(dst, optimize=True)


def circle_mask(size: int) -> Image.Image:
    big = size * MASK_SUPERSAMPLE
    mask = Image.new("L", (big, big), 0)
    ImageDraw.Draw(mask).ellipse((0, 0, big - 1, big - 1), fill=255)
    return mask.resize((size, size), Image.LANCZOS)


def watch(src: Path, dst: Path, mask: Image.Image) -> None:
    with Image.open(src) as im:
        im = im.convert("RGBA").resize((WATCH_SIZE, WATCH_SIZE), Image.LANCZOS)
        # Keep any transparency already in the shot, and cut everything outside the circle.
        alpha = Image.composite(im.getchannel("A"), Image.new("L", im.size, 0), mask)
        im.putalpha(alpha)
        im.save(dst, optimize=True)


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    parser.add_argument("--out", type=Path, default=ROOT / "docs" / "screenshots", help="output folder")
    args = parser.parse_args()

    mask = circle_mask(WATCH_SIZE)
    missing: list[Path] = []
    written = 0
    for lang in LANGS:
        out = args.out / lang
        # Start clean, so an image dropped from the lists above doesn't linger.
        if out.exists():
            shutil.rmtree(out)
        out.mkdir(parents=True)
        jobs = [(ROOT / "app" / "screenshots" / lang / s, out / f"phone-{n}.png", False) for s, n in PHONE.items()]
        jobs += [(ROOT / "wear" / "screenshots" / lang / s, out / f"watch-{n}.png", True) for s, n in WATCH.items()]
        for src, dst, is_watch in jobs:
            if not src.exists():
                missing.append(src)
                continue
            watch(src, dst, mask) if is_watch else phone(src, dst)
            written += 1

    print(f"Wrote {written} images to {args.out.relative_to(ROOT) if args.out.is_relative_to(ROOT) else args.out}")
    if missing:
        print("Missing (record the screenshots first):", *map(str, missing), sep="\n  ", file=sys.stderr)
        return 1
    return 0


if __name__ == "__main__":
    sys.exit(main())
