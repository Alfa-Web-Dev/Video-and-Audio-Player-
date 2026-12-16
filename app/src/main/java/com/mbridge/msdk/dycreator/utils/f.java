package com.mbridge.msdk.dycreator.utils;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile f f53323b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.mbridge.msdk.dycreator.engine.b f53324a;

    static {
    }

    private f(Context r3) {
        this.f53324a = null;
        com.mbridge.msdk.dycreator.engine.b r4 = com.mbridge.msdk.dycreator.engine.b.a();
        this.f53324a = r4;
        r4.a(r3, "");
    }

    public static f a(Context r3) {
        if (f53323b != null) goto L16;
        monitor-enter(f.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f53323b != null) goto L11;
        f53323b = new f(r3.getApplicationContext());     // Catch: Throwable -> L9
    L11:
        monitor-exit(f.class);     // Catch: Throwable -> L9
    L16:
        return f53323b;
    }

    public View a(String r3) {
        if (new File(r3).exists() == true) goto L5;
        return null;
    L5:
        return this.f53324a.e(r3);
    }

    public View a(ViewGroup r7, String r8) {
        if (r7 != null) goto L5;
    L19:
        return null;
    L5:
        if (TextUtils.isEmpty(r8) == true) goto L19;
        if (r7.getId() != r8.hashCode()) goto L10;
        return r7;
    L10:
        int r3 = r7.getChildCount();
        int r4 = 0;
    L11:
        if (r4 >= r3) goto L19;
        View r5 = r7.getChildAt(r4);
        if (r5.getId() == r8.hashCode()) goto L14;
        if ((r5 instanceof ViewGroup) == false) goto L18;
        a((ViewGroup) r5, r8);
    L18:
        r4 = r4 + 1;
        goto L11
    L14:
        return r5;
    }
}
