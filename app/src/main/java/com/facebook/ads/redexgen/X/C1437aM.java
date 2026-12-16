package com.facebook.ads.redexgen.X;

import android.os.Parcel;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1437aM {
    public final int A00;
    public final long A01;

    public C1437aM(int r3, long r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    public /* synthetic */ C1437aM(int r3, long r4, C1436aL r5) {
        this(r3, r4);
    }

    public static C1437aM A00(Parcel r4) {
        return new C1437aM(r4.readInt(), r4.readLong());
    }

    public static /* synthetic */ C1437aM A01(Parcel r3) {
        return A00(r3);
    }

    private void A02(Parcel r3) {
        r3.writeInt(this.A00);
        r3.writeLong(this.A01);
    }

    public static /* synthetic */ void A03(C1437aM r3, Parcel r4) {
        r3.A02(r4);
    }
}
