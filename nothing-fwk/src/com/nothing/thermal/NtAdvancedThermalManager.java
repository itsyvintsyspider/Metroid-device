/*
 * SPDX-FileCopyrightText: Afnaan Shifau
 * SPDX-License-Identifier: Apache-2.0
 */
package com.nothing.thermal;

import android.content.Context;
import android.os.Bundle;

import java.util.List;

/**
 * Nothing's advanced thermal mitigation API. On stock, NothingProxy pushes
 * per-app thermal configs to a mitigation registry in Nothing's system server,
 * which relays them to apps that register for thermal events. We ship neither
 * the registry nor any app that listens, so updates have nowhere to go and
 * there is no cached config to return.
 */
public class NtAdvancedThermalManager {
    public static final String EXTRA_KEY_MITIGATE_THERMAL_LEVEL = "thermalLevel";
    public static final String EXTRA_KEY_MITIGATE_THERMAL_TEMP = "thermalTemp";
    public static final String EXTRA_KEY_SCENE = "scene";
    public static final String EXTRA_KEY_TOP_APP = "topApp";
    public static final String EXTRA_KEY_TOP_APP_CATEGORY = "category";

    private static NtAdvancedThermalManager sInstance;

    public static synchronized NtAdvancedThermalManager getInstance(Context context) {
        if (sInstance == null) {
            sInstance = new NtAdvancedThermalManager();
        }
        return sInstance;
    }

    private NtAdvancedThermalManager() {}

    public void retrieveCachedConfig(List<ThermalInfo> infos, Bundle extras) {}

    public void notifyThermalStatusUpdate(List<ThermalInfo> thermalInfos, Bundle extra) {}
}
