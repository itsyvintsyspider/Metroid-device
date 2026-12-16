/*
 * SPDX-FileCopyrightText: Afnaan Shifau
 * SPDX-License-Identifier: Apache-2.0
 */
package com.nothing.kafka;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.UserHandle;
import android.util.Log;

/** Watches one event tag on the kafka provider hosted by NothingProxy. */
public class EventObserver extends ContentObserver {
    private static final String TAG = "EventObserver";

    public interface EventCallback {
        void updateEvent(String value);
    }

    private final Context mContext;
    private final Uri mUri;
    private ContentResolver mResolver;
    private EventCallback mCallback;
    private boolean mNeedUpdate;

    public EventObserver(Context context, Handler handler, String eventTag) {
        super(handler);
        mContext = context;
        mResolver = context.getContentResolver();
        mUri = Uri.parse("content://" + EventProducer.AUTHORITY + "/" + eventTag);
    }

    /** @param needUpdate pass the event's current value to the callback */
    public void register(EventCallback callback, boolean needUpdate) {
        mNeedUpdate = needUpdate;
        mCallback = callback;
        mResolver.registerContentObserver(mUri, false, this);
    }

    public void register(EventCallback callback, boolean needUpdate, UserHandle user) {
        mNeedUpdate = needUpdate;
        mCallback = callback;
        try {
            mResolver = mContext.createPackageContextAsUser(mContext.getPackageName(), 0, user)
                    .getContentResolver();
        } catch (Exception e) {
            Log.e(TAG, e.getMessage());
        }
        mResolver.registerContentObserverAsUser(mUri, false, this, user);
    }

    public void unregister() {
        mResolver.unregisterContentObserver(this);
    }

    @Override
    public void onChange(boolean selfChange) {
        if (mCallback == null) {
            Log.e(TAG, "Callback is null");
            return;
        }
        mCallback.updateEvent(mNeedUpdate ? getEventValue() : null);
    }

    private String getEventValue() {
        try (Cursor cursor = mResolver.query(mUri, null, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {
                return cursor.getString(cursor.getColumnIndex("result"));
            }
        } catch (Exception e) {
            Log.d(TAG, e.getMessage());
        }
        return null;
    }
}
