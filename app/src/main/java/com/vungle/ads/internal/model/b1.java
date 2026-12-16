package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b1 {

    @NotNull
    public static final a1 Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80701a;

    static {
        Companion = new a1();
    }

    public /* synthetic */ b1(int r3, String r4) {
        if (1 == (r3 & 1)) goto L5;
        PluginExceptionsKt.a(r3, 1, z0.f80956a.getDescriptor());
    L5:
        this.f80701a = r4;
    }

    public static final void a(b1 r3, CompositeEncoder r4, PluginGeneratedSerialDescriptor r5) {
        Intrinsics.h(r3, "self");
        Intrinsics.h(r4, "output");
        Intrinsics.h(r5, "serialDesc");
        r4.encodeStringElement(r5, 0, r3.f80701a);
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof b1) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f80701a, ((b1) r4).f80701a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f80701a.hashCode();
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("CCPA(status=");
        r3.append(this.f80701a);
        r3.append(')');
        return r3.toString();
    }

    public b1(String r3) {
        Intrinsics.h(r3, "status");
        this.f80701a = r3;
    }
}
