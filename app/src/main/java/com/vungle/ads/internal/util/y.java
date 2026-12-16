package com.vungle.ads.internal.util;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class y extends ObjectInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f81491a;

    public y(InputStream r3, List r4) {
        super(r3);
        this.f81491a = r4;
    }

    @Override // java.io.ObjectInputStream
    public final Class resolveClass(ObjectStreamClass r3) {
        Intrinsics.h(r3, CampaignEx.JSON_KEY_DESC);
        Class<?> r4 = super.resolveClass(r3);
        if (this.f81491a != null) goto L5;
    L17:
        Intrinsics.g(r4, "c");
        return r4;
    L5:
        if (Number.class.isAssignableFrom(r4) == true) goto L17;
        if (Intrinsics.c(String.class, r4) == true) goto L17;
        if (Intrinsics.c(Boolean.class, r4) == true) goto L17;
        if (r4.isArray() == true) goto L17;
        if (this.f81491a.contains(r4) == true) goto L17;
        StringBuilder r5 = com.iab.omid.library.vungle.internal.l.a("Deserialization is not allowed for ");
        r5.append(r3.getName());
        throw new IOException(r5.toString());
    }
}
