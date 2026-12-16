package com.bytedance.qam.qam;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class no {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f25996a;

    public static Context a() {
        return f25996a;
    }

    public static void b(Context r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Context r4 = r3.getApplicationContext();
        if (r4 == null) goto L8;
        f25996a = r4;
        return;
    L8:
        f25996a = r3;
    }
}
