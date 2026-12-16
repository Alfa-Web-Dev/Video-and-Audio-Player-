package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class j0 {

    @NotNull
    public static final i0 Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f80808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f80809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f80810c;

    static {
        Companion = new i0();
    }

    public /* synthetic */ j0(int r3, Boolean r4, Boolean r5, Integer r6) {
        if ((r3 & 1) != 0) goto L5;
        this.f80808a = null;
    L7:
        if ((r3 & 2) != 0) goto L9;
        this.f80809b = null;
    L11:
        if ((r3 & 4) != 0) goto L14;
        this.f80810c = null;
        return;
    L14:
        this.f80810c = r6;
        return;
    L9:
        this.f80809b = r5;
        goto L11
    L5:
        this.f80808a = r4;
        goto L7
    }

    public static final void a(j0 r3, CompositeEncoder r4, PluginGeneratedSerialDescriptor r5) {
        Intrinsics.h(r3, "self");
        Intrinsics.h(r4, "output");
        Intrinsics.h(r5, "serialDesc");
        if (r4.shouldEncodeElementDefault(r5, 0) == false) goto L6;
    L7:
        r4.encodeNullableSerializableElement(r5, 0, BooleanSerializer.f92973a, r3.f80808a);
    L9:
        if (r4.shouldEncodeElementDefault(r5, 1) == false) goto L12;
    L13:
        r4.encodeNullableSerializableElement(r5, 1, BooleanSerializer.f92973a, r3.f80809b);
    L15:
        if (r4.shouldEncodeElementDefault(r5, 2) == false) goto L18;
    L19:
        r4.encodeNullableSerializableElement(r5, 2, IntSerializer.f93029a, r3.f80810c);
        return;
    L18:
        if (r3.f80810c != null) goto L19;
        return;
    L12:
        if (r3.f80809b == null) goto L15;
    L6:
        if (r3.f80808a == null) goto L9;
        goto L7
    }

    public final Boolean b() {
        return this.f80809b;
    }

    public final Integer c() {
        return this.f80810c;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof j0) == true) goto L8;
        return false;
    L8:
        j0 r6 = (j0) r5;
        if (Intrinsics.c(this.f80808a, r6.f80808a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f80809b, r6.f80809b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f80810c, r6.f80810c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        Boolean r3 = this.f80808a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        Boolean r7 = this.f80809b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        Integer r10 = this.f80810c;
        if (r10 == null) goto L15;
        r4 = r10.hashCode();
    L15:
        return r9 + r4;
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("WebViewSettings(allowFileAccessFromFileUrls=");
        r3.append(this.f80808a);
        r3.append(", allowUniversalAccessFromFileUrls=");
        r3.append(this.f80809b);
        r3.append(", layerType=");
        r3.append(this.f80810c);
        r3.append(')');
        return r3.toString();
    }

    public final Boolean a() {
        return this.f80808a;
    }
}
