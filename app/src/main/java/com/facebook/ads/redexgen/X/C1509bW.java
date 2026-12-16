package com.facebook.ads.redexgen.X;

import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1509bW {
    public float A00;
    public EnumC1640dd A01;
    public Map<String, String> A02;

    public C1509bW(EnumC1640dd r3) {
        this(r3, 0.0f);
    }

    public C1509bW(EnumC1640dd r3, float r4) {
        this(r3, r4, null);
    }

    public C1509bW(@Nullable EnumC1640dd r3, float r4, Map<String, String> windowParams) {
        this.A01 = r3;
        this.A00 = r4;
        if (windowParams == null) goto L6;
        this.A02 = windowParams;
        return;
    L6:
        this.A02 = new HashMap();
    }

    public final float A00() {
        return this.A00;
    }

    public final int A01() {
        return this.A01.A03();
    }

    public final EnumC1640dd A02() {
        return this.A01;
    }

    public final Map<String, String> A03() {
        return this.A02;
    }

    public final boolean A04() {
        if (this.A01 != EnumC1640dd.A0J) goto L6;
        return true;
    L6:
        return false;
    }
}
