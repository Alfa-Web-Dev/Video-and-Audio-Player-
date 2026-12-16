package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class l1 {

    @NotNull
    public static final k1 Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f80824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f80825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f80826d;

    static {
        Companion = new k1();
    }

    public /* synthetic */ l1(int r3, String r4, String r5, long r6, String r8) {
        if (15 == (r3 & 15)) goto L5;
        PluginExceptionsKt.a(r3, 15, j1.f80811a.getDescriptor());
    L5:
        this.f80823a = r4;
        this.f80824b = r5;
        this.f80825c = r6;
        this.f80826d = r8;
    }

    public static final void a(l1 r3, CompositeEncoder r4, PluginGeneratedSerialDescriptor r5) {
        Intrinsics.h(r3, "self");
        Intrinsics.h(r4, "output");
        Intrinsics.h(r5, "serialDesc");
        r4.encodeStringElement(r5, 0, r3.f80823a);
        r4.encodeStringElement(r5, 1, r3.f80824b);
        r4.encodeLongElement(r5, 2, r3.f80825c);
        r4.encodeStringElement(r5, 3, r3.f80826d);
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof l1) == true) goto L8;
        return false;
    L8:
        l1 r9 = (l1) r8;
        if (Intrinsics.c(this.f80823a, r9.f80823a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f80824b, r9.f80824b) == true) goto L15;
        return false;
    L15:
        if (this.f80825c == r9.f80825c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f80826d, r9.f80826d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f80823a.hashCode() * 31;
        int r4 = (this.f80824b.hashCode() + r3) * 31;
        int r5 = (Long.hashCode(this.f80825c) + r4) * 31;
        return this.f80826d.hashCode() + r5;
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("GDPR(consentStatus=");
        r3.append(this.f80823a);
        r3.append(", consentSource=");
        r3.append(this.f80824b);
        r3.append(", consentTimestamp=");
        r3.append(this.f80825c);
        r3.append(", consentMessageVersion=");
        r3.append(this.f80826d);
        r3.append(')');
        return r3.toString();
    }

    public l1(long r3, String r4, String r5, String r6) {
        Intrinsics.h(r4, "consentStatus");
        Intrinsics.h(r5, "consentSource");
        Intrinsics.h(r6, "consentMessageVersion");
        this.f80823a = r4;
        this.f80824b = r5;
        this.f80825c = r3;
        this.f80826d = r6;
    }
}
