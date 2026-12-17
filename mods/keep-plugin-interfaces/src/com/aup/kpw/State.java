package com.aup.kpw;

import bml.api.Bml;

/**
 * The mod's one setting, stored by BML for this mod (mods/keep-plugin-interfaces/settings.properties
 * in BML's settings folder). Reads are in memory and safe on any thread; writes are flushed by BML.
 */
final class State {
    private static final Bml.Mod MOD = Bml.mod("keep-plugin-interfaces");

    /** The key in the settings file. */
    private static final String KEEP_ON_DEACTIVATE = "keep_on_deactivate";

    private State() {
    }

    /** Off unless the user turned it on. Never throws: a broken settings file must not break Bitwig. */
    static boolean enabled() {
        try {
            return MOD.settings().getBoolean(KEEP_ON_DEACTIVATE, false);
        } catch (Throwable ignored) {
            return false;
        }
    }

    static void setEnabled(boolean value) {
        try {
            MOD.settings().putBoolean(KEEP_ON_DEACTIVATE, value);
        } catch (Throwable ignored) {
            // Keep the previous value if the settings file can't be written.
        }
    }

    static void log(String message) {
        MOD.log(message);
    }
}
