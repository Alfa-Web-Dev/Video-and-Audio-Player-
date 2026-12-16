package com.vungle.ads.internal.util;

import android.content.Intent;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f81447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Intent f81448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Intent f81449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.vungle.ads.internal.ui.m f81450d;

    public c(WeakReference r3, Intent r4, Intent r5, com.vungle.ads.internal.ui.m r6) {
        Intrinsics.h(r3, "context");
        this.f81447a = r3;
        this.f81448b = r4;
        this.f81449c = r5;
        this.f81450d = r6;
    }

    public final com.vungle.ads.internal.ui.m a() {
        return this.f81450d;
    }

    public final WeakReference b() {
        return this.f81447a;
    }

    public final Intent c() {
        return this.f81448b;
    }

    public final Intent d() {
        return this.f81449c;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof c) == true) goto L8;
        return false;
    L8:
        c r6 = (c) r5;
        if (Intrinsics.c(this.f81447a, r6.f81447a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f81448b, r6.f81448b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f81449c, r6.f81449c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f81450d, r6.f81450d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f81447a.hashCode() * 31;
        Intent r4 = this.f81448b;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        Intent r8 = this.f81449c;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 + r9) * 31;
        com.vungle.ads.internal.ui.m r11 = this.f81450d;
        if (r11 == null) goto L15;
        r5 = r11.hashCode();
    L15:
        return r10 + r5;
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("TargetActivityInfo(context=");
        r3.append(this.f81447a);
        r3.append(", deepLinkOverrideIntent=");
        r3.append(this.f81448b);
        r3.append(", defaultIntent=");
        r3.append(this.f81449c);
        r3.append(", adOpenCallback=");
        r3.append(this.f81450d);
        r3.append(')');
        return r3.toString();
    }
}
