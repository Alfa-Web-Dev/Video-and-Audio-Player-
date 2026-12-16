package com.iab.omid.library.mmadbridge.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static g f45795b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f45796a;

    static {
        f45795b = new g();
    }

    private g() {
    }

    public static g b() {
        return f45795b;
    }

    public Context a() {
        return this.f45796a;
    }

    public void a(Context r3) {
        if (r3 == null) goto L4;
        Context r4 = r3.getApplicationContext();
    L5:
        this.f45796a = r4;
        return;
    L4:
        r4 = null;
        goto L5
    }
}
