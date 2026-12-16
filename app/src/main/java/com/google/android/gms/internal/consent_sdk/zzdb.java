package com.google.android.gms.internal.consent_sdk;

import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdb {
    public static boolean zza(boolean r3) {
        if (Build.VERSION.SDK_INT < 31) goto L16;
        String r4 = Build.FINGERPRINT;
        if (r4.contains("generic") == false) goto L7;
        return true;
    L7:
        if (r4.contains("emulator") == false) goto L9;
        return true;
    L9:
        if (Build.HARDWARE.contains("ranchu") == true) goto L18;
        return false;
    L18:
        return true;
    L16:
        return Build.DEVICE.startsWith("generic");
    }
}
