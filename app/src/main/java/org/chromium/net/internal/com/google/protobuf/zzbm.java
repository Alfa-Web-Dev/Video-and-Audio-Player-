package org.chromium.net.internal.com.google.protobuf;

/* JADX INFO: loaded from: classes7.dex */
public final class zzbm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzbl f98425a;

    private zzbm(zzda r3, Object r4, zzda r5, Object r6) {
        this.f98425a = new zzbl(r3, "", r5, r6);
    }

    static int b(zzbl r3, Object r4, Object r5) {
        zzda r6 = r3.f98421a;
        zzda r7 = r3.f98423c;
        return zzal.a(r6, 1, r4) + zzal.a(r7, 2, r5);
    }

    public static zzbm d(zzda r3, Object r4, zzda r5, Object r6) {
        return new zzbm(r3, "", r5, r6);
    }

    static void e(zzaa r3, zzbl r4, Object r5, Object r6) {
        zzal.h(r3, r4.f98421a, 1, r5);
        zzal.h(r3, r4.f98423c, 2, r6);
    }

    public final int a(int r3, Object r4, Object r5) {
        int r6 = Integer.numberOfLeadingZeros(r3 << 3) * 9;
        int r7 = b(this.f98425a, r4, r5);
        int r8 = (352 - r6) >>> 6;
        return r8 + (((352 - (Integer.numberOfLeadingZeros(r7) * 9)) >>> 6) + r7);
    }

    final zzbl c() {
        return this.f98425a;
    }
}
