package com.google.android.gms.internal.consent_sdk;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzct {

    @Nullable
    @GuardedBy("DeviceId.class")
    private static String zza;

    public static synchronized String zza(Context r3) {
        monitor-enter(zzct.class);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L18;
        ContentResolver r4 = r3.getContentResolver();     // Catch: Throwable -> L14
        if (r4 != null) goto L9;
        String r5 = null;
    L10:
        if (r5 != null) goto L12;
    L16:
        r5 = "emulator";
    L17:
        zza = zzb(r5);     // Catch: Throwable -> L14
        goto L18
    L12:
        if (zzdb.zza(true) == false) goto L17;
    L9:
        r5 = Settings.Secure.getString(r4, "android_id");     // Catch: Throwable -> L14
    L18:
        String r6 = zza;     // Catch: Throwable -> L14
        monitor-exit(zzct.class);
        return r6;
    }

    private static String zzb(String r5) {
        int r3 = 0;
    L4:
        if (r3 >= 3) goto L15;
        MessageDigest r4 = MessageDigest.getInstance(SameMD5.TAG);     // Catch: NoSuchAlgorithmException -> L7 ArithmeticException -> L10
        r4.update(r5.getBytes());     // Catch: NoSuchAlgorithmException -> L7 ArithmeticException -> L10
        goto L8
    L6:
        return String.format("%032X", new Object[]{new BigInteger(1, r4.digest())});
    L7:
        r3 = r3 + 1;
    L8:
        return "";
    L15:
        return "";
    }
}
