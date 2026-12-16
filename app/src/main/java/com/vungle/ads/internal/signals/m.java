package com.vungle.ads.internal.signals;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class m {

    @NotNull
    public static final l Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Long f81282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f81283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f81284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f81285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f81286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f81287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f81288g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f81289h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f81290i;

    static {
        Companion = new l();
    }

    public /* synthetic */ m(int r6, String r7, long r8, String r10, long r11, int r13) {
        if (2 == (r6 & 2)) goto L5;
        PluginExceptionsKt.a(r6, 2, k.f81280a.getDescriptor());
    L5:
        this.f81282a = 0L;
        this.f81283b = 0;
        if ((r6 & 1) != 0) goto L8;
        this.f81284c = null;
    L9:
        this.f81285d = r8;
        if ((r6 & 4) != 0) goto L12;
        this.f81286e = null;
    L14:
        if ((r6 & 8) != 0) goto L16;
        this.f81287f = 0;
    L18:
        if ((r6 & 16) != 0) goto L20;
        this.f81288g = 0;
    L21:
        this.f81289h = 0;
        this.f81290i = 0;
        this.f81285d = a(0L, 0);
        return;
    L20:
        this.f81288g = r13;
        goto L21
    L16:
        this.f81287f = r11;
        goto L18
    L12:
        this.f81286e = r10;
        goto L14
    L8:
        this.f81284c = r7;
        goto L9
    }

    public static final void a(m r5, CompositeEncoder r6, PluginGeneratedSerialDescriptor r7) {
        Intrinsics.h(r5, "self");
        Intrinsics.h(r6, "output");
        Intrinsics.h(r7, "serialDesc");
        if (r6.shouldEncodeElementDefault(r7, 0) == false) goto L6;
    L7:
        r6.encodeNullableSerializableElement(r7, 0, StringSerializer.f93097a, r5.f81284c);
    L8:
        r6.encodeLongElement(r7, 1, r5.f81285d);
        if (r6.shouldEncodeElementDefault(r7, 2) == false) goto L12;
    L13:
        r6.encodeNullableSerializableElement(r7, 2, StringSerializer.f93097a, r5.f81286e);
    L15:
        if (r6.shouldEncodeElementDefault(r7, 3) == false) goto L18;
    L19:
        r6.encodeLongElement(r7, 3, r5.f81287f);
    L21:
        if (r6.shouldEncodeElementDefault(r7, 4) == false) goto L24;
    L25:
        r6.encodeIntElement(r7, 4, r5.f81288g);
        return;
    L24:
        if (r5.f81288g != 0) goto L25;
        return;
    L18:
        if (r5.f81287f == 0) goto L21;
    L12:
        if (r5.f81286e == null) goto L15;
    L6:
        if (r5.f81284c == null) goto L8;
        goto L7
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof m) == true) goto L8;
        return false;
    L8:
        m r9 = (m) r8;
        if (Intrinsics.c(this.f81282a, r9.f81282a) == true) goto L12;
        return false;
    L12:
        if (this.f81283b == r9.f81283b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        Long r3 = this.f81282a;
        if (r3 != null) goto L5;
        int r4 = 0;
    L6:
        int r5 = Long.hashCode(this.f81283b);
        return r5 + (r4 * 31);
    L5:
        r4 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("SignaledAd(lastAdLoadTime=");
        r3.append(this.f81282a);
        r3.append(", loadAdTime=");
        r3.append(this.f81283b);
        r3.append(')');
        return r3.toString();
    }

    public final void a(String r3) {
        this.f81286e = r3;
    }

    public final void a(int r3) {
        this.f81288g = r3;
    }

    public final void a(long r3) {
        this.f81289h = r3;
    }

    public m(Long r3, long r4) {
        this.f81282a = r3;
        this.f81283b = r4;
        this.f81285d = a(r3, r4);
    }

    public static long a(Long r4, long r5) {
        if (r4 == null) goto L8;
        long r6 = r5 - r4.longValue();
        if (r6 >= 0) goto L7;
        return -1;
    L7:
        return r6;
    L8:
        return -1;
    }
}
