/*
 * SPDX-FileCopyrightText: Afnaan Shifau
 * SPDX-License-Identifier: Apache-2.0
 */

package vendor.hardware.light;

@VintfStability
interface LightsExtensionStateListener {
    oneway void onStateChange(int lightId, int state);
}
