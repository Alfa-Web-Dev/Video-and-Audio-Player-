package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.84, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class AnonymousClass84 extends AbstractC1085Ml<EnumC1640dd> {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] ^ r6) ^ 53);
        String[] r9 = A01;
        String r10 = r9[6];
        String r11 = r9[4];
        if (r10.charAt(28) == r11.charAt(28)) goto L9;
        String[] r12 = A01;
        r12[6] = "RdAktgh8TRx4T7uGZoOvXD5Nm8OQ26SP";
        r12[4] = "NAulEfMGB5fp7nDMqJdUUmABB5JXpKUM";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A00 = new byte[]{17, 10, 19, 19};
    }

    static {
        A01 = new String[]{"jR7SgdIzlKHk76CXDj7yskV4BbEyGCpu", "dz14xHNKN2eKa", "osoaj0nOm4U0DksUsx9ydi6yveTqdDmo", "CW4NBbEoC8f", "oKML8tkCm175rZI2zBYjmvrxKy9flX2h", "0JuTJ32H1trbcwgA0tUu0T5MtnfghwR4", "xx3SSYxbJNPIpDYr1BHpXDm7lAtLM5T8", "wtTCE0DbZnhIRkOUKlXj85m9jjBjTzDL"};
        A01();
    }

    public AnonymousClass84(String r3) {
        super(r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1085Ml
    public final /* bridge */ /* synthetic */ C1648dl A04(EnumC1640dd r3) {
        return A05(r3);
    }

    public final C1648dl A05(EnumC1640dd r5) {
        if (r5 != null) goto L6;
        String r3 = A00(0, 4, 74);
    L5:
        return new C1648dl(this, r3);
    L6:
        r3 = A00(0, 0, 56) + r5.A03();
        goto L5
    }
}
