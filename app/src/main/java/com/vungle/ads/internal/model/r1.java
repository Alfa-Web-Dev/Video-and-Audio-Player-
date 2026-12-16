package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class r1 {

    @NotNull
    public static final q1 Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f80881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f80882c;

    static {
        Companion = new q1();
    }

    public /* synthetic */ r1(int r3, String r4, String r5, Long r6) {
        if ((r3 & 1) != 0) goto L5;
        this.f80880a = null;
    L7:
        if ((r3 & 2) != 0) goto L9;
        this.f80881b = null;
    L11:
        if ((r3 & 4) != 0) goto L14;
        this.f80882c = null;
        return;
    L14:
        this.f80882c = r6;
        return;
    L9:
        this.f80881b = r5;
        goto L11
    L5:
        this.f80880a = r4;
        goto L7
    }

    public static final void a(r1 r3, CompositeEncoder r4, PluginGeneratedSerialDescriptor r5) {
        Intrinsics.h(r3, "self");
        Intrinsics.h(r4, "output");
        Intrinsics.h(r5, "serialDesc");
        if (r4.shouldEncodeElementDefault(r5, 0) == false) goto L6;
    L7:
        r4.encodeNullableSerializableElement(r5, 0, StringSerializer.f93097a, r3.f80880a);
    L9:
        if (r4.shouldEncodeElementDefault(r5, 1) == false) goto L12;
    L13:
        r4.encodeNullableSerializableElement(r5, 1, StringSerializer.f93097a, r3.f80881b);
    L15:
        if (r4.shouldEncodeElementDefault(r5, 2) == false) goto L18;
    L19:
        r4.encodeNullableSerializableElement(r5, 2, LongSerializer.f93042a, r3.f80882c);
        return;
    L18:
        if (r3.f80882c != null) goto L19;
        return;
    L12:
        if (r3.f80881b == null) goto L15;
    L6:
        if (r3.f80880a == null) goto L9;
        goto L7
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof r1) == true) goto L8;
        return false;
    L8:
        r1 r6 = (r1) r5;
        if (Intrinsics.c(this.f80880a, r6.f80880a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f80881b, r6.f80881b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f80882c, r6.f80882c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        String r3 = this.f80880a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.f80881b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        Long r10 = this.f80882c;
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
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("RequestExt(configExtension=");
        r3.append(this.f80880a);
        r3.append(", signals=");
        r3.append(this.f80881b);
        r3.append(", configLastValidatedTimestamp=");
        r3.append(this.f80882c);
        r3.append(')');
        return r3.toString();
    }

    public r1(String r3, String r4, Long r5) {
        this.f80880a = r3;
        this.f80881b = r4;
        this.f80882c = r5;
    }
}
