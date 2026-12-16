package com.inmobi.media;

import android.os.Build;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Aa {
    public static final int a() {
        if (Build.VERSION.SDK_INT != 28) goto L6;
        return 2;
    L6:
        return 1;
    }
}
