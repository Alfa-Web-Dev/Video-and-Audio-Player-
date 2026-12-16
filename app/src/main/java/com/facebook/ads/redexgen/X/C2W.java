package com.facebook.ads.redexgen.X;

import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2W, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C2W {
    public /* synthetic */ C2W(AbstractC05801h r3) {
        this();
    }

    public C2W() {
    }

    private final boolean A00(C05902k<?, ?> r3, boolean r4) {
        if (r3.A04 == true) goto L6;
        if (r4 == true) goto L6;
    L7:
        return true;
    L6:
        if (r3.A00 != EnumC05912l.A04) goto L7;
        return false;
    }

    public static final /* synthetic */ boolean A01(C2W r3, C05902k r4, boolean r5) {
        return r3.A00(r4, r5);
    }
}
