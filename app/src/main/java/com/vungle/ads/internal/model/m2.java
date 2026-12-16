package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class m2 {

    @NotNull
    public static final l2 Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f80843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f80844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f80845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f80846e;

    static {
        Companion = new l2();
    }

    public /* synthetic */ m2(int r3, String r4, String r5, String r6, String r7, String r8) {
        if ((r3 & 1) != 0) goto L5;
        this.f80842a = null;
    L7:
        if ((r3 & 2) != 0) goto L9;
        this.f80843b = null;
    L11:
        if ((r3 & 4) != 0) goto L13;
        this.f80844c = null;
    L15:
        if ((r3 & 8) != 0) goto L17;
        this.f80845d = null;
    L19:
        if ((r3 & 16) != 0) goto L22;
        this.f80846e = null;
        return;
    L22:
        this.f80846e = r8;
        return;
    L17:
        this.f80845d = r7;
        goto L19
    L13:
        this.f80844c = r6;
        goto L15
    L9:
        this.f80843b = r5;
        goto L11
    L5:
        this.f80842a = r4;
        goto L7
    }

    public static final void a(m2 r3, CompositeEncoder r4, PluginGeneratedSerialDescriptor r5) {
        Intrinsics.h(r3, "self");
        Intrinsics.h(r4, "output");
        Intrinsics.h(r5, "serialDesc");
        if (r4.shouldEncodeElementDefault(r5, 0) == false) goto L6;
    L7:
        r4.encodeNullableSerializableElement(r5, 0, StringSerializer.f93097a, r3.f80842a);
    L9:
        if (r4.shouldEncodeElementDefault(r5, 1) == false) goto L12;
    L13:
        r4.encodeNullableSerializableElement(r5, 1, StringSerializer.f93097a, r3.f80843b);
    L15:
        if (r4.shouldEncodeElementDefault(r5, 2) == false) goto L18;
    L19:
        r4.encodeNullableSerializableElement(r5, 2, StringSerializer.f93097a, r3.f80844c);
    L21:
        if (r4.shouldEncodeElementDefault(r5, 3) == false) goto L24;
    L25:
        r4.encodeNullableSerializableElement(r5, 3, StringSerializer.f93097a, r3.f80845d);
    L27:
        if (r4.shouldEncodeElementDefault(r5, 4) == false) goto L30;
    L31:
        r4.encodeNullableSerializableElement(r5, 4, StringSerializer.f93097a, r3.f80846e);
        return;
    L30:
        if (r3.f80846e != null) goto L31;
        return;
    L24:
        if (r3.f80845d == null) goto L27;
    L18:
        if (r3.f80844c == null) goto L21;
    L12:
        if (r3.f80843b == null) goto L15;
    L6:
        if (r3.f80842a == null) goto L9;
        goto L7
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof m2) == true) goto L8;
        return false;
    L8:
        m2 r6 = (m2) r5;
        if (Intrinsics.c(this.f80842a, r6.f80842a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f80843b, r6.f80843b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f80844c, r6.f80844c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f80845d, r6.f80845d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f80846e, r6.f80846e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public final int hashCode() {
        String r3 = this.f80842a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.f80843b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.f80844c;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        String r13 = this.f80845d;
        if (r13 != null) goto L17;
        int r14 = 0;
    L18:
        int r15 = (r12 + r14) * 31;
        String r16 = this.f80846e;
        if (r16 == null) goto L23;
        r4 = r16.hashCode();
    L23:
        return r15 + r4;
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
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("Endpoints(adsEndpoint=");
        r3.append(this.f80842a);
        r3.append(", riEndpoint=");
        r3.append(this.f80843b);
        r3.append(", errorLogsEndpoint=");
        r3.append(this.f80844c);
        r3.append(", metricsEndpoint=");
        r3.append(this.f80845d);
        r3.append(", csbEndpoint=");
        r3.append(this.f80846e);
        r3.append(')');
        return r3.toString();
    }
}
