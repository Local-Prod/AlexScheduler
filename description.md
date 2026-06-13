# ⏳ DeltaScheduler

A lightweight, high-performance daily task scheduling plugin for **Paper**, **Purpur**, and **Spigot** Minecraft servers. 

DeltaScheduler allows server administrators to execute console commands automatically at specific times of the day (e.g., daily events, automated key giveaways, database updates, or server cleanups) with sub-second accuracy and zero overhead.

---

## ⚡ Features

- 📅 **Independent Daily Schedules:** Configure multiple named schedules, each with its own list of execution times and commands.
- ⏱️ **Flexible Time Formats:** Supports both `HH:mm` (e.g., `12:00`) and `HH:mm:ss` (e.g., `23:59:59`) for exact command dispatching.
- 🚀 **Ultra-Efficient Ticking Engine:** Calculates executions based on Unix epoch time. The plugin performs simple millisecond checks on tick to prevent CPU overhead.
- 🔌 **PlaceholderAPI Support:** Fully integrated placeholders showing remaining days, hours, minutes, and seconds until the next nearest execution.
- 💾 **Intelligent Placeholder Caching:** Custom refresh rates for placeholders to ensure zero lag on servers with high player counts.
- 🌍 **Fully Translatable:** All user-facing messages are fully translatable with Hex color formatting support (`&#RRGGBB`).
- 🛡️ **Safe Console Dispatches:** Dispatches commands directly through the console sender, bypassing permission bypass or execution issues.

---

## ⚙️ Configuration

### `config.yml`
Configure your scheduling rules and refresh delays here:

```yaml
scheduler:
  # Daily execution times. Accepted formats: HH:mm or HH:mm:ss
  # Each named schedule contains its trigger times (comma-separated first element)
  # followed by the command(s) to execute.
  times:
    hourly_announcement:
      - "00:00, 01:00, 02:00, 03:00, 04:00, 05:00, 06:00, 07:00, 08:00, 09:00, 10:00, 11:00, 12:00, 13:00, 14:00, 15:00, 16:00, 17:00, 18:00, 19:00, 20:00, 21:00, 22:00, 23:00"
      - "[command] say This is a message from DeltaScheduler plugin, sent on every clock hour and you can edit it in config.yml"

placeholders:
  # Update intervals (seconds) for each placeholder cache.
  # Format: %placeholder%: delay in seconds
  # Set to 0 to update on every request (useful for real-time seconds).
  update-intervals:
    "%deltascheduler_time_left%": 0
    "%deltascheduler_time_days%": 1
    "%deltascheduler_time_hours%": 1
    "%deltascheduler_time_minutes%": 1
    "%deltascheduler_time_seconds%": 1
```

### 🌍 Multi-language & Localization
DeltaScheduler supports multiple languages out-of-the-box. The plugin extracts default translation files to the `lang/` subdirectory inside the plugin folder.

You can select the active language in `config.yml` using the `language` key:
```yaml
# Select plugin language.
# Verified: bg (Bulgarian), en (English)
# Machine Translated: de, it, zh, ja, es, fr, ru, pt, pl, tr, uk, cs, el, nl, sv, da, fi, hu, ro
language: "en"
```

Currently supported language files:
- **Verified:** `bg` (Bulgarian 🇧🇬), `en` (English 🇺🇸)
- **Machine Translated:** `de` (German 🇩🇪), `it` (Italian 🇮🇹), `zh` (Chinese 🇨🇳), `ja` (Japanese 🇯🇵), `es` (Spanish 🇪🇸), `fr` (French 🇫🇷), `ru` (Russian 🇷🇺), `pt` (Portuguese 🇵🇹), `pl` (Polish 🇵🇱), `tr` (Turkish 🇹🇷), `uk` (Ukrainian 🇺🇦), `cs` (Czech 🇨🇿), `el` (Greek 🇬🇷), `nl` (Dutch 🇳🇱), `sv` (Swedish 🇸🇪), `da` (Danish 🇩🇰), `fi` (Finnish 🇫🇮), `hu` (Hungarian 🇭🇺), `ro` (Romanian 🇷🇴)

---

## 🛠️ Commands & Permissions

| Command | Permission | Description |
| :--- | :--- | :--- |
| `/deltascheduler reload` | `deltascheduler.admin` | Reloads config & language files and rebuilds active schedules. |
| `/deltascheduler time` | `deltascheduler.admin` | Shows current server time and system timezone details. |

---

## 📊 Placeholders (PlaceholderAPI)

These placeholders display the remaining duration until the next closest scheduled event across **all** active schedules:

| Placeholder | Example Output | Description |
| :--- | :--- | :--- |
| `%deltascheduler_time_left%` | `1d 4h 32m 15s` | Complete countdown string formatted based on remaining time. |
| `%deltascheduler_time_days%` | `1` | Number of whole days remaining. |
| `%deltascheduler_time_hours%` | `4` | Number of hours remaining. |
| `%deltascheduler_time_minutes%` | `32` | Number of minutes remaining. |
| `%deltascheduler_time_seconds%` | `15` | Number of seconds remaining. |

---

## 🔌 Compatibility & Technical Details

### 🎮 Supported Server Platforms
- **Paper, Purpur, Spigot:** 🟢 **100% Compatible** (Minecraft 1.21.x – 26.x+).
- **Folia:** 🔴 **Incompatible.** Folia's regional multi-threaded ticking model does not support standard synchronous Bukkit schedulers.

### ☕ Requirements
- **Java Version:** **Java 21** or higher.
- **Minecraft Version:** Tested across **1.21.4, 1.21.8, 1.21.11, 26.1, 26.1.2, 26.2** and newer releases.

---

## 📄 License
This project is licensed under the permissive **MIT License**. You are free to view, modify, distribute, or incorporate it into your own open or closed-source projects.
