# AUP-Bitwig

Mods for [Bitwig Studio](https://www.bitwig.com/) by AUP. They run with the [Patchbay](https://github.com/shaboogen-dev/Patchbay) mod loader (BML) and install and update through [Patchbay Launcher](https://github.com/arius77R/patchbay-launcher).

## Mods

### [Project: Export Filename Patterns](mods/export-filename-patterns)

Name exported files your way. Adds a **Filename…** button to Export Audio for patterns built from project, track, BPM, date, cue-section and stem tags, with separate patterns for tracks and for the master.

**Download:** [export-filename-patterns-1.5.0.zip](https://github.com/AUPhui/AUP-Bitwig/releases/download/export-filename-patterns-1.5.0/export-filename-patterns-1.5.0.zip)

Requires Bitwig Studio 6.1.7 and `notifications-framework` 0.3.0-dev.1 or later.

### [Insert Device via Shortcut](mods/insert-device-via-shortcut)

<img src="mods/insert-device-via-shortcut/media/shortcuts.png" alt="The Insert Device actions in Settings > Shortcuts" width="520">

A shortcut for every Bitwig effect and instrument. No action has a key of its own, so the mod never conflicts with your shortcuts: you assign the keys you want in **Settings > Shortcuts**.

**Download:** [insert-device-via-shortcut-0.1.0-dev.5.zip](https://github.com/AUPhui/AUP-Bitwig/releases/download/0.1.0-dev.5/insert-device-via-shortcut-0.1.0-dev.5.zip)

Requires Bitwig Studio 6.1.4 and [Framework: Actions and Menus](https://github.com/shaboogen-dev/Patchbay) (`action-menu-composition-framework`) 0.7.0-dev.1 or later, which comes with Patchbay.

### [Window: Keep Plug-in Interfaces Visible When Inactive (macOS)](mods/keep-plugin-interfaces)

Keeps a plug-in’s interface open when Bitwig becomes inactive, with a switch in **Settings → Mods**. macOS only.

**Download:** [keep-plugin-interfaces-1.0.2.zip](https://github.com/AUPhui/AUP-Bitwig/releases/download/keep-plugin-interfaces-1.0.2/keep-plugin-interfaces-1.0.2.zip)

Requires Bitwig Studio 6.1.7 and `preferences-composition-framework` 1.0.0 or later.

## Install

1. Install [Patchbay Launcher](https://github.com/arius77R/patchbay-launcher) and start Bitwig Studio once through it, so Patchbay (BML) is installed.
2. In the Launcher open **Sources → Mods → + Add**, type `AUPhui/AUP-Bitwig`, and press **Check**.
3. The mod appears under **Mods**; install it, then switch it on with **Load**.

The repository carries the GitHub topic `patchbay-mod`, which the Launcher uses to discover public mod repositories. Without the Launcher, download the ZIP above and use **Mods → Add Mod…** in Patchbay.

## Updates

Every version is a GitHub release asset named `<mod-id>-<version>.zip`, and the matching `mod.json` sits at `<mod-id>/mod.json` on `main` ([`insert-device-via-shortcut/mod.json`](insert-device-via-shortcut/mod.json), [`export-filename-patterns/mod.json`](export-filename-patterns/mod.json), [`keep-plugin-interfaces/mod.json`](keep-plugin-interfaces/mod.json)), as [Patchbay Launcher's publishing rules](https://github.com/arius77R/patchbay-launcher/blob/main/docs/PUBLISHING.md) require. When a new version is published, the Launcher offers the update on its next check, so updates arrive without reinstalling anything by hand.

## License

See [LICENSE](LICENSE).
