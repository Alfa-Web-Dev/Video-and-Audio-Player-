package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class q3 {

    @NotNull
    public static final p3 Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f80877b;

    static {
        Companion = new p3();
    }

    public /* synthetic */ q3(int r3, String r4, String r5) {
        if ((r3 & 1) != 0) goto L5;
        this.f80876a = null;
    L7:
        if ((r3 & 2) != 0) goto L10;
        this.f80877b = null;
        return;
    L10:
        this.f80877b = r5;
        return;
    L5:
        this.f80876a = r4;
        goto L7
    }

    public static final void a(q3 r3, CompositeEncoder r4, PluginGeneratedSerialDescriptor r5) {
        Intrinsics.h(r3, "self");
        Intrinsics.h(r4, "output");
        Intrinsics.h(r5, "serialDesc");
        if (r4.shouldEncodeElementDefault(r5, 0) == false) goto L6;
    L7:
        r4.encodeNullableSerializableElement(r5, 0, StringSerializer.f93097a, r3.f80876a);
    L9:
        if (r4.shouldEncodeElementDefault(r5, 1) == false) goto L12;
    L13:
        r4.encodeNullableSerializableElement(r5, 1, StringSerializer.f93097a, r3.f80877b);
        return;
    L12:
        if (r3.f80877b != null) goto L13;
        return;
    L6:
        if (r3.f80876a == null) goto L9;
        goto L7
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof q3) == true) goto L8;
        return false;
    L8:
        q3 r6 = (q3) r5;
        if (Intrinsics.c(this.f80876a, r6.f80876a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f80877b, r6.f80877b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        String r3 = this.f80876a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.f80877b;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 + r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("RtbRequest(sdkUserAgent=");
        r3.append(this.f80876a);
        r3.append(", mediationName=");
        r3.append(this.f80877b);
        r3.append(')');
        return r3.toString();
    }

    public q3(String r3) {
        this.f80876a = r3;
        this.f80877b = "";
    }
}
