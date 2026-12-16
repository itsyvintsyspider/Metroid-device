/*
 * SPDX-FileCopyrightText: Afnaan Shifau
 * SPDX-License-Identifier: Apache-2.0
 */
package com.nothing.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemProperties;
import android.util.Log;

import java.util.List;
import java.util.Locale;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/** Nothing font, locale and config-encryption helpers, matching stock. */
public class Utils {
    private static final String TAG = "NtUtils";

    private static final List<String> NDOT_LANGUAGES = List.of("en", "fr", "de", "it", "af",
            "da", "es", "et", "fi", "tl", "nb", "sv", "nl", "ru", "uk", "bg", "sr", "be", "mk",
            "pt");
    private static final List<String> NTYPE_LANGUAGES = List.of("en", "fr", "de", "it", "af",
            "da", "es", "et", "fi", "tl", "nb", "sv", "nl");

    public static boolean isSupportNdot(String locale) {
        return ("ja".equals(locale) && "1".equals(SystemProperties.get("persist.sys.ndot.ja", "")))
                || NDOT_LANGUAGES.contains(new Locale(locale).getLanguage());
    }

    public static boolean isSupportNType(String locale) {
        return locale != null && NTYPE_LANGUAGES.contains(new Locale(language(locale)).getLanguage());
    }

    public static boolean isNdotEnable() {
        return "1".equals(SystemProperties.get("persist.sys.ndot.enable", "0"));
    }

    /** Serbian in Cyrillic or Latin script uses Noto Serif. */
    public static boolean isNotoSerif(String locale) {
        if (locale == null || !locale.contains("sr")) {
            return false;
        }
        String current = Locale.getDefault().toString();
        return current.contains("Cyrl") || current.contains("Latn");
    }

    public static byte[] encrypt(byte[] plaintext, String key) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(getDefaultKey(key).getBytes(), "AES"));
        return cipher.doFinal(plaintext);
    }

    public static byte[] decrypt(byte[] cipherText, String key) {
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE,
                    new SecretKeySpec(getDefaultKey(key).getBytes(), "AES"));
            return cipher.doFinal(cipherText);
        } catch (Exception e) {
            Log.e(TAG, "decrypt failed", e);
            return null;
        }
    }

    /** First 16 characters of brand + key + model + product, repeated as needed. */
    public static String getDefaultKey(String key) {
        String seed = SystemProperties.get("ro.product.brand")
                + SystemProperties.get("ro.product.system.model")
                + SystemProperties.get("ro.build.product");
        if (seed.isEmpty()) {
            seed = "0";
        }
        StringBuilder sb = new StringBuilder(SystemProperties.get("ro.product.brand"))
                .append(key)
                .append(SystemProperties.get("ro.product.system.model"))
                .append(SystemProperties.get("ro.build.product"));
        while (sb.length() <= 16) {
            sb.append(seed);
        }
        return sb.substring(0, 16);
    }

    public static Bitmap drawableToBitmap(Drawable drawable) {
        if (drawable instanceof BitmapDrawable bitmapDrawable
                && bitmapDrawable.getBitmap() != null) {
            return bitmapDrawable.getBitmap();
        }
        int width = drawable.getIntrinsicWidth();
        int height = drawable.getIntrinsicHeight();
        Bitmap bitmap = width <= 0 || height <= 0
                ? Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888)
                : Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmap;
    }

    private static String language(String locale) {
        return locale.contains("_") ? locale.split("_")[0] : locale;
    }
}
