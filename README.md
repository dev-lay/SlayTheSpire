# ⚔️ Slay the Spire: Java Edition

> *The spire awaits...*

A turn-based, deck-building roguelike built with **Java** and **JavaFX**, inspired by *Slay the Spire*. Choose your path, fight your way up and defeat the boss.

## ✨ Features

- 🗺️ **Branching map**: pick your own route to the top
- 🃏 **Card combat**: spend energy to play cards, then end your turn
- 👁️ **Enemy intents**: see what's coming and plan ahead
- 🛒 **Shop**: spend gold on new cards
- 🔥 **Campfire**: rest to recover HP
- 🩸 **Relics**: passive bonuses, starting with Burning Blood
- 🌑 **Dark 3D-style interface**

## 🧭 Map Nodes

| Node | What happens |
|---|---|
| ⚔️ Monster | A standard fight |
| ☠️ Elite | A tougher fight |
| 🔥 Campfire | Rest and heal |
| 💰 Shop | Buy cards |
| 👑 Boss | Win this to beat the game |

## 🎒 Starting Loadout

- **HP:** 80
- **Gold:** 99
- **Deck:** 4× Strike, 4× Defend, 1× Shrug It Off
- **Relic:** Burning Blood

## 🎮 How to Play

1. Enter your name and begin your ascent.
2. Click a highlighted node on the map.
3. In combat, play cards while you have energy.
4. Click **End Turn** and survive the enemy's move.
5. Reach the top and defeat the boss. If your HP hits 0, the run is over.

## 🚀 Running the Game

Requires a JDK and JavaFX.

```bash
mvn clean javafx:run
```

## 📁 Project Structure

```
src/main/java/
├── boss/         # Guardian
├── cards/        # Card types
├── deck/         # Draw, hand and discard handling
├── enemies/       # JawWorm, Cultist, RedLouse,GremlinNob
├── engine/       # Game logic and map generation
├── entities/     # Player and enemies
├── interfaces/       # interfaces
├── map/          # Map nodes
├── persistence/  # Saving
├── relics/       # Relics
└── ui/           # JavaFX screens
src/main/resources/   # Stylesheets
```

## 📜 Disclaimer

An educational project. *Slay the Spire* is the property of Mega Crit.
