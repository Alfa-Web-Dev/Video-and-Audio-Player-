package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Ri {
    public static SharedPreferences a() {
        Context r3 = Ji.f46860a;
        if (r3 == null) goto L5;
        String r4 = r3.getPackageName();
    L6:
        String r5 = r4 + "_preferences";
        if (r3 != null) goto L9;
        return null;
    L9:
        return r3.getSharedPreferences(r5, 0);
    L5:
        r4 = null;
        goto L6
    }
}
