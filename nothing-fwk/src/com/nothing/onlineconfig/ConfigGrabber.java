/*
 * SPDX-FileCopyrightText: Afnaan Shifau
 * SPDX-License-Identifier: Apache-2.0
 */
package com.nothing.onlineconfig;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;

import com.nothing.utils.Utils;

import org.json.JSONArray;

/**
 * Reads a project's online config from the provider hosted by NothingProxy.
 * The stored value is Base64(AES(Base64(json))) under Utils' default key.
 */
public class ConfigGrabber {
    private static final String TAG = "ConfigGrabber";
    static final String AUTHORITY = "com.nothing.proxy.onlineconfig.provider";
    private static final String COLUMN = "config_content";

    private final String mProjectName;
    private final ContentResolver mResolver;

    public ConfigGrabber(Context context, String projectName) {
        mProjectName = projectName;
        mResolver = context.getContentResolver();
    }

    public JSONArray grabConfig() {
        try (Cursor cursor = mResolver.query(uri(mProjectName), new String[] {COLUMN},
                null, null, null)) {
            if (cursor.moveToFirst()) {
                String json = decode(cursor.getString(cursor.getColumnIndex(COLUMN)));
                if (!TextUtils.isEmpty(json)) {
                    return new JSONArray(json);
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "grabConfig error", e);
        }
        return null;
    }

    String getProjectName() {
        return mProjectName;
    }

    static Uri uri(String projectName) {
        return Uri.parse("content://" + AUTHORITY + "/" + projectName);
    }

    private static String decode(String stored) {
        byte[] plain = Utils.decrypt(Base64.decode(stored.getBytes(), Base64.DEFAULT), "");
        return new String(Base64.decode(plain, Base64.DEFAULT));
    }
}
