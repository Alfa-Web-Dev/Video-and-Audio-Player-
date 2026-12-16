package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class o {

    @NotNull
    public static final n Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f80855b;

    static {
        Companion = new n();
    }

    public /* synthetic */ o(int r3, String r4, String r5) {
        if ((r3 & 1) != 0) goto L5;
        this.f80854a = null;
    L7:
        if ((r3 & 2) != 0) goto L10;
        this.f80855b = null;
        return;
    L10:
        this.f80855b = r5;
        return;
    L5:
        this.f80854a = r4;
        goto L7
    }

    public static final void a(o r3, CompositeEncoder r4, PluginGeneratedSerialDescriptor r5) {
        Intrinsics.h(r3, "self");
        Intrinsics.h(r4, "output");
        Intrinsics.h(r5, "serialDesc");
        if (r4.shouldEncodeElementDefault(r5, 0) == false) goto L6;
    L7:
        r4.encodeNullableSerializableElement(r5, 0, StringSerializer.f93097a, r3.f80854a);
    L9:
        if (r4.shouldEncodeElementDefault(r5, 1) == false) goto L12;
    L13:
        r4.encodeNullableSerializableElement(r5, 1, StringSerializer.f93097a, r3.f80855b);
        return;
    L12:
        if (r3.f80855b != null) goto L13;
        return;
    L6:
        if (r3.f80854a == null) goto L9;
        goto L7
    }

    public final String b() {
        return this.f80854a;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof o) == true) goto L8;
        return false;
    L8:
        o r6 = (o) r5;
        if (Intrinsics.c(this.f80854a, r6.f80854a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f80855b, r6.f80855b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        String r3 = this.f80854a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.f80855b;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 + r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("CacheableReplacement(url=");
        r3.append(this.f80854a);
        r3.append(", extension=");
        r3.append(this.f80855b);
        r3.append(')');
        return r3.toString();
    }

    public final String a() {
        return this.f80855b;
    }
}
