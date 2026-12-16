package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public final class zzjh {
    public static void zza(@NonNull Bundle r4, @NonNull Object r5) {
        if ((r5 instanceof Double) == false) goto L7;
        r4.putDouble("value", ((Double) r5).doubleValue());
        return;
    L7:
        if ((r5 instanceof Long) == false) goto L10;
        r4.putLong("value", ((Long) r5).longValue());
        return;
    L10:
        r4.putString("value", r5.toString());
    }

    public static Object zzb(@NonNull Bundle r3, String r4, Class r5, Object r6) {
        Object r7 = r3.get(r4);
        if (r7 != null) goto L6;
        return r6;
    L6:
        if (r5.isAssignableFrom(r7.getClass()) == false) goto L9;
        return r7;
    L9:
        throw new IllegalStateException(String.format("Invalid conditional user property field type. '%s' expected [%s] but was [%s]", new Object[]{r4, r5.getCanonicalName(), r7.getClass().getCanonicalName()}));
    }
}
