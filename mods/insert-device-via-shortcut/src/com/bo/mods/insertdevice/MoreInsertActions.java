package com.bo.mods.insertdevice;

import bml.actions.ActionProvider;
import bml.actions.Actions;

/**
 * Local addition: declares the original actions (by InsertDeviceActions) and then
 * Kontakt 8 and Valhalla VintageVerb, inserted by their VST3 IDs. The IDs come from
 * Bitwig's own device settings (Library/.settings/devices/vst3-...): read while the
 * plug-ins were loaded, so they are the IDs of Bitwig's VST3 index on this machine.
 * Compiled against the shipped helper.jar (no Bitwig classes referenced here), so it
 * needs no 6.1.4 stub jar: InsertDevice.insertVst3 does the Bitwig work.
 */
public final class MoreInsertActions implements ActionProvider {
    /** Native Instruments Kontakt 8 (VST3 ID). */
    static final String KONTAKT_8 = "5653544E694B386B6F6E74616B742038";
    /** Valhalla VintageVerb (VST3 ID). */
    static final String VINTAGE_VERB = "5653547665653376616C68616C6C6176";

    @Override
    public void declare(Actions actions) {
        // The original actions first: Tool, Chain, Pro-Q 4, every Bitwig device
        new InsertDeviceActions().declare(actions);

        // Then the locally added plug-ins
        actions.action("bo_tools_insert_kontakt_8", "Insert Kontakt 8 (VST3)")
               .category("insert_device_instruments")
               .onRun(context -> InsertDevice.insertVst3(context.widget(), KONTAKT_8, "Kontakt 8 (VST3)"));
        actions.action("bo_tools_insert_valhalla_vintage_verb", "Insert Valhalla VintageVerb (VST3)")
               .category("insert_device_audio_fx")
               .onRun(context -> InsertDevice.insertVst3(context.widget(), VINTAGE_VERB, "Valhalla VintageVerb (VST3)"));
        actions.action("bo_tools_insert_pro_c_2", "Insert Pro-C 2 (VST3)")
               .category("insert_device_audio_fx")
               .onRun(context -> InsertDevice.insertVst3(context.widget(), "79F415E3C8E74807AD5DA3CF7024F618", "Pro-C 2 (VST3)"));
        actions.action("bo_tools_insert_pro_l_2", "Insert Pro-L 2 (VST3)")
               .category("insert_device_audio_fx")
               .onRun(context -> InsertDevice.insertVst3(context.widget(), "AFD92F729A0447B7B5E8D1D568DEA985", "Pro-L 2 (VST3)"));
        actions.action("bo_tools_insert_pro_r_2", "Insert Pro-R 2 (VST3)")
               .category("insert_device_audio_fx")
               .onRun(context -> InsertDevice.insertVst3(context.widget(), "6070873C802A4B078FC06AB5459154E9", "Pro-R 2 (VST3)"));
        actions.action("bo_tools_insert_phase_plant", "Insert Phase Plant (VST3)")
               .category("insert_device_instruments")
               .onRun(context -> InsertDevice.insertVst3(context.widget(), "EEB4229B003247D2007429F2006DAB52", "Phase Plant (VST3)"));
        actions.action("bo_tools_insert_serum_2", "Insert Serum 2 (VST3)")
               .category("insert_device_instruments")
               .onRun(context -> InsertDevice.insertVst3(context.widget(), "56534558667350736572756D20320000", "Serum 2 (VST3)"));
        actions.action("bo_tools_insert_current", "Insert Current (VST3)")
               .category("insert_device_instruments")
               .onRun(context -> InsertDevice.insertVst3(context.widget(), "ABCDEF019182FAEB4D696E6943555252", "Current (VST3)"));
    }
}
