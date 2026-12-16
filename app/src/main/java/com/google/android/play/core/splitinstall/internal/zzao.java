package com.google.android.play.core.splitinstall.internal;

import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public final class zzao {
    public static zzan a() {
        switch(Build.VERSION.SDK_INT) {
            case 24: goto L16;
            case 25: goto L14;
            case 26: goto L12;
            case 27: goto L6;
            default: goto L10;
        };
    L6:
        if (Build.VERSION.PREVIEW_SDK_INT != 0) goto L10;
        return new zzbe();
    L12:
        return new zzbd();
    L14:
        return new zzba();
    L16:
        return new zzaz();
    L10:
        return new zzbg();
    }
}
