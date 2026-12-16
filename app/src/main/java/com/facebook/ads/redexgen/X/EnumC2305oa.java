package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final enum EnumC2305oa extends Enum<EnumC2305oa> {
    public static byte[] A00;
    public static final C2304oZ A01 = null;
    public static final /* synthetic */ InterfaceC05640p A02 = null;
    public static final /* synthetic */ EnumC2305oa[] A03 = null;
    public static final EnumC2305oa A04 = null;
    public static final EnumC2305oa A05 = null;
    public static final EnumC2305oa A06 = null;
    public static final EnumC2305oa A07 = null;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 13);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{41, 41, 62, 53, 57, 40, 22, 22, 1, 10, 2, 3, 112, 97, 105, 104};
    }

    public static final /* synthetic */ EnumC2305oa[] A03() {
        return new EnumC2305oa[]{A07, A06, A05, A04};
    }

    public static EnumC2305oa valueOf(String r3) {
        return (EnumC2305oa) Enum.valueOf(EnumC2305oa.class, r3);
    }

    public static EnumC2305oa[] values() {
        return (EnumC2305oa[]) A03.clone();
    }

    static {
        A02();
        A07 = new EnumC2305oa(A01(14, 2, 51), 0);
        A06 = new EnumC2305oa(A01(12, 2, 46), 1);
        A05 = new EnumC2305oa(A01(6, 6, 88), 2);
        A04 = new EnumC2305oa(A01(0, 6, 103), 3);
        A03 = A03();
        A02 = C1p.A01(A03);
        A01 = new C2304oZ(null);
    }

    public EnumC2305oa(String r3, int r4) {
        super(r3, r4);
    }

    @JvmStatic
    public static final EnumC2305oa A00(String r3) {
        return A01.A00(r3);
    }
}
