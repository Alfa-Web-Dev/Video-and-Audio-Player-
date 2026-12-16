package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f2 {

    @NotNull
    public static final e2 Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Long f80724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f80725b;

    static {
        Companion = new e2();
    }

    public /* synthetic */ f2(int r3, Long r4, Integer r5) {
        if ((r3 & 1) != 0) goto L5;
        r4 = 1000L;
    L5:
        this.f80724a = r4;
        if ((r3 & 2) != 0) goto L9;
        this.f80725b = 3;
        return;
    L9:
        this.f80725b = r5;
    }

    public static final void a(f2 r5, CompositeEncoder r6, PluginGeneratedSerialDescriptor r7) {
        Intrinsics.h(r5, "self");
        Intrinsics.h(r6, "output");
        Intrinsics.h(r7, "serialDesc");
        if (r6.shouldEncodeElementDefault(r7, 0) == true) goto L10;
        Long r3 = r5.f80724a;
        if (r3 == null) goto L10;
        if (r3.longValue() != 1000) goto L10;
    L12:
        if (r6.shouldEncodeElementDefault(r7, 1) == true) goto L19;
        Integer r4 = r5.f80725b;
        if (r4 == null) goto L19;
        if (r4.intValue() != 3) goto L19;
        return;
    L19:
        r6.encodeNullableSerializableElement(r7, 1, IntSerializer.f93029a, r5.f80725b);
        return;
    L10:
        r6.encodeNullableSerializableElement(r7, 0, LongSerializer.f93042a, r5.f80724a);
        goto L12
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof f2) == true) goto L8;
        return false;
    L8:
        f2 r6 = (f2) r5;
        if (Intrinsics.c(this.f80724a, r6.f80724a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f80725b, r6.f80725b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        Long r3 = this.f80724a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        Integer r7 = this.f80725b;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 + r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("CleverCache(diskSize=");
        r3.append(this.f80724a);
        r3.append(", diskPercentage=");
        r3.append(this.f80725b);
        r3.append(')');
        return r3.toString();
    }
}
