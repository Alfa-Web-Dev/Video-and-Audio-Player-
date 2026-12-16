package com.facebook.ads.redexgen.X;

import android.os.Parcel;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1434aJ {
    public final int A00;
    public final long A01;
    public final long A02;

    public C1434aJ(int r3, long r4, long r5) {
        this.A00 = r3;
        this.A02 = r4;
        this.A01 = r5;
    }

    public /* synthetic */ C1434aJ(int r3, long r4, long r5, C1433aI r6) {
        this(r3, r4, r5);
    }

    public static C1434aJ A00(Parcel r5) {
        return new C1434aJ(r5.readInt(), r5.readLong(), r5.readLong());
    }

    public final void A01(Parcel r3) {
        r3.writeInt(this.A00);
        r3.writeLong(this.A02);
        r3.writeLong(this.A01);
    }
}
