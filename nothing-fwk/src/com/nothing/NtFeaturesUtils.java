/*
 * SPDX-FileCopyrightText: Afnaan Shifau
 * SPDX-License-Identifier: Apache-2.0
 */

package com.nothing;

import android.os.SystemProperties;
import android.util.Log;

import java.math.BigInteger;
import java.util.BitSet;

/**
 * Nothing feature switches, decoded the way stock does: start from the base
 * mask, then flip the bits named by each diff mask that applies.
 *
 * Stock reads ro.build.nothing.feature.* keyed by Build.PRODUCT and
 * Build.DEVICE, which on stock are the SKU product (e.g. MetroidEEA) and
 * device. Here the same masks come from the vendor copies, keyed by the
 * vendor product and device names, which carry those stock values.
 */
public class NtFeaturesUtils extends NtFeatures {
    private static final String TAG = "NtFeatures";
    private static final String PREFIX = "ro.vendor.nothing.feature.";
    private static final BitSet sFeatures = new BitSet(FEATURE_LENGTH + 1);

    static {
        String product = SystemProperties.get("ro.product.vendor.name");
        String device = SystemProperties.get("ro.product.vendor.device");

        set(mask(PREFIX + "base"));
        flip(mask(PREFIX + "diff.product." + product));
        flip(mask(PREFIX + "diff.device." + device));
        flip(mask("persist.sys.config.custom"));
        if ("pro".equalsIgnoreCase(SystemProperties.get("ro.boot.pbid", "base"))) {
            flip(mask(PREFIX + "diff.plus." + device));
        }
        if ("true".equalsIgnoreCase(SystemProperties.get("ro.product.os.cmf", "false"))) {
            flip(mask(PREFIX + "diff.os.cmf"));
        }
        flip(mask("persist.custom"));
    }

    private static BigInteger mask(String prop) {
        String value = SystemProperties.get(prop, "0").replace("0x", "").replace("L", "");
        try {
            return new BigInteger(value, 16);
        } catch (NumberFormatException e) {
            Log.w(TAG, "Bad feature mask in " + prop + ": " + value);
            return BigInteger.ZERO;
        }
    }

    private static void set(BigInteger mask) {
        for (int i = 0; i < mask.bitLength(); i++) {
            if (mask.testBit(i)) sFeatures.set(i);
        }
    }

    private static void flip(BigInteger mask) {
        for (int i = 0; i < mask.bitLength(); i++) {
            if (mask.testBit(i)) sFeatures.flip(i);
        }
    }

    /** Whether every given feature is enabled. */
    public static boolean isSupport(int... features) {
        boolean supported = true;
        for (int feature : features) {
            if (feature < FEATURE_BIT_BASE || feature > FEATURE_LENGTH) {
                return false;
            }
            if (!sFeatures.get(feature)) {
                supported = false;
            }
        }
        return supported;
    }
}
