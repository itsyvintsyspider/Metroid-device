/*
 * SPDX-FileCopyrightText: Afnaan Shifau
 * SPDX-License-Identifier: Apache-2.0
 */
package com.nothing.experience;

import android.content.Context;
import android.os.Bundle;

/**
 * Nothing's analytics entry point. Stock forwards events to Nothing's
 * telemetry SDK, which this build does not include, so nothing is logged and
 * every call reports that.
 */
public class AppTracking {
    private static volatile AppTracking sInstance;

    public static AppTracking getInstance(Context context) {
        if (sInstance == null) {
            synchronized (AppTracking.class) {
                if (sInstance == null) {
                    sInstance = new AppTracking();
                }
            }
        }
        return sInstance;
    }

    private AppTracking() {}

    public boolean logProductEvent(String eventName, Bundle eventParams) {
        return false;
    }

    public boolean logActivationEvent(String eventName, Bundle eventParams) {
        return false;
    }

    public boolean logQualityEvent(String eventName, Bundle eventParams) {
        return false;
    }
}
