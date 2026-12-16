package com.google.android.play.core.splitinstall.testing;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
abstract class zzu {
    zzu() {
    }

    abstract zzu a(int r3);

    abstract zzu b(Map r3);

    abstract zzv c();

    abstract Map d();

    final zzv e() {
        b(Collections.unmodifiableMap(d()));
        return c();
    }
}
