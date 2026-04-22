# QA Quest — Design Context Bundle

This folder is a curated subset of the QA Quest project, prepared for upload
to Claude's design tool. Drag this entire folder into the
"Link code from your computer" box on the form.

## What's inside

| Folder | Why it's here |
|--------|---------------|
| `01_theme/` | Color palette, typography, MaterialTheme — the visual DNA of the app |
| `02_screens/` | Existing Compose screens so Claude can match the look (game, chaos, splash, win/lose) |
| `03_chaos_model/` | The `ChaosMode.kt` data model — defines what scenarios and decisions look like |
| `04_chaos_scenarios/` | The 8 written chaos scenarios (B1–B4 bugs, T1–T4 tests) |
| `05_assets/` | App icon, splash icon, and 3 Lottie animations to reuse |
| `06_screenshots_PUT_YOURS_HERE/` | EMPTY — you need to add screenshots of the running app here |

## ACTION NEEDED FROM YOU before uploading

1. Open the Android app on emulator or device.
2. Take screenshots of these screens and save them into `06_screenshots_PUT_YOURS_HERE/`:
   - `01_home.png` — main/home screen
   - `02_game_screen.png` — a question mid-game
   - `03_chaos_select.png` — chaos mode selector
   - `04_chaos_result.png` — chaos result screen
   - `05_win_screen.png`
   - `06_lose_screen.png`
3. Open `BLURB.txt` and `NOTES.txt` and paste their contents into the matching
   fields in Claude's design tool.

## How to use with Claude's design tool

1. **Company name and blurb field** → paste contents of `BLURB.txt`
2. **Link code from your computer** → drag this whole `qa-quest-design-context/` folder
3. **Upload a .fig file** → skip
4. **Add fonts, logos and assets** → drag everything from `05_assets/` and
   `06_screenshots_PUT_YOURS_HERE/` (screenshots are critical)
5. **Any other notes?** → paste contents of `NOTES.txt`

## After you're done

Delete this whole folder — it's a one-shot upload bundle, not part of the app:

```bash
rm -rf qa-quest-design-context/
```
