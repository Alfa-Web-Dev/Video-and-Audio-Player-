package com.bytedance.sdk.openadsdk.component.reward.qam;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class bb {
    private static boolean lej(Activity r4, int r5) {
        if (r5 == 1) goto L14;
        if (r5 == 3) goto L8;
        return true;
    L8:
        if (com.bytedance.sdk.openadsdk.core.xi.nf.qam.qam(r4) == true) goto L10;
        return true;
    L10:
        return false;
    L14:
        if (com.bytedance.sdk.openadsdk.core.xi.nf.qam.nf(r4) == true) goto L16;
        return true;
    L16:
        return false;
    L11:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aO0/kAayRtWJT9lJjQWpJ1XGKJkTuXs=", "Uv0elgaybPePRt5elTCsJFT5C5oRv2zokkPSU5gQtCFU4A==", Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
        return false;
    }

    public static int nf(Activity r3, int r4) {
        return qam(r3, 1, r4);
    }

    public static int qam(int r3, boolean r4) {
        if (r3 != 2) goto L9;
        if (r4 == false) goto L7;
        return 8;
    L7:
        return 0;
    L9:
        return 1;
    }

    public static boolean qam(Activity r4, int r5) {
    L11:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aO0/kAayRtWJT9lJjQWpJ1XGKJkTuXs=", "WO8jswyuasKvWN5YggWhPFLhIw==", 45);
        return false;
    L4:
        if (qam(r4) == true) goto L6;
        return false;
    L6:
        if (lej(r4, r5) == true) goto L9;
        return false;
    L9:
        return true;
    }

    public static int qam(Activity r3, int r4, boolean r5, int r6) {
        return qam(r3, qam(r4, r5), r6);
    }

    public static int qam(Activity r3, int r4, int r5) {
        if (qam(r3, r5) == true) goto L16;
        Objects.toString(r3);
        return 0;
    L16:
    L13:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aO0/kAayRtWJT9lJjQWpJ1XGKJkTuXs=", "SOs5pwatfMKTXtJZowOpLVX6LIEKs2f0gUzSUZU=", 93);
        return 3;
    L7:
        if (r3.getRequestedOrientation() != r4) goto L10;
        return 2;
    L10:
        r3.toString();     // Catch: Throwable -> L13
        r3.setRequestedOrientation(r4);     // Catch: Throwable -> L13
        return 1;
    }

    private static boolean qam(Activity r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (Build.VERSION.SDK_INT == 26) goto L9;
        return true;
    L9:
        return false;
    }

    public static int qam(Activity r3, View r4, Configuration r5, int r6, boolean r7) {
        if (r3 == null) goto L43;
        if (r4 == null) goto L43;
        if (com.bytedance.sdk.openadsdk.core.xi.nf.qam.qam(r3) == false) goto L43;
        if (r5 != null) goto L13;
        Resources r8 = r3.getResources();
        if (r8 == null) goto L12;
        r5 = r8.getConfiguration();
        goto L13
    L12:
        r5 = null;
    L13:
        if (r5 == null) goto L43;
        int r9 = r5.orientation;
        if (r9 != 2) goto L18;
    L20:
        if (r7 == false) goto L44;
        if (r6 == r9) goto L43;
    L44:
        ViewGroup.LayoutParams r10 = r4.getLayoutParams();     // Catch: Throwable -> L26
        if ((r10 instanceof FrameLayout.LayoutParams) == false) goto L28;
        FrameLayout.LayoutParams r11 = (FrameLayout.LayoutParams) r10;     // Catch: Throwable -> L26
    L31:
        int r12 = 0;
        if (r9 != 2) goto L39;
        float[] r13 = oe.qam(r3, 2, false);     // Catch: Throwable -> L26
        if (r13.length <= 0) goto L36;
        r12 = (int) r13[0];     // Catch: Throwable -> L26
    L36:
        if (r12 <= 0) goto L43;
        r11.width = r12;     // Catch: Throwable -> L26
        r11.height = r12;     // Catch: Throwable -> L26
        r11.gravity = 17;     // Catch: Throwable -> L26
    L40:
        r4.setLayoutParams(r11);     // Catch: Throwable -> L26
        return r9;
    L39:
        r11.width = -1;     // Catch: Throwable -> L26
        r11.height = -1;     // Catch: Throwable -> L26
        r11.gravity = 0;     // Catch: Throwable -> L26
        goto L40
    L28:
        if (r10 == null) goto L30;
        r11 = new FrameLayout.LayoutParams(r10);     // Catch: Throwable -> L26
        goto L31
    L30:
        r11 = new FrameLayout.LayoutParams(-1, -1);     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aO0/kAayRtWJT9lJjQWpJ1XGKJkTuXs=", "Tv4plBe5RcaOTt5TiyGhL17cIpoXkGjej1/De4MDjClJ6SimAK5swo5j0XOJFKQtXw==", 204);
        goto L43
    L18:
        if (r9 == 1) goto L20;
    L43:
        return r6;
    }
}
