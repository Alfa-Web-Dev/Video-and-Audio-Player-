package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ym, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1376Ym extends Enum<EnumC1376Ym> {
    public static byte[] A01;
    public static String[] A02;
    public static final /* synthetic */ EnumC1376Ym[] A03 = null;
    public static final EnumC1376Ym A04 = null;
    public static final EnumC1376Ym A05 = null;
    public String A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 28);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{90, 91, 75, 87, 92, 85, 90, 83, 81, 71, 19, 17, 12, 21, 10, 7, 6, 86, 87, 21, 91, 80, 89, 86, 95, 93, 75, 62, 60, 33, 56, 39, 42, 43};
    }

    static {
        A02 = new String[]{"eivXn7WqkaVyJ2amCalRVsu1nM81zzOL", "IY1PhTJan2YjTy3m27KNizUeB7qtWqJm", "bXOqwPMBCrH3s0bMCsL", "ZrI87R5JnQfkseZsVS85jpDDhrZappEb", "OQXnNqOlJnUzzklcWSYX2hAjXl5kV5w8", "Z35xfMoNmr9cRx2xWokc9BX7TfFFuzqW", "OPmwzWKlqSIpSWAXYRalqZxxZOaDZn32", "DtHbWGOE2Bmy5zeMr4BSgc5m3XVIvhqE"};
        A01();
        A05 = new EnumC1376Ym(A00(10, 7, 95), 0, A00(27, 7, 82));
        A04 = new EnumC1376Ym(A00(0, 10, 8), 1, A00(17, 10, 36));
        A03 = A02();
    }

    public EnumC1376Ym(String r3, int r4, String r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static /* synthetic */ EnumC1376Ym[] A02() {
        return new EnumC1376Ym[]{A05, A04};
    }

    public final String A03() {
        return this.A00;
    }

    public static EnumC1376Ym valueOf(String r3) {
        return (EnumC1376Ym) Enum.valueOf(EnumC1376Ym.class, r3);
    }

    public static EnumC1376Ym[] values() {
        Object r3 = A03.clone();
        if (A02[0].charAt(13) == 'T') goto L7;
        A02[5] = "jZZ0FxASmyF6MQQ2nA29dubjFSBlMvOs";
        return (EnumC1376Ym[]) r3;
    L7:
        throw new RuntimeException();
    }
}
