package com.facebook.ads.redexgen.X;

import android.content.Context;
import com.facebook.ads.internal.api.BidderTokenProviderApi;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2009jh implements BidderTokenProviderApi {
    public final C2079kq A00;

    public C2009jh() {
        this.A00 = new C2079kq();
    }

    public final C2079kq A00() {
        return this.A00;
    }

    @Override // com.facebook.ads.internal.api.BidderTokenProviderApi
    public final String getBidderToken(Context r3) {
        return this.A00.A06(C2015jn.A09(r3));
    }
}
