# LifeOfQuality

A quality of life plugin for Hytale servers.

## Installation

1. Copy `LifeOfQuality-1.0.0.jar` from `build/libs/` to your server's `mods/` folder
2. Restart the server

## Commands

| Command | Description |
|---------|-------------|
| `/flyspeed <multiplier>` | Set flight speed multiplier (1.0 = default, max 50) |
| `/nofog` | Remove fog for yourself |
| `/nofogserver` | Toggle server-wide fog removal (persists across restarts) |

Aliases: `/fs` for `/flyspeed`

## Permissions

Each command supports two permission formats:

| Command | Permission | Alt Permission |
|---------|------------|----------------|
| `/flyspeed` | `lifeofquality.flyspeed` | `loq.flyspeed` |
| `/nofog` | `lifeofquality.nofog` | `loq.nofog` |
| `/nofogserver` | `lifeofquality.nofogserver` | `loq.nofogserver` |

Grant permissions using the built-in `/perm` command:
```
/perm user add <uuid> lifeofquality.flyspeed
/perm group add admin lifeofquality.*
```

## Configuration

Config is stored in `mods/LifeOfQuality/config.json` and auto-saves when using `/nofogserver`.

## Building

```
gradle build
```

Output: `build/libs/LifeOfQuality-1.0.0.jar`
