package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2264nt {
    public final AdErrorType A00;
    public final String A01;

    public C2264nt(int r3, String r4) {
        this(AdErrorType.adErrorTypeFromCode(r3), r4);
    }

    public C2264nt(AdErrorType r3, String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        r4 = r3.getDefaultErrorMessage();
    L5:
        this.A00 = r3;
        this.A01 = r4;
    }

    public static C2264nt A00(AdErrorType r3) {
        return new C2264nt(r3, null);
    }

    public static C2264nt A01(AdErrorType r3, String r4) {
        return new C2264nt(r3, r4);
    }

    public static C2264nt A02(C2265nu r3) {
        return new C2264nt(r3.A00(), r3.A01());
    }

    public final AdErrorType A03() {
        return this.A00;
    }

    public final String A04() {
        return this.A01;
    }
}
