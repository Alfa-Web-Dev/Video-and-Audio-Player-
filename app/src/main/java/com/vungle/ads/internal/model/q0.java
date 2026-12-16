package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class q0 {

    @NotNull
    public static final p0 Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f80872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f80873c;

    static {
        Companion = new p0();
    }

    public /* synthetic */ q0(int r3, String r4, String r5, String r6) {
        if (7 == (r3 & 7)) goto L5;
        PluginExceptionsKt.a(r3, 7, o0.f80856a.getDescriptor());
    L5:
        this.f80871a = r4;
        this.f80872b = r5;
        this.f80873c = r6;
    }

    public static final void a(q0 r3, CompositeEncoder r4, PluginGeneratedSerialDescriptor r5) {
        Intrinsics.h(r3, "self");
        Intrinsics.h(r4, "output");
        Intrinsics.h(r5, "serialDesc");
        r4.encodeStringElement(r5, 0, r3.f80871a);
        r4.encodeStringElement(r5, 1, r3.f80872b);
        r4.encodeStringElement(r5, 2, r3.f80873c);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof q0) == true) goto L8;
        return false;
    L8:
        q0 r6 = (q0) r5;
        if (Intrinsics.c(this.f80871a, r6.f80871a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f80872b, r6.f80872b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f80873c, r6.f80873c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f80871a.hashCode() * 31;
        int r4 = (this.f80872b.hashCode() + r3) * 31;
        return this.f80873c.hashCode() + r4;
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("AppNode(bundle=");
        r3.append(this.f80871a);
        r3.append(", ver=");
        r3.append(this.f80872b);
        r3.append(", appId=");
        r3.append(this.f80873c);
        r3.append(')');
        return r3.toString();
    }

    public q0(String r3, String r4, String r5) {
        Intrinsics.h(r3, "bundle");
        Intrinsics.h(r4, "ver");
        Intrinsics.h(r5, "appId");
        this.f80871a = r3;
        this.f80872b = r4;
        this.f80873c = r5;
    }
}
