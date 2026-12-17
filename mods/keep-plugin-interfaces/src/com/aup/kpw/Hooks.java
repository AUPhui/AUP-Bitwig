package com.aup.kpw;

import bml.api.At;
import bml.api.Hook;
import com.bitwig.flt.app.gEH; // Bitwig's application window; its uzt() is the "app will become inactive" step
import com.bitwig.flt.document.core.iface.bMt; // a document; SQL() is "hide all device and plug-in windows"

/**
 * The mod's only hook.
 *
 * When Bitwig stops being the active application it runs gEH.uzt() -> gEH.BEX(), which calls
 * bMt.SQL() to hide every device and plug-in window ("Temporarily hiding all device windows").
 * This hook runs in place of that one call, so the decision is made per deactivation instead of
 * once at build time: with the switch on the windows are left alone, with it off Bitwig's own
 * method is called and the original behaviour is unchanged.
 *
 * Nothing else is touched, so switching devices or closing an interface still hides it as before.
 */
public final class Hooks {
    private Hooks() {
    }

    @Hook(target = gEH.class, method = "BEX", at = At.REPLACE_CALL,
          callOwner = bMt.class, call = "SQL", occurrence = 1, id = "keep-windows")
    public static void keepWindows(bMt document) {
        if (State.enabled()) {
            State.log("kept plug-in interfaces open while Bitwig is inactive");
            return;
        }
        // The switch is off: run Bitwig's own hide-all call.
        document.SQL();
    }
}
