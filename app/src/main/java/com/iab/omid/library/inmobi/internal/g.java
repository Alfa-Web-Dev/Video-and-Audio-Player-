package com.iab.omid.library.inmobi.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static g f45660b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f45661a;

    static {
        f45660b = new g();
    }

    private g() {
    }

    public static g b() {
        return f45660b;
    }

    public Context a() {
        return this.f45661a;
    }

    public void a(Context r3) {
        if (r3 == null) goto L4;
        Context r4 = r3.getApplicationContext();
    L5:
        this.f45661a = r4;
        return;
    L4:
        r4 = null;
        goto L5
    }
}
