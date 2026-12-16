package com.iab.omid.library.vungle.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static g f46084b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f46085a;

    static {
        f46084b = new g();
    }

    private g() {
    }

    public static g b() {
        return f46084b;
    }

    public Context a() {
        return this.f46085a;
    }

    public void a(Context r3) {
        if (r3 == null) goto L4;
        Context r4 = r3.getApplicationContext();
    L5:
        this.f46085a = r4;
        return;
    L4:
        r4 = null;
        goto L5
    }
}
