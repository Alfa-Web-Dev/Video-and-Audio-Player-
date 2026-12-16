package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C0908Fk extends IX {
    public static byte[] A01;
    public final /* synthetic */ C0906Fi A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 14);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{41, 47, 57, 46, 3, 62, 41, 58, 58, 57, 46, 57, 56, 3, 63, 48, 53, 63, 55, 3, 53, 61, 62, 3, 50, 61, 42, 53, 59, 61, 40, 53, 51, 50};
    }

    public C0908Fk(C0906Fi r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.IX
    public final void A0A(int r5, Bundle r6) {
        if (r5 != 1) goto L8;
        int r3 = C0906Fi.A01(this.A00);
        C0906Fi.A09(this.A00, r3 + 1);
        if (C0906Fi.A01(this.A00) <= 1) goto L9;
        C0906Fi.A0D(this.A00, A00(0, 34, 82));
        return;
    L9:
        return;
    }
}
