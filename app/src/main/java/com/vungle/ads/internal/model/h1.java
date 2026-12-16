package com.vungle.ads.internal.model;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class h1 {

    @NotNull
    public static final g1 Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f80766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f80767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f80768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f80769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f80770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f80771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f80772g;

    static {
        Companion = new g1();
    }

    public h1(double r3, int r4, boolean r5, String r6, String r7, String r8, String r9) {
        Intrinsics.h(r6, "parentAuctionId");
        Intrinsics.h(r7, "creativeId");
        Intrinsics.h(r8, HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID);
        this.f80766a = r3;
        this.f80767b = r4;
        this.f80768c = r5;
        this.f80769d = r6;
        this.f80770e = r7;
        this.f80771f = r8;
        this.f80772g = r9;
    }

    public static final void a(h1 r3, CompositeEncoder r4, PluginGeneratedSerialDescriptor r5) {
        Intrinsics.h(r3, "self");
        Intrinsics.h(r4, "output");
        Intrinsics.h(r5, "serialDesc");
        r4.encodeDoubleElement(r5, 0, r3.f80766a);
        r4.encodeIntElement(r5, 1, r3.f80767b);
        r4.encodeBooleanElement(r5, 2, r3.f80768c);
        r4.encodeStringElement(r5, 3, r3.f80769d);
        r4.encodeStringElement(r5, 4, r3.f80770e);
        r4.encodeStringElement(r5, 5, r3.f80771f);
        if (r4.shouldEncodeElementDefault(r5, 6) == false) goto L6;
    L7:
        r4.encodeNullableSerializableElement(r5, 6, StringSerializer.f93097a, r3.f80772g);
        return;
    L6:
        if (r3.f80772g != null) goto L7;
    }

    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof h1) == true) goto L8;
        return false;
    L8:
        h1 r7 = (h1) r6;
        if (Intrinsics.c(Double.valueOf(this.f80766a), Double.valueOf(r7.f80766a)) == true) goto L12;
        return false;
    L12:
        if (this.f80767b == r7.f80767b) goto L15;
        return false;
    L15:
        if (this.f80768c == r7.f80768c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f80769d, r7.f80769d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f80770e, r7.f80770e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f80771f, r7.f80771f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f80772g, r7.f80772g) == true) goto L29;
        return false;
    L29:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public final int hashCode() {
        int r3 = Double.hashCode(this.f80766a) * 31;
        int r4 = (Integer.hashCode(this.f80767b) + r3) * 31;
        boolean r5 = this.f80768c;
        ?? r6 = r5;
        if (r5 == false) goto L5;
        r6 = 1;
    L5:
        int r7 = (r4 + r6) * 31;
        int r8 = (this.f80769d.hashCode() + r7) * 31;
        int r9 = (this.f80770e.hashCode() + r8) * 31;
        int r10 = (this.f80771f.hashCode() + r9) * 31;
        String r11 = this.f80772g;
        if (r11 != null) goto L8;
        int r12 = 0;
    L10:
        return r10 + r12;
    L8:
        r12 = r11.hashCode();
        goto L10
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("CSBParam(bidfloor=");
        r3.append(this.f80766a);
        r3.append(", phase=");
        r3.append(this.f80767b);
        r3.append(", isVXWinner=");
        r3.append(this.f80768c);
        r3.append(", parentAuctionId=");
        r3.append(this.f80769d);
        r3.append(", creativeId=");
        r3.append(this.f80770e);
        r3.append(", adUnitId=");
        r3.append(this.f80771f);
        r3.append(", ext=");
        r3.append(this.f80772g);
        r3.append(')');
        return r3.toString();
    }

    public /* synthetic */ h1(int r3, double r4, int r6, boolean r7, String r8, String r9, String r10, String r11) {
        if (63 == (r3 & 63)) goto L5;
        PluginExceptionsKt.a(r3, 63, f1.f80722a.getDescriptor());
    L5:
        this.f80766a = r4;
        this.f80767b = r6;
        this.f80768c = r7;
        this.f80769d = r8;
        this.f80770e = r9;
        this.f80771f = r10;
        if ((r3 & 64) != 0) goto L9;
        this.f80772g = null;
        return;
    L9:
        this.f80772g = r11;
    }
}
