package com.facebook.ads.redexgen.X;

import android.view.View;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.internal.api.NativeComponentTagApi;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2040kC implements NativeComponentTagApi {
    public C2040kC() {
    }

    @Override // com.facebook.ads.internal.api.NativeComponentTagApi
    public final void tagView(@Nullable View r3, @Nullable NativeAdBase.NativeComponentTag r4) {
        if (r3 == null) goto L6;
        if (r4 == null) goto L7;
        EnumC2394q3.A03(r3, r4);
        return;
    L7:
        return;
    }
}
