package com.vungle.ads.internal.util;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.webkit.WebView;
import com.vungle.ads.internal.presenter.k0;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b0 {
    public static int a(Context r3, int r4) {
        Intrinsics.h(r3, "context");
        return (int) ((r4 * r3.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static WebView a(Context r3, String r4) {
        Intrinsics.h(r3, "context");
        return k0.a(r3, r4);
    L8:
        e = move-exception;
        throw new InstantiationException("Cannot instantiate WebView due to Resources.NotFoundException: " + e + ".message");
    L5:
        e = move-exception;
        throw new InstantiationException(e.getMessage());
    }

    public static Pair a(Context r3) {
        Intrinsics.h(r3, "context");
        Resources r4 = r3.getApplicationContext().getResources();
        DisplayMetrics r5 = r4.getDisplayMetrics();
        int r6 = r4.getConfiguration().orientation;
        return new Pair(Integer.valueOf(Math.round(r5.widthPixels / r5.density)), Integer.valueOf(Math.round(r5.heightPixels / r5.density)));
    }
}
