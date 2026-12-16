package com.google.android.play.core.splitinstall;

import ads_mobile_sdk.dh4;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class zzr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicReference f34921a = null;

    static {
        f34921a = new AtomicReference(null);
    }

    static zzq a() {
        return (zzq) f34921a.get();
    }

    public static void b(zzq r3) {
        AtomicReference r4 = f34921a;
    L4:
        if (dh4.a(r4, null, r3) == true) goto L8;
        if (r4.get() == null) goto L4;
        return;
    }
}
