package com.google.android.gms.internal.location;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeq extends zzep {
    public static boolean zza(@CheckForNull Object r3, @CheckForNull Object r4) {
        if (r3 != r4) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
    L9:
        return false;
    L7:
        if (r3.equals(r4) == false) goto L9;
        return true;
    }
}
