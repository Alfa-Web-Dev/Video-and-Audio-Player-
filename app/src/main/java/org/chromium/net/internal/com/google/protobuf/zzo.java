package org.chromium.net.internal.com.google.protobuf;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
final class zzo extends zzn {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f98530c;

    zzo(byte[] r3) {
        super(null);
        r3.getClass();
        this.f98530c = r3;
    }

    static /* synthetic */ byte[] y(zzo r3) {
        return r3.f98530c;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzp
    final byte d(int r3) {
        return this.f98530c[r3];
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzp
    protected final int f(int r3, int r4, int r5) {
        return zzay.b(r3, this.f98530c, 0, r5);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzp
    public final int g() {
        return this.f98530c.length;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzp
    public final zzp h(int r3, int r4) {
        byte[] r5 = this.f98530c;
        int r6 = zzp.s(0, r4, r5.length);
        if (r6 != 0) goto L7;
        return zzp.f98531b;
    L7:
        return new zzk(r5, 0, r6);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzp
    public final zzu i() {
        byte[] r3 = this.f98530c;
        return zzu.g(r3, 0, r3.length, true);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzp
    protected final void k(byte[] r3, int r4, int r5, int r6) {
        System.arraycopy(this.f98530c, 0, r3, 0, r6);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzp
    final void o(zzh r4) {
        byte[] r3 = this.f98530c;
        ((zzx) r4).y(r3, 0, r3.length);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzp
    protected final boolean p(zzp r6) {
        boolean r3 = r6 instanceof zzo;
        if (r3 == true) goto L5;
        boolean r4 = r6 instanceof zzk;
        if (r4 == false) goto L26;
        byte[] r5 = this.f98530c;
        int r7 = r6.g();
        int r8 = r5.length;
        if (r8 > r7) goto L24;
        if (r8 > r6.g()) goto L22;
        if (r3 == true) goto L15;
        if (r4 == false) goto L20;
        zzk r9 = (zzk) r6;
        return zzp.w(r5, 0, zzk.z(r9), zzk.y(r9), r8);
    L20:
        return r6.h(0, r8).equals(h(0, r8));
    L15:
        return zzp.w(r5, 0, ((zzo) r6).f98530c, 0, r8);
    L22:
        throw new IllegalArgumentException("Ran off end of other: 0, " + r8 + ", " + r6.g());
    L24:
        throw new IllegalArgumentException("Length too large: " + r8 + r8);
    L26:
        return r6.p(this);
    L5:
        return Arrays.equals(this.f98530c, ((zzo) r6).f98530c);
    }
}
