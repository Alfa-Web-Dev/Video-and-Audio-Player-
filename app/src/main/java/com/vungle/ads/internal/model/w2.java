package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class w2 {

    @NotNull
    public static final v2 Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f80934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f80935b;

    static {
        Companion = new v2();
    }

    public /* synthetic */ w2(int r3, Integer r4, Boolean r5) {
        if ((r3 & 1) != 0) goto L5;
        this.f80934a = null;
    L7:
        if ((r3 & 2) != 0) goto L10;
        this.f80935b = null;
        return;
    L10:
        this.f80935b = r5;
        return;
    L5:
        this.f80934a = r4;
        goto L7
    }

    public static final void a(w2 r3, CompositeEncoder r4, PluginGeneratedSerialDescriptor r5) {
        Intrinsics.h(r3, "self");
        Intrinsics.h(r4, "output");
        Intrinsics.h(r5, "serialDesc");
        if (r4.shouldEncodeElementDefault(r5, 0) == false) goto L6;
    L7:
        r4.encodeNullableSerializableElement(r5, 0, IntSerializer.f93029a, r3.f80934a);
    L9:
        if (r4.shouldEncodeElementDefault(r5, 1) == false) goto L12;
    L13:
        r4.encodeNullableSerializableElement(r5, 1, BooleanSerializer.f92973a, r3.f80935b);
        return;
    L12:
        if (r3.f80935b != null) goto L13;
        return;
    L6:
        if (r3.f80934a == null) goto L9;
        goto L7
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof w2) == true) goto L8;
        return false;
    L8:
        w2 r6 = (w2) r5;
        if (Intrinsics.c(this.f80934a, r6.f80934a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f80935b, r6.f80935b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        Integer r3 = this.f80934a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        Boolean r7 = this.f80935b;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 + r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("LogMetricsSettings(errorLogLevel=");
        r3.append(this.f80934a);
        r3.append(", metricsEnabled=");
        r3.append(this.f80935b);
        r3.append(')');
        return r3.toString();
    }
}
