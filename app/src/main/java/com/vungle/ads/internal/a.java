package com.vungle.ads.internal;

import com.google.android.gms.cast.MediaError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends h {
    public a() {
        super(MediaError.ERROR_TYPE_ERROR, 6, 0);
    }

    @Override // com.vungle.ads.internal.h
    public final boolean a(h r3) {
        Intrinsics.h(r3, "adState");
        if (r3 != h.f80589f) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "failed";
    }
}
