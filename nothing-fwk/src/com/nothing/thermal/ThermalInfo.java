/*
 * SPDX-FileCopyrightText: Afnaan Shifau
 * SPDX-License-Identifier: Apache-2.0
 */
package com.nothing.thermal;

import android.os.Parcel;
import android.os.Parcelable;

/** Thermal status of one mitigation unit. */
public class ThermalInfo implements Parcelable {
    public static final Parcelable.Creator<ThermalInfo> CREATOR = new Parcelable.Creator<>() {
        @Override
        public ThermalInfo createFromParcel(Parcel in) {
            return new ThermalInfo(in.readString(), in.readInt());
        }

        @Override
        public ThermalInfo[] newArray(int size) {
            return new ThermalInfo[size];
        }
    };

    private final String mUnit;
    private final int mStatus;

    public ThermalInfo(String unit, int status) {
        mUnit = unit;
        mStatus = status;
    }

    public String getUnit() {
        return mUnit;
    }

    public int getStatus() {
        return mStatus;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(mUnit);
        dest.writeInt(mStatus);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public int hashCode() {
        return mUnit.hashCode() * 31 + mStatus;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ThermalInfo other && other.mStatus == mStatus
                && other.mUnit.equals(mUnit);
    }

    @Override
    public String toString() {
        return "ThermalInfo{mType=" + mUnit + ", mStatus=" + mStatus + "}";
    }
}
