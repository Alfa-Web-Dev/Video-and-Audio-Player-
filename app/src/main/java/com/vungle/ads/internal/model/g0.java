package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class g0 {

    @NotNull
    public static final f0 Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f80751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f80752b;

    static {
        Companion = new f0();
    }

    public /* synthetic */ g0(int r3, Boolean r4, String r5) {
        if ((r3 & 1) != 0) goto L5;
        this.f80751a = null;
    L7:
        if ((r3 & 2) != 0) goto L10;
        this.f80752b = null;
        return;
    L10:
        this.f80752b = r5;
        return;
    L5:
        this.f80751a = r4;
        goto L7
    }

    public static final void a(g0 r3, CompositeEncoder r4, PluginGeneratedSerialDescriptor r5) {
        Intrinsics.h(r3, "self");
        Intrinsics.h(r4, "output");
        Intrinsics.h(r5, "serialDesc");
        if (r4.shouldEncodeElementDefault(r5, 0) == false) goto L6;
    L7:
        r4.encodeNullableSerializableElement(r5, 0, BooleanSerializer.f92973a, r3.f80751a);
    L9:
        if (r4.shouldEncodeElementDefault(r5, 1) == false) goto L12;
    L13:
        r4.encodeNullableSerializableElement(r5, 1, StringSerializer.f93097a, r3.f80752b);
        return;
    L12:
        if (r3.f80752b != null) goto L13;
        return;
    L6:
        if (r3.f80751a == null) goto L9;
        goto L7
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof g0) == true) goto L8;
        return false;
    L8:
        g0 r6 = (g0) r5;
        if (Intrinsics.c(this.f80751a, r6.f80751a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f80752b, r6.f80752b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        Boolean r3 = this.f80751a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.f80752b;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 + r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("ViewAbilityInfo(isEnabled=");
        r3.append(this.f80751a);
        r3.append(", extraVast=");
        r3.append(this.f80752b);
        r3.append(')');
        return r3.toString();
    }
}
