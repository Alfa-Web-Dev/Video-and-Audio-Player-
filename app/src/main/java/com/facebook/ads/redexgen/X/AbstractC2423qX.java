package com.facebook.ads.redexgen.X;

import com.facebook.ads.VideoStartReason;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2423qX {
    public static EnumC1658dw A00(VideoStartReason r3) {
        switch(C2422qW.A00[r3.ordinal()]) {
            case 1: goto L11;
            case 2: goto L9;
            case 3: goto L7;
            default: goto L5;
        };
    L5:
        return EnumC1658dw.A04;
    L7:
        return EnumC1658dw.A05;
    L9:
        return EnumC1658dw.A04;
    L11:
        return EnumC1658dw.A03;
    }
}
