package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1705eh extends Enum<EnumC1705eh> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC1705eh[] A01 = null;
    public static final EnumC1705eh A02 = null;
    public static final EnumC1705eh A03 = null;
    public static final EnumC1705eh A04 = null;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 43);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{37, 34, 63, 56, 45, 32, 32, 41, 40, 37, 36, 37, 46, 101, 100, 127, 116, 98, 101, 120, 127, 106, 103, 103, 110, 111};
    }

    static {
        A02();
        A03 = new EnumC1705eh(A01(9, 4, 64), 0);
        A02 = new EnumC1705eh(A01(0, 9, 71), 1);
        A04 = new EnumC1705eh(A01(13, 13, 0), 2);
        A01 = A03();
    }

    public EnumC1705eh(String r3, int r4) {
        super(r3, r4);
    }

    public static EnumC1705eh A00(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L5;
        return valueOf(r3.toUpperCase(Locale.US));
    L9:
        return A03;
    L5:
        return A03;
    }

    public static /* synthetic */ EnumC1705eh[] A03() {
        return new EnumC1705eh[]{A03, A02, A04};
    }

    public static EnumC1705eh valueOf(String r3) {
        return (EnumC1705eh) Enum.valueOf(EnumC1705eh.class, r3);
    }

    public static EnumC1705eh[] values() {
        return (EnumC1705eh[]) A01.clone();
    }
}
