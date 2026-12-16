package com.facebook.ads.redexgen.X;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2384pt extends Enum<EnumC2384pt> {
    public static byte[] A01;
    public static String[] A02;
    public static final /* synthetic */ EnumC2384pt[] A03 = null;
    public static final EnumC2384pt A04 = null;
    public static final EnumC2384pt A05 = null;
    public static final EnumC2384pt A06 = null;
    public final int A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 85);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        if (A02[2].length() == 27) goto L7;
        String[] r3 = A02;
        r3[1] = CmcdData.OBJECT_TYPE_INIT_SEGMENT;
        r3[0] = "v";
        A01 = new byte[]{117, 104, 104, 115, 98, 99, 122, 97, 100, 97, 96, 120, 97, 68, 95, 67, 94, 94, 69, 84, 85};
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A02 = new String[]{"D", "C", "8vWlkexf09f1piT", "bgKjpA4PjvHZdywoorD", "7PPvca8DkKgRdh14PD5p9M98ffpM", "UMv18", "Efwwh", "kVnW00famwT2UvCG2iLw1Nw0GuoWmmQs"};
        A01();
        A05 = new EnumC2384pt(A00(6, 7, 122), 0, 0);
        A06 = new EnumC2384pt(A00(13, 8, 68), 1, 1);
        A04 = new EnumC2384pt(A00(0, 6, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE), 2, 2);
        A03 = A02();
    }

    public EnumC2384pt(String r3, int r4, int r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static /* synthetic */ EnumC2384pt[] A02() {
        return new EnumC2384pt[]{A05, A06, A04};
    }

    public static EnumC2384pt valueOf(String r3) {
        return (EnumC2384pt) Enum.valueOf(EnumC2384pt.class, r3);
    }

    public static EnumC2384pt[] values() {
        return (EnumC2384pt[]) A03.clone();
    }
}
