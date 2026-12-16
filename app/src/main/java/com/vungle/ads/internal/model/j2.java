package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class j2 {

    @NotNull
    public static final i2 Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Long f80813a;

    static {
        Companion = new i2();
    }

    public /* synthetic */ j2(int r3, Long r4) {
        if ((r3 & 1) != 0) goto L6;
        this.f80813a = null;
        return;
    L6:
        this.f80813a = r4;
    }

    public static final void a(j2 r3, CompositeEncoder r4, PluginGeneratedSerialDescriptor r5) {
        Intrinsics.h(r3, "self");
        Intrinsics.h(r4, "output");
        Intrinsics.h(r5, "serialDesc");
        if (r4.shouldEncodeElementDefault(r5, 0) == false) goto L6;
    L7:
        r4.encodeNullableSerializableElement(r5, 0, LongSerializer.f93042a, r3.f80813a);
        return;
    L6:
        if (r3.f80813a != null) goto L7;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof j2) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f80813a, ((j2) r4).f80813a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        Long r3 = this.f80813a;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.hashCode();
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("ConfigSettings(refreshTime=");
        r3.append(this.f80813a);
        r3.append(')');
        return r3.toString();
    }

    public final Long a() {
        return this.f80813a;
    }
}
