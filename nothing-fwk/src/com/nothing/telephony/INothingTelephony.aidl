/*
 * SPDX-FileCopyrightText: Afnaan Shifau
 * SPDX-License-Identifier: Apache-2.0
 */

package com.nothing.telephony;

import android.os.Bundle;

/** Generic getter/setter channel to Nothing's telephony service (stock ABI). */
interface INothingTelephony {
    Bundle generalGetter(String methodName, in Bundle bundle);
    Bundle generalSetter(String methodName, in Bundle bundle);
}
