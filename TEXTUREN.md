# Texturvorgaben

Alle Texturen werden als PNG mit transparentem Hintergrund gespeichert. Verwende für die ersten Versionen ein einheitliches Minecraft-Pixel-Art-Design und eine Auflösung von 16 × 16 Pixeln.

## Ablageorte

- Blocktexturen: `src/main/resources/assets/fruchtmod/textures/block/`
- Itemtexturen: `src/main/resources/assets/fruchtmod/textures/item/`

## Benötigte Dateien

| Pflanze | Normaler Strauch | Strauch mit Beeren | Beeren-Item |
|---|---|---|---|
| Erdbeere | `strawberry_bush.png` | `strawberry_bush_berries.png` | `strawberry.png` |
| Himbeere | `raspberry_bush.png` | `raspberry_bush_berries.png` | `raspberry.png` |
| Blaubeere | `blueberry_bush.png` | `blueberry_bush_berries.png` | `blueberry.png` |

## Vollständige Dateipfade

### Erdbeere
- `textures/block/strawberry_bush.png`
- `textures/block/strawberry_bush_berries.png`
- `textures/item/strawberry.png`

### Himbeere
- `textures/block/raspberry_bush.png`
- `textures/block/raspberry_bush_berries.png`
- `textures/item/raspberry.png`

### Blaubeere
- `textures/block/blueberry_bush.png`
- `textures/block/blueberry_bush_berries.png`
- `textures/item/blueberry.png`

## Gestaltung

- Die beiden Strauchtexturen einer Pflanze müssen dieselbe Perspektive und Grundform haben.
- Die Beeren-Variante zeigt sichtbar reife Früchte.
- Die normale Variante zeigt denselben Strauch ohne Früchte.
- Die Itemtextur zeigt nur die jeweilige Frucht, nicht den Strauch.
- Keine Dateinamen ändern und keine Leerzeichen oder Umlaute in Dateinamen verwenden.
- Die Texturen nicht skalieren oder weichzeichnen.

## Verhalten im Spiel

Jede Pflanze besitzt genau zwei Strauchzustände: ohne Beeren und mit Beeren. Ein Rechtsklick auf einen Strauch mit Beeren erntet die Frucht und setzt den Strauch auf den Zustand ohne Beeren zurück. Nach einer Wachstumszeit trägt er erneut Früchte.
