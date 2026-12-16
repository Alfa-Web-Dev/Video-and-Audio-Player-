package com.facebook.ads.redexgen.X;

import com.inmobi.media.core.config.models.AdConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1658dw extends Enum<EnumC1658dw> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ EnumC1658dw[] A02 = null;
    public static final EnumC1658dw A03 = null;
    public static final EnumC1658dw A04 = null;
    public static final EnumC1658dw A05 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 116);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{10, 30, 31, 4, 20, 24, 31, 10, 25, 31, 14, 15, 66, 67, 88, 83, 95, 88, 77, 94, 88, 73, 72, 18, 20, 2, 21, 24, 20, 19, 6, 21, 19, 2, 3};
    }

    static {
        A01 = new String[]{"R6Gc", "59ZdR54BMFZ", "CQWiLZkyiCWUWdorRdfIw97GhPOOS98i", "BC3y5cCKrepIK0qlDpbw0BqP7nBcepLZ", "OXU3YsaZe4ItXkbkvYvj", "Ao4LLEoMADU2MQee4UNunNgVrvpOVWog", "vVvCOJZ9rs8xYbXCkjadvF9EtYZzeG74", "vg2vylG5dpm"};
        A01();
        A04 = new EnumC1658dw(A00(12, 11, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL), 0);
        A05 = new EnumC1658dw(A00(23, 12, 51), 1);
        A03 = new EnumC1658dw(A00(0, 12, 63), 2);
        A02 = A02();
    }

    public EnumC1658dw(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC1658dw[] A02() {
        EnumC1658dw[] r3 = new EnumC1658dw[3];
        EnumC1658dw r4 = A04;
        String[] r5 = A01;
        String r6 = r5[5];
        String r7 = r5[2];
        if (r6.charAt(4) != r7.charAt(4)) goto L5;
        String[] r8 = A01;
        r8[5] = "3PTKLz1eCfToAQiFzJsAamUNHdbiAulo";
        r8[2] = "XJhoLDkdhjVmtuxMZDMUmdpWx0W6G2bA";
        r3[0] = r4;
        r3[1] = A05;
        r3[2] = A03;
        return r3;
    L5:
        throw new RuntimeException();
    }

    public static EnumC1658dw valueOf(String r3) {
        return (EnumC1658dw) Enum.valueOf(EnumC1658dw.class, r3);
    }

    public static EnumC1658dw[] values() {
        return (EnumC1658dw[]) A02.clone();
    }
}
