/*
 * SPDX-FileCopyrightText: Afnaan Shifau
 * SPDX-License-Identifier: Apache-2.0
 */
package com.nothing;

import android.app.AppOpsManager;

import java.util.ArrayList;
import java.util.List;

/**
 * Nothing's extension manager. On stock it calls Nothing's NtExService in the
 * system server, and returns these same results whenever that service is
 * unavailable, which it always is here.
 */
public class NothingExManager {
    private static volatile NothingExManager sInstance;

    public static NothingExManager getInstance() {
        if (sInstance == null) {
            synchronized (NothingExManager.class) {
                if (sInstance == null) {
                    sInstance = new NothingExManager();
                }
            }
        }
        return sInstance;
    }

    private NothingExManager() {}

    public List<AppOpsManager.PackageOps> getPackagesForOps(int[] ops) {
        return new ArrayList<>();
    }

    public boolean isCtsRunning() {
        return false;
    }

    public boolean isPrivateAppMediaPlaying() {
        return false;
    }
}
