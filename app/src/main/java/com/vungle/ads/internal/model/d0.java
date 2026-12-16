package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d0 {

    @NotNull
    public static final c0 Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f80712a;

    static {
        Companion = new c0();
    }

    public /* synthetic */ d0(int r3, g0 r4) {
        if ((r3 & 1) != 0) goto L6;
        this.f80712a = null;
        return;
    L6:
        this.f80712a = r4;
    }

    public static final void a(d0 r3, CompositeEncoder r4, PluginGeneratedSerialDescriptor r5) {
        Intrinsics.h(r3, "self");
        Intrinsics.h(r4, "output");
        Intrinsics.h(r5, "serialDesc");
        if (r4.shouldEncodeElementDefault(r5, 0) == false) goto L6;
    L7:
        r4.encodeNullableSerializableElement(r5, 0, e0.f80717a, r3.f80712a);
        return;
    L6:
        if (r3.f80712a != null) goto L7;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof d0) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f80712a, ((d0) r4).f80712a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        g0 r3 = this.f80712a;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.hashCode();
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("ViewAbility(om=");
        r3.append(this.f80712a);
        r3.append(')');
        return r3.toString();
    }
}
