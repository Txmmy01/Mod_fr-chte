# Texturen der FruchtMod

Die Mod benötigt genau neun selbst erstellte PNG-Dateien: pro Frucht zwei Strauchzustände und ein Beeren-Item. Zusätzliche Wachstumsstufen-Texturen werden nicht benötigt.

## Ordnerstruktur

Lege die Dateien in diese Ordner:

- Strauchtexturen: `src/main/resources/assets/fruchtmod/textures/block/`
- Beeren-Items: `src/main/resources/assets/fruchtmod/textures/item/`

Beide Ordner sind bereits im Projekt angelegt.

## Die neun benötigten Texturen

| Frucht | Strauch ohne Beeren | Reifer Strauch | Beeren-Item |
|---|---|---|---|
| Erdbeere | `strawberry_bush.png` | `strawberry_bush_berries.png` | `strawberry.png` |
| Himbeere | `raspberry_bush.png` | `raspberry_bush_berries.png` | `raspberry.png` |
| Blaubeere | `blueberry_bush.png` | `blueberry_bush_berries.png` | `blueberry.png` |

### Vollständige Pfade

**Erdbeere**
- `src/main/resources/assets/fruchtmod/textures/block/strawberry_bush.png`
- `src/main/resources/assets/fruchtmod/textures/block/strawberry_bush_berries.png`
- `src/main/resources/assets/fruchtmod/textures/item/strawberry.png`

**Himbeere**
- `src/main/resources/assets/fruchtmod/textures/block/raspberry_bush.png`
- `src/main/resources/assets/fruchtmod/textures/block/raspberry_bush_berries.png`
- `src/main/resources/assets/fruchtmod/textures/item/raspberry.png`

**Blaubeere**
- `src/main/resources/assets/fruchtmod/textures/block/blueberry_bush.png`
- `src/main/resources/assets/fruchtmod/textures/block/blueberry_bush_berries.png`
- `src/main/resources/assets/fruchtmod/textures/item/blueberry.png`

## Zeichenregeln

- Format: PNG mit transparentem Hintergrund.
- Empfohlene Größe: 16 × 16 Pixel.
- Pixel-Art im Minecraft-Stil, ohne Weichzeichnen.
- Die beiden Strauchbilder einer Frucht müssen dieselbe Form und Perspektive haben.
- Das reife Strauchbild zeigt dieselbe Pflanze mit sichtbaren Früchten.
- Das Beeren-Item zeigt nur die Frucht, ohne Strauch oder Hintergrund.
- Dateinamen exakt übernehmen; keine Leerzeichen, Umlaute oder Großbuchstaben.

## Was die Mod mit den Texturen macht

Jeder Strauch hat vier interne Wachstumswerte, aber nur zwei sichtbare Texturen: Die ersten drei Werte verwenden das Bild ohne Früchte, der reife Wert verwendet das Bild mit Früchten. Nach der Ernte wird der Strauch auf einen unreifen Wert zurückgesetzt und wächst durch normale Minecraft-Pflanzen-Ticks erneut heran.

Die Beeren-Items verwenden jeweils die PNG-Datei aus dem Item-Ordner.

## Nach dem Einfügen

1. Die neun PNGs in die angegebenen Ordner kopieren.
2. Prüfen, dass die Dateinamen exakt stimmen.
3. Minecraft bzw. den Entwicklungsclient neu starten oder im Spiel `F3 + T` drücken.
4. Falls Texturen fehlen, zuerst Pfad und Dateinamen mit dieser Liste vergleichen.
