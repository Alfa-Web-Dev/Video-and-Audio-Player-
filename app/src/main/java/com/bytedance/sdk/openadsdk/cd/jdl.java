package com.bytedance.sdk.openadsdk.cd;

import ads_mobile_sdk.bp4;
import ads_mobile_sdk.io4;
import ads_mobile_sdk.ko4;
import android.graphics.Insets;
import android.os.Build;
import android.view.WindowInsets;
import androidx.annotation.Nullable;
import androidx.core.view.d2;
import androidx.core.view.e2;
import androidx.core.view.g2;
import androidx.core.view.i2;
import androidx.core.view.j2;

/* JADX INFO: loaded from: classes3.dex */
public class jdl {
    public static int nf(@Nullable WindowInsets r3) {
        if (r3 != null) goto L6;
        return 0;
    L6:
        if (Build.VERSION.SDK_INT < 30) goto L10;
        Insets r4 = bp4.a(r3, e2.a());
        Insets r5 = bp4.a(r3, i2.a());
        Insets r6 = bp4.a(r3, g2.a());
        return qam(ko4.a(r4), ko4.a(r5), ko4.a(r6));
    L10:
        return r3.getSystemWindowInsetBottom();
    }

    public static int qam(@Nullable WindowInsets r3) {
        if (r3 != null) goto L6;
        return 0;
    L6:
        if (Build.VERSION.SDK_INT < 30) goto L10;
        Insets r4 = bp4.a(r3, d2.a());
        Insets r5 = bp4.a(r3, j2.a());
        return qam(io4.a(r4), io4.a(r5));
    L10:
        return r3.getSystemWindowInsetTop();
    }

    public static int qam(int r3, int r4) {
        return Math.max(r3, r4);
    }

    public static int qam(int r3, int r4, int r5) {
        return Math.max(r3, Math.max(r4, r5));
    }
}
