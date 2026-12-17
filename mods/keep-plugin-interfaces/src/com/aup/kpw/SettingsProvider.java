package com.aup.kpw;

import bml.preferences.Page;
import bml.preferences.PreferenceProvider;
import bml.preferences.Preferences;
import bml.preferences.Section;

/**
 * Puts the switch on Bitwig's shared "Mods" page in Settings, through Framework: Settings
 * (preferences-composition-framework). The framework calls declare() once, on Bitwig's UI thread.
 */
public final class SettingsProvider implements PreferenceProvider {
    @Override
    public void declare(Preferences preferences) {
        // The page every BML mod shares, so all mod options are in one place.
        Page mods = preferences.page("mods", "Mods");
        Section section = preferences.section(mods, "keep_plugin_interfaces", "Keep Plug-in Interfaces");
        preferences.checkbox("keep_on_deactivate",
                        "Keep plug-in interfaces visible while Bitwig is inactive")
                .in(section)
                .value(State::enabled, State::setEnabled);
    }
}
