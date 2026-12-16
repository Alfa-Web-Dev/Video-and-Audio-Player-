package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final enum EnumC1340Wz extends Enum<EnumC1340Wz> {
    public static byte[] A00;
    public static final /* synthetic */ InterfaceC05640p A01 = null;
    public static final /* synthetic */ EnumC1340Wz[] A02 = null;
    public static final EnumC1340Wz A03 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_WINSOCK_UNEXPECTED_WRITTEN_BYTES);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-19, -14, -19, -8, -19, -27, -16, 3, -10, -23, -14, -24, -23, -10, -23, -10, 3, -12, -13, -9, -19, -8, -19, -13, -14, 3, -13, -22, -22, -9, -23, -8, 3, -7, -9};
    }

    public static final /* synthetic */ EnumC1340Wz[] A02() {
        return new EnumC1340Wz[]{A03};
    }

    public static EnumC1340Wz valueOf(String r3) {
        return (EnumC1340Wz) Enum.valueOf(EnumC1340Wz.class, r3);
    }

    public static EnumC1340Wz[] values() {
        return (EnumC1340Wz[]) A02.clone();
    }

    static {
        A01();
        A03 = new EnumC1340Wz(A00(0, 35, 40), 0);
        A02 = A02();
        A01 = C1p.A01(A02);
    }

    public EnumC1340Wz(String r3, int r4) {
        super(r3, r4);
    }
}
