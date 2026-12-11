# SlayTheSpire (Java)

A turn-based deck-building roguelike inspired by *Slay the Spire*, written in Java as a one-week team project.

The player climbs a map of floors, fights monsters, elites and a final boss, and collects cards and relics along the way. Between fights they can rest, upgrade cards, or spend gold at shops.

---

## Features

- Map made of linked nodes: Monster, Elite, Campfire, Shop, Boss
- Turn-based card combat with energy, block, strength and status effects
- Enemies that show their next move (intent) before they act
- Cards: Attack, Skill and Power types, with upgrades
- Relics with passive effects (Vajra, Burning Blood, Anchor)
- Boss fight (Guardian) that switches between Offensive and Defensive modes
- Shop (buy cards and relics, remove cards) and Campfire (rest or upgrade)
- Save and load of a run, run history, and unlocked cards
- Custom card creation

---

## Tech

- **Language:** Java <version, e.g. 17>
- **Build tool:** <Maven / Gradle / IntelliJ project>
- **Version control:** Git + GitHub

---

## Getting Started

1. Clone the repo:
   ```
   git clone https://github.com/dev-lay/SlayTheSpire.git
   ```
2. Switch to the integration branch:
   ```
   git checkout dev
   ```
3. Open the project in your IDE and run the `Main` class.

---

## Package Structure

| Package | Contents |
|---|---|
| `model` | Combatant, Player, Enemy, StatusEffect, IntentType, JawWorm, Cultist, RedLouse, GremlinNob |
| `cards` | Card, AttackCard, SkillCard, PowerCard, CardType, Rarity, Strike, Defend, ShrugItOff, HeavyBlade, DemonForm, damage strategies, DeckManager |
| `relics` | Relic, RelicDecorator, Vajra, BurningBlood, Anchor |
| `map` | SpireMapNode, NodeType, CombatNode, MonsterNode, EliteNode, BossNode, CampfireNode, ShopNode |
| `engine` | GameEngine, SaveManager |
| `boss` | Guardian, Mode, BossState, OffensiveState, DefensiveState |
| `util` | CustomCardCreator and helpers |

---

## Design Patterns Used

| Pattern | Where |
|---|---|
| **State** | Guardian boss (`BossState`, `OffensiveState`, `DefensiveState`) |
| **Strategy** | Card damage calculation (`DamageStrategy`, `FlatDamageStrategy`, `StrengthScalingStrategy`) |
| **Decorator** | `RelicDecorator` wrapping a `Relic` |
| **Command** | `CardCommand` |
| **Observer / Listener** | `TurnListener` (for example DemonForm gaining Strength each turn) |
| **Inheritance / Polymorphism** | Combatant, Card and SpireMapNode hierarchies |

---

## Team and Ownership

| Member | Role | Owns |
|---|---|---|
| **Layana** | Core Architect | GameEngine, SaveManager, shared interfaces (TurnListener, CardCommand, DamageStrategy, BossState), Guardian, Mode, OffensiveState, DefensiveState |
| **Hana** | Combat Entities & Enemies | Combatant, Player, Enemy, StatusEffect, IntentType, JawWorm, Cultist, RedLouse, GremlinNob |
| **Sadissela** | Map, Nodes, Economy & Relics | SpireMapNode, NodeType, CombatNode, MonsterNode, EliteNode, BossNode, CampfireNode, ShopNode, Relic, RelicDecorator, Vajra, BurningBlood, Anchor, CustomCardCreator |
| **Saja** | Cards & Deck | CardType, Rarity, Card, AttackCard, SkillCard, PowerCard, Strike, Defend, ShrugItOff, HeavyBlade, DemonForm, FlatDamageStrategy, StrengthScalingStrategy, DeckManager |

---

## Git Workflow

### Branches
- `main`: stable, always runnable. No direct pushes.
- `dev`: integration branch. All features merge here first.
- `feature/<name>-<feature>`: one branch per task, for example `feature/saja-deck-manager`.

### Rules
1. Create your feature branch from `dev`.
2. Commit small and push daily.
3. Open a Pull Request into `dev` when a feature is done.
4. Every PR needs **at least 1 review**, and **Layana approves all merges into `main`**.
5. Do not edit another member's class directly. Ask the owner or open a PR.
6. Pull from `dev` before starting new work.
7. If you are stuck for more than 1 hour, ask in the group chat.

### Commit message style
```
<type>: <short description>
```
Examples: `feat: add Strike card`, `fix: reshuffle discard when draw pile is empty`, `docs: update README`

---

## Week Plan

| Days | Layana | Hana | Sadissela | Saja |
|---|---|---|---|---|
| 1-2 | Interfaces + repo setup | Combatant, Player, Enemy | SpireMapNode, NodeType | Enums + Card classes |
| 3-4 | GameEngine turn flow | 4 enemies | Combat nodes + relics | Concrete cards + strategies |
| 5 | Guardian + states | Enemy tuning | Shop + Campfire | DeckManager |
| 6-7 | Integration + SaveManager | Combat bug fixes | CustomCardCreator + node wiring | Card and deck tests |

---

## Coding Conventions

- Class names in `PascalCase`, methods and variables in `camelCase`, constants in `UPPER_SNAKE_CASE`.
- Keep game logic free of `System.out` and `Scanner`. Console input and output belong in `Main` / UI classes only.
- Add a short comment above every interface method describing what it does and what each parameter means.
- Do not leave unused fields or methods in your classes.

---

## Status

Work in progress. Project started as a one-week team build.
