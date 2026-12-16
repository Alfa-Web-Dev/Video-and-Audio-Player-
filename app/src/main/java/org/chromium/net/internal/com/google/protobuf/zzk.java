package org.chromium.net.internal.com.google.protobuf;

/* JADX INFO: loaded from: classes7.dex */
final class zzk extends zzn {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f98527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f98528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f98529e;

    zzk(byte[] r3, int r4, int r5) {
        super(null);
        zzp.s(r4, r4 + r5, r3.length);
        this.f98527c = r3;
        this.f98528d = r4;
        this.f98529e = r5;
    }

    static /* synthetic */ int y(zzk r3) {
        return r3.f98528d;
    }

    static /* synthetic */ byte[] z(zzk r3) {
        return r3.f98527c;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzp
    final byte d(int r3) {
        int r4 = this.f98528d;
        return this.f98527c[r4 + r3];
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzp
    protected final int f(int r3, int r4, int r5) {
        return zzay.b(r3, this.f98527c, this.f98528d, r5);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzp
    public final int g() {
        return this.f98529e;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzp
    public final zzp h(int r3, int r4) {
        int r5 = zzp.s(r3, r4, this.f98529e);
        if (r5 != 0) goto L7;
        return zzp.f98531b;
    L7:
        return new zzk(this.f98527c, this.f98528d + r3, r5);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzp
    public final zzu i() {
        throw null;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzp
    protected final void k(byte[] r3, int r4, int r5, int r6) {
        System.arraycopy(this.f98527c, this.f98528d, r3, 0, r6);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzp
    final void o(zzh r4) {
        ((zzx) r4).y(this.f98527c, this.f98528d, this.f98529e);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzp
    protected final boolean p(zzp r5) {
        boolean r3 = r5 instanceof zzo;
        if (r3 == false) goto L5;
    L9:
        int r4 = this.f98529e;
        if (r4 > r5.g()) goto L26;
        if (r4 > r5.g()) goto L24;
        if (r3 == false) goto L18;
        return zzp.w(this.f98527c, this.f98528d, zzo.y((zzo) r5), 0, r4);
    L18:
        if ((r5 instanceof zzk) == false) goto L21;
        zzk r6 = (zzk) r5;
        return zzp.w(this.f98527c, this.f98528d, r6.f98527c, r6.f98528d, r4);
    L21:
        zzp r7 = r5.h(0, r4);
        int r8 = this.f98528d;
        return r7.equals(h(r8, r4 + r8));
    L24:
        throw new IllegalArgumentException("Ran off end of other: 0, " + r4 + ", " + r5.g());
    L26:
        throw new IllegalArgumentException("Length too large: " + r4 + r4);
    L5:
        if ((r5 instanceof zzk) == true) goto L9;
        return r5.p(this);
    }
}
