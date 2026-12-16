package com.iab.omid.library.unity3d.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static f f45929b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f45930a;

    static {
        f45929b = new f();
    }

    private f() {
    }

    public static f b() {
        return f45929b;
    }

    public Context a() {
        return this.f45930a;
    }

    public void a(Context r3) {
        if (r3 == null) goto L4;
        Context r4 = r3.getApplicationContext();
    L5:
        this.f45930a = r4;
        return;
    L4:
        r4 = null;
        goto L5
    }
}
