package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e1 {

    @NotNull
    public static final d1 Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f80719a;

    static {
        Companion = new d1();
    }

    public /* synthetic */ e1(int r3, Boolean r4) {
        if (1 == (r3 & 1)) goto L5;
        PluginExceptionsKt.a(r3, 1, c1.f80706a.getDescriptor());
    L5:
        this.f80719a = r4;
    }

    public static final void a(e1 r3, CompositeEncoder r4, PluginGeneratedSerialDescriptor r5) {
        Intrinsics.h(r3, "self");
        Intrinsics.h(r4, "output");
        Intrinsics.h(r5, "serialDesc");
        r4.encodeNullableSerializableElement(r5, 0, BooleanSerializer.f92973a, r3.f80719a);
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof e1) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f80719a, ((e1) r4).f80719a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        Boolean r3 = this.f80719a;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.hashCode();
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("COPPA(isCoppa=");
        r3.append(this.f80719a);
        r3.append(')');
        return r3.toString();
    }

    public e1(Boolean r3) {
        this.f80719a = r3;
    }
}
