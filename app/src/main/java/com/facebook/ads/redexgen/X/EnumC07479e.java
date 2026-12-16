package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9e, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract enum EnumC07479e extends Enum<EnumC07479e> implements InterfaceC1322Wg<Map.Entry<?, ?>, Object> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ EnumC07479e[] A02 = null;
    public static final EnumC07479e A03 = null;
    public static final EnumC07479e A04 = null;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 60);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{89, 87, 75, 101, 114, 127, 102, 118};
    }

    static {
        A01 = new String[]{"HCHuPleNCUflGAWX273asrnQ5WX0iPTX", "fRqlvXJfrEXlGsaft5JY2qkM5n7bMX5f", "SWm8DlBTUQtde5yIAMZ", "Jvxqs0ZFrLKEbkG1sUMFaup86V0jKIN1", "yqghIcMlZXIVb3Ps2vAiwo", "t", "PrHmF26nbmCzTjrXJSzVWWIepmxWdbXE", "JLfDGTGfhwqLGSsCWphT01WNRLd3gzY9"};
        A02();
        final String r3 = A01(0, 3, 46);
        final int r4 = 0;
        A03 = new C06304a(r3, r4);
        final String r5 = A01(3, 5, 15);
        final int r6 = 1;
        A04 = new C4Z(r5, r6);
        A02 = A03();
    }

    public EnumC07479e(String $enum$name, int $enum$ordinal) {
        super($enum$name, $enum$ordinal);
    }

    public /* synthetic */ EnumC07479e(String r3, int r4, C07499g r5) {
        this(r3, r4);
    }

    public static /* synthetic */ EnumC07479e[] A03() {
        return new EnumC07479e[]{A03, A04};
    }

    public static EnumC07479e valueOf(String name) {
        return (EnumC07479e) Enum.valueOf(EnumC07479e.class, name);
    }

    public static EnumC07479e[] values() {
        EnumC07479e[] r3 = (EnumC07479e[]) A02.clone();
        String[] r4 = A01;
        String r5 = r4[3];
        String r6 = r4[7];
        if (r5.charAt(21) == r6.charAt(21)) goto L7;
        A01[1] = "jQDhbXYW5JI90aTVr61rTuLW1mpJgxEr";
        return r3;
    L7:
        throw new RuntimeException();
    }
}
