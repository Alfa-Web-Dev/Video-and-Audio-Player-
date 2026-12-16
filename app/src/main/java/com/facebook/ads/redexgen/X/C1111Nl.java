package com.facebook.ads.redexgen.X;

import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1111Nl extends AbstractC1378Yo {
    public C1111Nl(C1092Ms r18, long r19, long r21) {
        super(new QA(), new C1117Nr(r18, null), r19, 0, r19 + 1, 0, r21, 188, 1000);
    }

    public static int A00(byte[] r3, int r4) {
        return ((((r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r3[r4 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | (r3[r4 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    public static /* synthetic */ int A01(byte[] r3, int r4) {
        return A00(r3, r4);
    }
}
