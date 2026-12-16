package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class o1 {

    @NotNull
    public static final n1 Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80858a;

    static {
        Companion = new n1();
    }

    public /* synthetic */ o1(int r3, String r4) {
        if (1 == (r3 & 1)) goto L5;
        PluginExceptionsKt.a(r3, 1, m1.f80840a.getDescriptor());
    L5:
        this.f80858a = r4;
    }

    public static final void a(o1 r3, CompositeEncoder r4, PluginGeneratedSerialDescriptor r5) {
        Intrinsics.h(r3, "self");
        Intrinsics.h(r4, "output");
        Intrinsics.h(r5, "serialDesc");
        r4.encodeStringElement(r5, 0, r3.f80858a);
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof o1) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f80858a, ((o1) r4).f80858a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f80858a.hashCode();
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("IAB(tcf=");
        r3.append(this.f80858a);
        r3.append(')');
        return r3.toString();
    }

    public o1(String r3) {
        Intrinsics.h(r3, "tcf");
        this.f80858a = r3;
    }
}
