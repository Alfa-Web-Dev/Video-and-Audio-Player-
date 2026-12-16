package com.vungle.ads.internal;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f80662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DisplayMetrics f80663b;

    public m0(Context r3) {
        Intrinsics.h(r3, "context");
        this.f80662a = r3;
        DisplayMetrics r4 = new DisplayMetrics();
        this.f80663b = r4;
        Object r5 = r3.getSystemService("window");
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) r5).getDefaultDisplay().getMetrics(r4);
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof m0) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f80662a, ((m0) r4).f80662a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f80662a.hashCode();
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("DeviceScreenInfo(context=");
        r3.append(this.f80662a);
        r3.append(')');
        return r3.toString();
    }
}
