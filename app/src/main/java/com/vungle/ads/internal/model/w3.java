package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class w3 {

    @NotNull
    public static final v3 Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f80937b;

    static {
        Companion = new v3();
    }

    public /* synthetic */ w3(int r3, String r4, String r5) {
        if (1 == (r3 & 1)) goto L5;
        PluginExceptionsKt.a(r3, 1, u3.f80923a.getDescriptor());
    L5:
        this.f80936a = r4;
        if ((r3 & 2) != 0) goto L9;
        this.f80937b = "";
        return;
    L9:
        this.f80937b = r5;
    }

    public static final void a(w3 r3, CompositeEncoder r4, PluginGeneratedSerialDescriptor r5) {
        Intrinsics.h(r3, "self");
        Intrinsics.h(r4, "output");
        Intrinsics.h(r5, "serialDesc");
        r4.encodeStringElement(r5, 0, r3.f80936a);
        if (r4.shouldEncodeElementDefault(r5, 1) == false) goto L6;
    L7:
        r4.encodeStringElement(r5, 1, r3.f80937b);
        return;
    L6:
        if (Intrinsics.c(r3.f80937b, "") == false) goto L7;
    }

    public final boolean equals(Object r4) {
        if (r4 != null) goto L5;
    L13:
        return false;
    L5:
        if (Intrinsics.c(w3.class, r4.getClass()) == false) goto L13;
        w3 r5 = (w3) r4;
        if (Intrinsics.c(this.f80936a, r5.f80936a) == false) goto L13;
        if (Intrinsics.c(this.f80937b, r5.f80937b) == false) goto L13;
        return true;
    }

    public final int hashCode() {
        int r3 = this.f80936a.hashCode() * 31;
        return this.f80937b.hashCode() + r3;
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("UnclosedAd(eventId=");
        r3.append(this.f80936a);
        r3.append(", sessionId=");
        r3.append(this.f80937b);
        r3.append(')');
        return r3.toString();
    }

    public w3(String r3, String r4) {
        Intrinsics.h(r3, "eventId");
        Intrinsics.h(r4, "sessionId");
        this.f80936a = r3;
        this.f80937b = r4;
    }

    public final void a(String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f80937b = r3;
    }

    public /* synthetic */ w3(String r3) {
        this(r3, "");
    }
}
