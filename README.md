# 🌌 Dynamic Asteroids for Starsector

[![Game Version](https://img.shields.io/badge/Starsector-0.98.5a--RC4%20%7C%200.98.5a-blue.svg)](https://fractalsoftworks.com/)
[![Java Compatibility](https://img.shields.io/badge/Java-8%20(Bytecode%2052.0)-green.svg)]()
[![LunaLib](https://img.shields.io/badge/LunaLib-Required-orange.svg)]()
[![Latest Release](https://img.shields.io/badge/Release-v2.1.1-brightgreen.svg)](https://github.com/keltuze/DynamicAsteroids/releases/tag/v2.1.1)

> **Breathes life into static asteroid belts and deep space combat!**  
> In vanilla Starsector, asteroids just hang motionless in space. **Dynamic Asteroids** transforms them into rushing kinetic rivers of space debris, derelict recovery operations, interactive salvage gathering, and tactical survival challenges during combat.

---

## 📦 Download (v2.1.1)

| Edition | Package | Highlights | Direct Download |
| :--- | :---: | :--- | :--- |
| **Standard Edition** | 🇬🇧 English | Full mod package. English is the default in-game language; Russian can be enabled in LunaLib. | [**`DynamicAsteroids_v2.1.1.zip`**](https://github.com/keltuze/DynamicAsteroids/releases/download/v2.1.1/DynamicAsteroids_v2.1.1.zip) |

> 🔗 All release assets and past versions are available on the [**GitHub Releases Page**](https://github.com/keltuze/DynamicAsteroids/releases).

---

## 🌐 Language

* **English is the default language** for in-game combat messages, HUD warnings and notifications.
* **Russian is available through LunaLib:** open **LunaLib (F2) → Dynamic Asteroids → Mod language**, select `ru`, then press **Save**. The change is applied immediately without restarting the game or battle.
* **The LunaLib settings page itself is English-only for now.** Only the in-game mod messages switch to Russian.

---

## 🚀 What's New in v2.1.1

### 🧹 1. Campaign-Detachable New Saves
* **New saves no longer keep the mod attached to the campaign.** The mod does not persist its campaign listener in newly created saves.
* **Safe mid-campaign removal:** you can disable or remove Dynamic Asteroids from an existing campaign without `CannotResolveClassException` errors or broken save data.
* Existing saves created by older versions are cleaned up automatically by `DynamicAsteroidsModPlugin`.

### 🌐 2. English by Default, Russian via LunaLib
* **English is the default language** for all in-game mod messages.
* **Russian can be enabled in LunaLib:** **LunaLib (F2) → Dynamic Asteroids → Mod language → `ru` → Save**.
* **The settings page remains in English for now.** The switch changes in-game messages only; the LunaLib configuration text is not translated yet.

### 🔧 3. Stability & Compatibility Fixes
* **Java 17 reflection fixes** for modern JVMs and custom Starsector runtimes.
* **No more log spam** from repeated warnings and errors.
* **Reduced stutter** through combat-loop allocation and per-frame overhead cleanup.
* **Reliable derelict recovery:** stabilized derelicts are consistently delivered to the player fleet, and asteroid fleet credit is handled correctly.

### ☄️ 4. Core v2.1.x Gameplay
* **Zero-allocation combat loop:** thousands of lines of dead code and per-frame allocations removed to reduce GC pressure.
* **Cinematic megalith rebalance:** colossal megaliths are 50% slower, heavier and easier for the fleet to react to.
* **Disciplined point defense:** PD weapons ignore colossal megaliths and prioritize missiles, strike craft and destructible rocks.
* **Smooth shield magnet:** cargo pods, probes, cryopods and other valuables are pulled directly to the hull; derelicts moor safely outside the shield.
* **60-second asteroid loot cooldown:** valuable drops from small asteroids are paced, while megaliths keep their independent rare loot rolls.

---

## 🌟 Core Features

### 🧲 Directional Shield Tractor Beam & Mooring
* **Directional Shield Vectors:** Active shields act as tractor beams. Directional shields pull within their forward shield arc, while 360° omni-shields and phase cloaks pull from all angles.
* **Non-Linear Attraction & Mass Ratio:** Pull force scales smoothly as targets draw closer. Heavy capital ships reel in lightweight containers effortlessly, while frigates towing massive derelicts pull themselves toward the hulk.
* **Pure Velocity Damping:** Targets lock into formation at your shield perimeter without bouncing, clipping, or rubber-banding.

### ⚓ Derelict Ship Rescue Operations
* Abandoned hulls occasionally drift through combat. Protect them from incoming meteors and hostile fire for 60 seconds, and they will be **safely recovered directly into your fleet after battle**.

### 📦 Interactive Containers & Hazardous Fuel Tanks
* **Loot Caches:** Domain survey probes, equipment caches, cryopods and fighter LPC chips drift through space — fly into them or reel them in with shields to loot cargo.
* **Volatile Fuel Canisters:** Highly volatile fuel tanks detonate with massive high-explosive blast waves upon impact or weapon hits — detonate them near enemy clusters.
* **Smart Point Defense:** Friendly PD turrets automatically shoot down dangerous asteroids while sparing valuable salvage containers.

### 🎛️ Five Live LunaLib Presets (F2)
Switch presets on the fly in the **LunaLib (F2)** menu without restarting:
1. **Balanced Standard [Default]:** 600 u/s stream velocity, balanced collisions, full AI evasion and PD defense.
2. **Cinematic Soft:** Gentle flow (400 u/s), reduced density, fragile debris easily shattered by point defense.
3. **Asteroid Storm:** Fast flow (1,200 u/s), high density, frequent formation strikes.
4. **Extreme Chaos:** Hypervelocity stream (3,000 u/s), high ramming damage. High risk, high salvage.
5. **Custom:** Complete manual control over every slider.

### 🎮 Refit Simulator Hotkeys
Test features safely in the simulator:
* `[/]` — Toggle asteroid stream ON / OFF
* `[']` *(Apostrophe)* — Spawn a drifting derelict
* `[;]` *(Semicolon)* — Spawn a random loot cache / probe / tank
* `[L]` — Spawn a colossal megalith boulder
* `[Shift +]` / `[Shift -]` — Adjust asteroid stream capacity
* `[Ctrl +]` / `[Ctrl -]` — Adjust asteroid stream velocity

---

## 🛠️ Installation

1. Download [`DynamicAsteroids_v2.1.1.zip`](https://github.com/keltuze/DynamicAsteroids/releases/download/v2.1.1/DynamicAsteroids_v2.1.1.zip).
2. Extract into your `Starsector/mods/` directory.
3. Ensure **LunaLib** is installed and enabled.
4. Activate **Dynamic Asteroids** in the launcher.
5. Save-game compatible. New saves are detached from the mod and safe to remove mid-campaign.

### Language setup
* Default in-game language: **English**.
* To switch to Russian: **LunaLib (F2) → Dynamic Asteroids → Mod language → `ru` → Save**.
* The LunaLib settings page remains in English for now.

---

## 🤖 AI Transparency Disclosure

* All Java code in this mod was machine-generated through iterative architectural prompting and dialogue with AI assistants.
* The human author acted as the creative director, gameplay designer, and QA tester: identifying physics bounds, diagnosing Starsector engine collision quirks, designing terrain detection logic, evaluating save-file safety, and directing multiple architectural refactors for lightweight performance.

---

**Author:** keltuze  
**Contact (Discord):** `keltuze`
