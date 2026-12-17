/*
 * SPDX-FileCopyrightText: Afnaan Shifau
 * SPDX-License-Identifier: Apache-2.0
 */
package com.nothing.onlineconfig;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;

import org.json.JSONArray;

/** Delivers a project's online config to the updater whenever it changes. */
public class ConfigObserver extends ContentObserver {
    public interface ConfigUpdater {
        void updateConfig(JSONArray config);
    }

    private final ConfigGrabber mConfigGrabber;
    private final ConfigUpdater mConfigUpdater;
    private final ContentResolver mResolver;

    public ConfigObserver(Context context, Handler handler, ConfigUpdater configUpdater,
            String projectName) {
        super(handler);
        mConfigGrabber = new ConfigGrabber(context, projectName);
        mConfigUpdater = configUpdater;
        mResolver = context.getContentResolver();
    }

    public void register() {
        mResolver.registerContentObserver(
                ConfigGrabber.uri(mConfigGrabber.getProjectName()), false, this);
    }

    public void unregister() {
        mResolver.unregisterContentObserver(this);
    }

    @Override
    public void onChange(boolean selfChange) {
        mConfigUpdater.updateConfig(mConfigGrabber.grabConfig());
    }
}
