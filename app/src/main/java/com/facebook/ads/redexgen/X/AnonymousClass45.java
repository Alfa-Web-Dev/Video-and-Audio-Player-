package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.45, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class AnonymousClass45 extends C8A implements Comparable<AnonymousClass45> {
    public long A00;

    public AnonymousClass45() {
    }

    public /* synthetic */ AnonymousClass45(C1516bd r3) {
        this();
    }

    private final int A00(AnonymousClass45 r8) {
        if (A05() != r8.A05()) goto L5;
        long r3 = this.A01 - r8.A01;
        if (r3 != 0) goto L15;
        long r4 = this.A00;
        long delta = r8.A00;
        r3 = r4 - delta;
        if (r3 != 0) goto L15;
        return 0;
    L15:
        if (r3 <= 0) goto L17;
        return 1;
    L17:
        return -1;
    L5:
        if (A05() == false) goto L7;
        return 1;
    L7:
        return -1;
    }

    public static /* synthetic */ long A01(AnonymousClass45 r3, long r4) {
        r3.A00 = r4;
        return r4;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(AnonymousClass45 r3) {
        return A00(r3);
    }
}
