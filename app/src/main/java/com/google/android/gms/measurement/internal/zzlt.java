package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.unity3d.ads.core.data.datasource.AndroidGoogleAppIdDataSource;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class zzlt {
    public static String zza(Context r3, String r4, String r5) {
        Preconditions.checkNotNull(r3);
        Resources r6 = r3.getResources();
        if (TextUtils.isEmpty(r5) == false) goto L6;
        r5 = zzhu.zza(r3);
    L6:
        return zzhu.zzb(AndroidGoogleAppIdDataSource.GOOGLE_APP_ID_RESOURCE_NAME, r6, r5);
    }

    public static Object zzb(Object r4) {
        if (r4 == null) goto L20;
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();     // Catch: Throwable -> L13
        ObjectOutputStream r5 = new ObjectOutputStream(r3);     // Catch: Throwable -> L13
        r5.writeObject(r4);     // Catch: Throwable -> L11
        r5.flush();     // Catch: Throwable -> L11
        ObjectInputStream r6 = new ObjectInputStream(new ByteArrayInputStream(r3.toByteArray()));     // Catch: Throwable -> L11
        Object r7 = r6.readObject();     // Catch: Throwable -> L9
        r5.close();     // Catch: Throwable -> L21
        r6.close();     // Catch: Throwable -> L21
        return r7;
    L9:
        Throwable th = th;
    L15:
        if (r5 == null) goto L17;
        r5.close();     // Catch: Throwable -> L21
    L17:
        if (r6 == null) goto L29;
        r6.close();     // Catch: Throwable -> L21
        throw th;     // Catch: Throwable -> L21
    L29:
        throw th;     // Catch: Throwable -> L21
    L11:
        th = move-exception;
        th = th;
        r6 = null;
    L13:
        th = move-exception;
        th = th;
        r6 = null;
        r5 = null;
    L20:
        return null;
    }

    public static String zzc(String r3, String[] r4, String[] r5) {
        Preconditions.checkNotNull(r4);
        Preconditions.checkNotNull(r5);
        int r6 = Math.min(r4.length, r5.length);
        int r7 = 0;
    L3:
        if (r7 >= r6) goto L14;
        String r8 = r4[r7];
        if (r3 != null) goto L7;
        if (r8 != null) goto L7;
    L12:
        return r5[r7];
    L7:
        if (r3 == null) goto L13;
        if (r3.equals(r8) == true) goto L12;
    L13:
        r7 = r7 + 1;
        goto L3
    L14:
        return null;
    }
}
