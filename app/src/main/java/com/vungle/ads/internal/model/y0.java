package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class y0 {

    @NotNull
    public static final x0 Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f80947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f80948b;

    static {
        Companion = new x0();
    }

    public y0(int r3, int r4) {
        this.f80947a = r3;
        this.f80948b = r4;
    }

    public static final void a(y0 r3, CompositeEncoder r4, PluginGeneratedSerialDescriptor r5) {
        Intrinsics.h(r3, "self");
        Intrinsics.h(r4, "output");
        Intrinsics.h(r5, "serialDesc");
        r4.encodeIntElement(r5, 0, r3.f80947a);
        r4.encodeIntElement(r5, 1, r3.f80948b);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof y0) == true) goto L8;
        return false;
    L8:
        y0 r6 = (y0) r5;
        if (this.f80947a == r6.f80947a) goto L12;
        return false;
    L12:
        if (this.f80948b == r6.f80948b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = Integer.hashCode(this.f80947a) * 31;
        return Integer.hashCode(this.f80948b) + r3;
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("AdSizeParam(width=");
        r3.append(this.f80947a);
        r3.append(", height=");
        r3.append(this.f80948b);
        r3.append(')');
        return r3.toString();
    }

    public /* synthetic */ y0(int r3, int r4, int r5) {
        if (3 == (r3 & 3)) goto L5;
        PluginExceptionsKt.a(r3, 3, w0.f80932a.getDescriptor());
    L5:
        this.f80947a = r4;
        this.f80948b = r5;
    }
}
