/*
 * SPDX-FileCopyrightText: Afnaan Shifau
 * SPDX-License-Identifier: Apache-2.0
 */
package com.nothing.kafka;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.util.Log;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Publishes events to the kafka provider hosted by NothingProxy. */
public class EventProducer {
    private static final String TAG = "EventProducer";
    public static final String AUTHORITY = "com.nothing.proxy.kafka.provider";

    private static EventProducer sInstance;

    private final ContentResolver mResolver;
    private final ExecutorService mExecutor = Executors.newSingleThreadExecutor();

    public static synchronized EventProducer getInstance(Context context) {
        if (sInstance == null) {
            sInstance = new EventProducer(context);
        }
        return sInstance;
    }

    private EventProducer(Context context) {
        mResolver = context.getContentResolver();
    }

    public void fire(String eventTag, String eventValue) {
        mExecutor.execute(() -> {
            if (eventTag == null || eventValue == null) {
                return;
            }
            ContentValues values = new ContentValues();
            values.put("data", eventValue);
            try {
                mResolver.insert(Uri.parse("content://" + AUTHORITY + "/" + eventTag), values);
            } catch (Exception e) {
                Log.d(TAG, "Error: " + e.getMessage());
            }
        });
    }
}
