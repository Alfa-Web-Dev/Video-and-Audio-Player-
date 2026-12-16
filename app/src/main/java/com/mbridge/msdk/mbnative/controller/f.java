package com.mbridge.msdk.mbnative.controller;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes5.dex */
public class f {
    public static View a(Context r3, View r4) {
        View r5 = a(r3);
        View r6 = a(r4);
        if (r5 == null) goto L5;
        return r5;
    L5:
        return r6;
    }

    private static View a(Context r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if ((r3 instanceof Activity) == true) goto L9;
        return null;
    L9:
        return ((Activity) r3).getWindow().getDecorView().findViewById(R.id.content);
    }

    private static View a(View r3) {
        if (r3 != null) goto L15;
        return null;
    L15:
        ViewCompat.isAttachedToWindow(r3);     // Catch: Throwable -> L14
    L17:
        View r4 = r3.getRootView();     // Catch: Throwable -> L13
        if (r4 != null) goto L9;
        return null;
    L9:
        View r5 = r4.findViewById(R.id.content);     // Catch: Throwable -> L13
        if (r5 != null) goto L12;
        return r4;
    L12:
        return r5;
    L13:
        return null;
    }
}
