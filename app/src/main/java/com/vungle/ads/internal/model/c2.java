package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c2 {

    @NotNull
    public static final b2 Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f80708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f80709b;

    static {
        Companion = new b2();
    }

    public /* synthetic */ c2(int r3, Boolean r4, Long r5) {
        if ((r3 & 1) != 0) goto L5;
        r4 = Boolean.FALSE;
    L5:
        this.f80708a = r4;
        if ((r3 & 2) != 0) goto L9;
        this.f80709b = Long.MAX_VALUE;
        return;
    L9:
        this.f80709b = r5;
    }

    public static final void a(c2 r5, CompositeEncoder r6, PluginGeneratedSerialDescriptor r7) {
        Intrinsics.h(r5, "self");
        Intrinsics.h(r6, "output");
        Intrinsics.h(r7, "serialDesc");
        if (r6.shouldEncodeElementDefault(r7, 0) == false) goto L6;
    L7:
        r6.encodeNullableSerializableElement(r7, 0, BooleanSerializer.f92973a, r5.f80708a);
    L9:
        if (r6.shouldEncodeElementDefault(r7, 1) == true) goto L16;
        Long r3 = r5.f80709b;
        if (r3 == null) goto L16;
        if (r3.longValue() != Long.MAX_VALUE) goto L16;
        return;
    L16:
        r6.encodeNullableSerializableElement(r7, 1, LongSerializer.f93042a, r5.f80709b);
        return;
    L6:
        if (Intrinsics.c(r5.f80708a, Boolean.FALSE) == true) goto L9;
        goto L7
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof c2) == true) goto L8;
        return false;
    L8:
        c2 r6 = (c2) r5;
        if (Intrinsics.c(this.f80708a, r6.f80708a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f80709b, r6.f80709b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        Boolean r3 = this.f80708a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        Long r7 = this.f80709b;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 + r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("AutoRedirect(allowAutoRedirect=");
        r3.append(this.f80708a);
        r3.append(", afterClickDuration=");
        r3.append(this.f80709b);
        r3.append(')');
        return r3.toString();
    }
}
