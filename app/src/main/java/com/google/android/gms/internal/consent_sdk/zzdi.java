package com.google.android.gms.internal.consent_sdk;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdi {
    static final CharSequence zza(Object r3, String r4) {
        Objects.requireNonNull(r3);
        if ((r3 instanceof CharSequence) == false) goto L7;
        return (CharSequence) r3;
    L7:
        return r3.toString();
    }
}
