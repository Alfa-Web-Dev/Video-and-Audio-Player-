package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    @NotNull
    public static final e Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f80720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f80721b;

    static {
        Companion = new e();
    }

    public /* synthetic */ f(int r3, Integer r4, Integer r5) {
        if ((r3 & 1) != 0) goto L5;
        this.f80720a = 0;
    L7:
        if ((r3 & 2) != 0) goto L10;
        this.f80721b = 0;
        return;
    L10:
        this.f80721b = r5;
        return;
    L5:
        this.f80720a = r4;
        goto L7
    }

    public static final void a(f r3, CompositeEncoder r4, PluginGeneratedSerialDescriptor r5) {
        Intrinsics.h(r3, "self");
        Intrinsics.h(r4, "output");
        Intrinsics.h(r5, "serialDesc");
        if (r4.shouldEncodeElementDefault(r5, 0) == true) goto L10;
        Integer r6 = r3.f80720a;
        if (r6 == null) goto L10;
        if (r6.intValue() != 0) goto L10;
    L12:
        if (r4.shouldEncodeElementDefault(r5, 1) == true) goto L19;
        Integer r7 = r3.f80721b;
        if (r7 == null) goto L19;
        if (r7.intValue() != 0) goto L19;
        return;
    L19:
        r4.encodeNullableSerializableElement(r5, 1, IntSerializer.f93029a, r3.f80721b);
        return;
    L10:
        r4.encodeNullableSerializableElement(r5, 0, IntSerializer.f93029a, r3.f80720a);
        goto L12
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof f) == true) goto L8;
        return false;
    L8:
        f r6 = (f) r5;
        if (Intrinsics.c(this.f80720a, r6.f80720a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f80721b, r6.f80721b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        Integer r3 = this.f80720a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        Integer r7 = this.f80721b;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 + r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("AdSizeInfo(width=");
        r3.append(this.f80720a);
        r3.append(", height=");
        r3.append(this.f80721b);
        r3.append(')');
        return r3.toString();
    }
}
