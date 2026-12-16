package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class t2 {

    @NotNull
    public static final r2 Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f80900a;

    static {
        Companion = new r2();
    }

    public /* synthetic */ t2(int r3, Integer r4) {
        if ((r3 & 1) != 0) goto L6;
        this.f80900a = null;
        return;
    L6:
        this.f80900a = r4;
    }

    public static final void a(t2 r3, CompositeEncoder r4, PluginGeneratedSerialDescriptor r5) {
        Intrinsics.h(r3, "self");
        Intrinsics.h(r4, "output");
        Intrinsics.h(r5, "serialDesc");
        if (r4.shouldEncodeElementDefault(r5, 0) == false) goto L6;
    L7:
        r4.encodeNullableSerializableElement(r5, 0, IntSerializer.f93029a, r3.f80900a);
        return;
    L6:
        if (r3.f80900a != null) goto L7;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof t2) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f80900a, ((t2) r4).f80900a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        Integer r3 = this.f80900a;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.hashCode();
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("IABSettings(tcfStatus=");
        r3.append(this.f80900a);
        r3.append(')');
        return r3.toString();
    }
}
