package com.facebook.ads.redexgen.X;

import android.content.Context;
import com.facebook.ads.AdSettings;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1024Jz implements InterfaceC2153m5 {
    public C1024Jz() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2153m5
    public final String A7j() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2153m5
    public final String A7y() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2153m5
    public final C2111lO A8N(C2097lA r3) {
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2153m5
    public final String A99() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2153m5
    public final String A9t() {
        if (AdSettings.getTestAdType() != AdSettings.TestAdType.DEFAULT) goto L5;
        return null;
    L5:
        return AdSettings.getTestAdType().getAdTypeString();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2153m5
    public final boolean ABI() {
        return AdSettings.isMixedAudience();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2153m5
    public final boolean ABO() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2153m5
    public final Boolean ABS() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2153m5
    public final boolean isTestMode(Context r3) {
        return AdSettings.isTestMode(r3);
    }
}
