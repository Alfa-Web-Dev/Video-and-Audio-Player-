package org.chromium.net.internal.com.google.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes7.dex */
final class zzcr extends zzct {
    zzcr(Unsafe r3) {
        super(r3);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzct
    public final double a(Object r3, long r4) {
        return Double.longBitsToDouble(this.f98480a.getLong(r3, r4));
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzct
    public final float b(Object r3, long r4) {
        return Float.intBitsToFloat(this.f98480a.getInt(r3, r4));
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzct
    public final void c(Object r3, long r4, boolean r5) {
        if (zzcu.f98486f == false) goto L6;
        zzcu.h(r3, r4, r5);
        return;
    L6:
        zzcu.i(r3, r4, r5);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzct
    public final void d(Object r7, long r8, double r10) {
        long r4 = Double.doubleToLongBits(r10);
        this.f98480a.putLong(r7, r8, r4);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzct
    public final void e(Object r3, long r4, float r5) {
        int r6 = Float.floatToIntBits(r5);
        this.f98480a.putInt(r3, r4, r6);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzct
    public final boolean f(Object r3, long r4) {
        if (zzcu.f98486f == false) goto L7;
        return zzcu.p(r3, r4);
    L7:
        return zzcu.q(r3, r4);
    }
}
