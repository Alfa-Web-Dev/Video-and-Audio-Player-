package com.vungle.ads.internal.model;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class n3 {

    @NotNull
    public static final m3 Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f80852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f80853c;

    static {
        Companion = new m3();
    }

    public /* synthetic */ n3(int r3, String r4, boolean r5, String r6) {
        if (1 == (r3 & 1)) goto L5;
        PluginExceptionsKt.a(r3, 1, l3.f80827a.getDescriptor());
    L5:
        this.f80851a = r4;
        if ((r3 & 2) != 0) goto L8;
        this.f80852b = false;
    L10:
        if ((r3 & 4) != 0) goto L13;
        this.f80853c = null;
        return;
    L13:
        this.f80853c = r6;
        return;
    L8:
        this.f80852b = r5;
        goto L10
    }

    public static final void a(n3 r3, CompositeEncoder r4, PluginGeneratedSerialDescriptor r5) {
        Intrinsics.h(r3, "self");
        Intrinsics.h(r4, "output");
        Intrinsics.h(r5, "serialDesc");
        r4.encodeStringElement(r5, 0, r3.f80851a);
        if (r4.shouldEncodeElementDefault(r5, 1) == false) goto L6;
    L7:
        r4.encodeBooleanElement(r5, 1, r3.f80852b);
    L9:
        if (r4.shouldEncodeElementDefault(r5, 2) == false) goto L12;
    L13:
        r4.encodeNullableSerializableElement(r5, 2, StringSerializer.f93097a, r3.f80853c);
        return;
    L12:
        if (r3.f80853c != null) goto L13;
        return;
    L6:
        if (r3.f80852b == false) goto L9;
        goto L7
    }

    public final String b() {
        return this.f80851a;
    }

    public final String c() {
        return this.f80853c;
    }

    public final boolean d() {
        return Intrinsics.c(this.f80853c, "appopen");
    }

    public final boolean e() {
        return Intrinsics.c(this.f80853c, "banner");
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof n3) == true) goto L8;
        return false;
    L8:
        n3 r6 = (n3) r5;
        if (Intrinsics.c(this.f80851a, r6.f80851a) == true) goto L12;
        return false;
    L12:
        if (this.f80852b == r6.f80852b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f80853c, r6.f80853c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final boolean f() {
        return Intrinsics.c(this.f80853c, "in_line");
    }

    public final boolean g() {
        return Intrinsics.c(this.f80853c, "interstitial");
    }

    public final boolean h() {
        return Intrinsics.c(this.f80853c, "mrec");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public final int hashCode() {
        int r3 = this.f80851a.hashCode() * 31;
        boolean r4 = this.f80852b;
        ?? r5 = r4;
        if (r4 == false) goto L5;
        r5 = 1;
    L5:
        int r6 = (r3 + r5) * 31;
        String r7 = this.f80853c;
        if (r7 != null) goto L8;
        int r8 = 0;
    L10:
        return r6 + r8;
    L8:
        r8 = r7.hashCode();
        goto L10
    }

    public final boolean i() {
        return Intrinsics.c(this.f80853c, AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE);
    }

    public final boolean j() {
        return Intrinsics.c(this.f80853c, "rewarded");
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("Placement(referenceId=");
        r3.append(this.f80851a);
        r3.append(", headerBidding=");
        r3.append(this.f80852b);
        r3.append(", type=");
        r3.append(this.f80853c);
        r3.append(')');
        return r3.toString();
    }

    public n3(String r3, String r4, boolean r5) {
        Intrinsics.h(r3, "referenceId");
        this.f80851a = r3;
        this.f80852b = r5;
        this.f80853c = r4;
    }

    public final boolean a() {
        return this.f80852b;
    }

    public /* synthetic */ n3(String r3) {
        this(r3, null, false);
    }
}
