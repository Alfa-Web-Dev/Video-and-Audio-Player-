package com.apm.insight.runtime;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e f24282b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f24283a;

    static {
        f24282b = new AnonymousClass1();
    }

    e() {
        this(f24282b);
    }

    @Nullable
    public Object a(String r3) {
        e r4 = this.f24283a;
        if (r4 != null) goto L5;
        return null;
    L5:
        return r4.a(r3);
    }

    @Nullable
    public Object b(String r3) {
        e r4 = this.f24283a;
        if (r4 != null) goto L5;
        return null;
    L5:
        return r4.b(r3);
    }

    private e(e r3) {
        this.f24283a = r3;
    }
}
