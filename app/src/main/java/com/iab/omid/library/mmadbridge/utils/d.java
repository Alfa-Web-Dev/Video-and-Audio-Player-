package com.iab.omid.library.mmadbridge.utils;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public static void a(String r3) {
        if (com.iab.omid.library.mmadbridge.a.f45747a.booleanValue() == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L9;
        Log.i("OMIDLIB", r3);
        return;
    }

    public static void b(String r3) {
        if (com.iab.omid.library.mmadbridge.a.f45747a.booleanValue() == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L9;
        Log.w("OMIDLIB", r3);
        return;
    }

    public static void a(String r3, Exception r4) {
        if (com.iab.omid.library.mmadbridge.a.f45747a.booleanValue() == true) goto L5;
    L6:
        if (r4 == null) goto L9;
    L7:
        Log.e("OMIDLIB", r3, r4);
        return;
    L9:
        return;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L7;
        goto L6
    }
}
