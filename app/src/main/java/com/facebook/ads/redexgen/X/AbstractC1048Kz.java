package com.facebook.ads.redexgen.X;

import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1048Kz implements InterfaceC1710en {
    public int A00;
    public long A01;
    public RewardData A02;

    public abstract int A0I();

    public abstract AbstractC1736fD A0J();

    public abstract boolean A0K();

    public AbstractC1048Kz() {
    }

    public final void A00(int r3) {
        this.A00 = r3;
    }

    public final void A01(long r3) {
        this.A01 = r3;
    }

    public final void A02(RewardData r3) {
        this.A02 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1710en
    public final AdPlacementType A9N() {
        return AdPlacementType.REWARDED_VIDEO;
    }
}
