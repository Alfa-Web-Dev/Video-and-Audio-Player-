package com.bytedance.adsdk.qam;

import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ BigDecimal a(BigDecimal r3) {
        if (r3.signum() != 0) goto L7;
        return new BigDecimal(BigInteger.ZERO, 0);
    L7:
        return r3.stripTrailingZeros();
    }
}
