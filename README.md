<p align="center">
  <img src="assets/logo_transparent.png" alt="AlexScheduler Logo" width="180" height="180" />
</p>

<h1 align="center">AlexScheduler</h1>

<p align="center">
  <a href="https://papermc.io"><img src="https://img.shields.io/badge/Platform-Paper%20%2F%20Purpur%20%2F%20Spigot-green.svg" alt="Platform" /></a>
  <a href="https://www.oracle.com/java/"><img src="https://img.shields.io/badge/Java-21%2B-blue.svg" alt="Java Version" /></a>
  <a href="https://papermc.io"><img src="https://img.shields.io/badge/API-1.21%20--%2026.x-orange.svg" alt="API" /></a>
  <a href="https://maven.apache.org/"><img src="https://img.shields.io/badge/Build-Maven-blue.svg" alt="Build Tool" /></a>
</p>

<p align="center">
  A highly efficient and customizable Paper/Spigot Minecraft plugin that executes console commands on daily schedules. Designed for performance and ease of use, with full PlaceholderAPI integration and configurable timezone/cache structures.
</p>

---

## 🚀 Features

- ⏰ **Individual Schedules**: Each schedule operates independently with its own execution times and commands.
- 🕒 **Flexible Time Formats**: Supports both `HH:mm` (e.g. `14:30`) and `HH:mm:ss` (e.g. `23:59:59`) formats.
- 🌐 **21-Language Localization**: Full translation support across 21 languages stored under `lang/` with automatic resource extraction.
- 🏷️ **Standardized Prefixes**: Configurable `{prefix}` placeholder replacement across all language entries.
- ⚡ **PlaceholderAPI Integration**: Exposes time remaining placeholders with configurable cache update intervals.

---

## 📸 Preview

<p align="center">
  <img src="assets/screenshots/time_and_broadcast.png" alt="Scheduler Time and Broadcast" width="580" />
</p>
<p align="center">
  <img src="assets/screenshots/console_papi.png" alt="Startup and PlaceholderAPI Registration" width="760" />
</p>

---

## ⚙️ Configuration (`config.yml`)

```yaml
# Select plugin language: bg, en, de, it, zh, ja, es, fr, ru, pt, pl, tr, uk, cs, el, nl, sv, da, fi, hu, ro
language: "en"

scheduler:
  times:
    hourly_announcement:
      - "00:00, 01:00, 02:00, 03:00, 04:00, 05:00, 06:00, 07:00, 08:00, 09:00, 10:00, 11:00, 12:00, 13:00, 14:00, 15:00, 16:00, 17:00, 18:00, 19:00, 20:00, 21:00, 22:00, 23:00"
      - "[command] say This is a message from AlexScheduler plugin, sent on every clock hour and you can edit it in config.yml"

placeholders:
  update-intervals:
    "%alexscheduler_time_left%": 0
    "%alexscheduler_time_days%": 1
    "%alexscheduler_time_hours%": 1
    "%alexscheduler_time_minutes%": 1
    "%alexscheduler_time_seconds%": 1
```

---

## 📜 Commands & Permissions

| Command | Permission | Description |
| :--- | :--- | :--- |
| `/alexscheduler reload` / `/as reload` | `alexscheduler.admin` | Reloads configuration and language assets |
| `/alexscheduler time` / `/as time` | `alexscheduler.admin` | Displays current server time and timezone |

---

## 📊 Placeholders (PlaceholderAPI)

| Placeholder | Output Example | Description |
| :--- | :--- | :--- |
| `%alexscheduler_time_left%` | `1d 4h 32m 15s` | Complete countdown string |
| `%alexscheduler_time_days%` | `1` | Days remaining |
| `%alexscheduler_time_hours%` | `4` | Hours remaining |
| `%alexscheduler_time_minutes%` | `32` | Minutes remaining |
| `%alexscheduler_time_seconds%` | `15` | Seconds remaining |

---

## 🔌 Compatibility

- **Paper / Spigot / Purpur**: Fully supported (Minecraft 1.17 – 1.21.x+).
- **Folia**: ❌ **Not compatible.** Folia's multi-threaded regional ticking model is incompatible with standard Bukkit synchronous schedulers.

---

## 🛠️ Building

Requires **Java 21+** and **Maven**:

```bash
mvn clean package
```

The compiled artifact will be placed in `target/AlexScheduler-1.2.1.jar`.
