package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class p2 {

    @NotNull
    public static final o2 Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f80863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f80864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f80865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f80866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f80867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f80868f;

    static {
        Companion = new o2();
    }

    public /* synthetic */ p2(int r3, Boolean r4, String r5, String r6, String r7, String r8, String r9) {
        if ((r3 & 1) != 0) goto L5;
        this.f80863a = null;
    L7:
        if ((r3 & 2) != 0) goto L9;
        this.f80864b = null;
    L11:
        if ((r3 & 4) != 0) goto L13;
        this.f80865c = null;
    L15:
        if ((r3 & 8) != 0) goto L17;
        this.f80866d = null;
    L19:
        if ((r3 & 16) != 0) goto L21;
        this.f80867e = null;
    L23:
        if ((r3 & 32) != 0) goto L26;
        this.f80868f = null;
        return;
    L26:
        this.f80868f = r9;
        return;
    L21:
        this.f80867e = r8;
        goto L23
    L17:
        this.f80866d = r7;
        goto L19
    L13:
        this.f80865c = r6;
        goto L15
    L9:
        this.f80864b = r5;
        goto L11
    L5:
        this.f80863a = r4;
        goto L7
    }

    public static final void a(p2 r3, CompositeEncoder r4, PluginGeneratedSerialDescriptor r5) {
        Intrinsics.h(r3, "self");
        Intrinsics.h(r4, "output");
        Intrinsics.h(r5, "serialDesc");
        if (r4.shouldEncodeElementDefault(r5, 0) == false) goto L6;
    L7:
        r4.encodeNullableSerializableElement(r5, 0, BooleanSerializer.f92973a, r3.f80863a);
    L9:
        if (r4.shouldEncodeElementDefault(r5, 1) == false) goto L12;
    L13:
        r4.encodeNullableSerializableElement(r5, 1, StringSerializer.f93097a, r3.f80864b);
    L15:
        if (r4.shouldEncodeElementDefault(r5, 2) == false) goto L18;
    L19:
        r4.encodeNullableSerializableElement(r5, 2, StringSerializer.f93097a, r3.f80865c);
    L21:
        if (r4.shouldEncodeElementDefault(r5, 3) == false) goto L24;
    L25:
        r4.encodeNullableSerializableElement(r5, 3, StringSerializer.f93097a, r3.f80866d);
    L27:
        if (r4.shouldEncodeElementDefault(r5, 4) == false) goto L30;
    L31:
        r4.encodeNullableSerializableElement(r5, 4, StringSerializer.f93097a, r3.f80867e);
    L33:
        if (r4.shouldEncodeElementDefault(r5, 5) == false) goto L36;
    L37:
        r4.encodeNullableSerializableElement(r5, 5, StringSerializer.f93097a, r3.f80868f);
        return;
    L36:
        if (r3.f80868f != null) goto L37;
        return;
    L30:
        if (r3.f80867e == null) goto L33;
    L24:
        if (r3.f80866d == null) goto L27;
    L18:
        if (r3.f80865c == null) goto L21;
    L12:
        if (r3.f80864b == null) goto L15;
    L6:
        if (r3.f80863a == null) goto L9;
        goto L7
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof p2) == true) goto L8;
        return false;
    L8:
        p2 r6 = (p2) r5;
        if (Intrinsics.c(this.f80863a, r6.f80863a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f80864b, r6.f80864b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f80865c, r6.f80865c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f80866d, r6.f80866d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f80867e, r6.f80867e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f80868f, r6.f80868f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    public final int hashCode() {
        Boolean r3 = this.f80863a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.f80864b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.f80865c;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        String r13 = this.f80866d;
        if (r13 != null) goto L17;
        int r14 = 0;
    L18:
        int r15 = (r12 + r14) * 31;
        String r16 = this.f80867e;
        if (r16 != null) goto L21;
        int r17 = 0;
    L22:
        int r18 = (r15 + r17) * 31;
        String r19 = this.f80868f;
        if (r19 == null) goto L27;
        r4 = r19.hashCode();
    L27:
        return r18 + r4;
    L21:
        r17 = r16.hashCode();
        goto L22
    L17:
        r14 = r13.hashCode();
        goto L18
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("GDPRSettings(isCountryDataProtected=");
        r3.append(this.f80863a);
        r3.append(", consentTitle=");
        r3.append(this.f80864b);
        r3.append(", consentMessage=");
        r3.append(this.f80865c);
        r3.append(", consentMessageVersion=");
        r3.append(this.f80866d);
        r3.append(", buttonAccept=");
        r3.append(this.f80867e);
        r3.append(", buttonDeny=");
        r3.append(this.f80868f);
        r3.append(')');
        return r3.toString();
    }
}
