package com.inmobi.media;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class I2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f46749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f46750c;

    public I2(int r3, int r4, String r5) {
        if ((r4 & 2) == 0) goto L5;
        r5 = null;
    L5:
        this.f46748a = r3;
        this.f46749b = r5;
        this.f46750c = null;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof I2) == true) goto L8;
        return false;
    L8:
        I2 r6 = (I2) r5;
        if (this.f46748a == r6.f46748a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f46749b, r6.f46749b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f46750c, r6.f46750c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r3 = Integer.hashCode(this.f46748a) * 31;
        String r4 = this.f46749b;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        Map r8 = this.f46750c;
        if (r8 == null) goto L11;
        r5 = r8.hashCode();
    L11:
        return r7 + r5;
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final String toString() {
        return "BusEvent(eventId=" + this.f46748a + ", eventMessage=" + this.f46749b + ", eventData=" + this.f46750c + ")";
    }

    public I2(int r3, String r4, Map r5) {
        this.f46748a = r3;
        this.f46749b = r4;
        this.f46750c = r5;
    }
}
