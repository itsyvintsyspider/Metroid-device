/*
 * SPDX-FileCopyrightText: Afnaan Shifau
 * SPDX-License-Identifier: Apache-2.0
 */

package vendor.hardware.light;

/**
 * Nothing Glyph extension, attached to android.hardware.light.ILights/default
 * with AIBinder_setExtension by the stock vendor.qti.hardware.lights.service.
 *
 * Wire contract recovered from stock NOS 5.0 (nt-services.jar stub and the
 * vendor.hardware.light-V1-ndk_platform.so symbols). Method order defines the
 * transaction codes (1..11) and must not change. The stock framework only uses
 * setLightExtensionState and setLightFrame.
 */
@VintfStability
interface ILightsExtension {
    /** Select a built-in mode for a light. state bit 1: play from CSV. */
    oneway void setLightExtensionState(int lightId, long state, int brightness);

    /** Push a raw frame. frameColors are per-LED values after the device remap. */
    void setLightFrame(int lightId, boolean enable, in int[] frameColors, int brightness);

    oneway void setLightMusicState(int lightId, in LightMusicState state);
    oneway void setLightBatteryState(int lightId, in LightBatteryState state);
    oneway void setLightRearCameraState(int lightId, in LightRearCamState state);
    oneway void setLightExclamationState(int lightId, in LightExclamationState state);
    oneway void setLightSettingState(int lightId, in LightSettingState state);

    void registerStateListener(in LightsExtensionStateListener listener);
    void unregisterStateListener(in LightsExtensionStateListener listener);

    int getTempCsvBuildID(in String csvPath);

    HwExtLight[] getLights();
}
