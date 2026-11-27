# AUP-Bitwig

Mods for [Bitwig Studio](https://www.bitwig.com/) by AUP. They run with the [Patchbay](https://github.com/shaboogen-dev/Patchbay) mod loader (BML) and install and update through [Patchbay Launcher](https://github.com/arius77R/patchbay-launcher).

## Mods

### [Insert Device via Shortcut](mods/insert-device-via-shortcut)

<img src="mods/insert-device-via-shortcut/media/shortcuts.png" alt="The Insert Device actions in Settings > Shortcuts" width="520">

A shortcut for every Bitwig effect and instrument. No action has a key of its own, so the mod never conflicts with your shortcuts: you assign the keys you want in **Settings > Shortcuts**.

**Download:** [insert-device-via-shortcut.zip](https://github.com/AUPhui/AUP-Bitwig/releases/latest/download/insert-device-via-shortcut.zip)

Requires Bitwig Studio 6.1.4 and [Framework: Actions and Menus](https://github.com/shaboogen-dev/Patchbay) (`action-menu-composition-framework`) 0.7.0-dev.1 or later, which comes with Patchbay.

## Install

1. Install [Patchbay Launcher](https://github.com/arius77R/patchbay-launcher) and start Bitwig Studio once through it, so Patchbay (BML) is installed.
2. In the Launcher open **Sources → Mods → + Add**, type `AUPhui/AUP-Bitwig`, and press **Check**.
3. The mod appears under **Mods**; install it, then switch it on with **Load**.

The Launcher lists this repository because it carries the GitHub topic `patchbay-mod`. Without the Launcher, download the ZIP above and use **Mods → Add Mod…** in Patchbay.

## Updates

Every version is a GitHub release asset named `<mod-id>-<version>.zip`, and the matching `mod.json` sits at [`insert-device-via-shortcut/mod.json`](insert-device-via-shortcut/mod.json) on `main`, as [Patchbay Launcher's publishing rules](https://github.com/arius77R/patchbay-launcher/blob/main/docs/PUBLISHING.md) require. When a new version is published, the Launcher offers the update on its next check, so updates arrive without reinstalling anything by hand.

## License

See [LICENSE](LICENSE).
