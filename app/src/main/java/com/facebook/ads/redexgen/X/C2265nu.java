package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2265nu extends Exception {
    public final AdErrorType A00;
    public final String A01;

    public C2265nu(AdErrorType r3, String r4) {
        this(r3, r4, null);
    }

    public C2265nu(AdErrorType r3, String r4, Throwable r5) {
        super(r4, r5);
        this.A00 = r3;
        this.A01 = r4;
    }

    public final AdErrorType A00() {
        return this.A00;
    }

    public final String A01() {
        return this.A01;
    }
}
