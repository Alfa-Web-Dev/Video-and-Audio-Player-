package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2624tm extends Enum<EnumC2624tm> {
    public static byte[] A01;
    public static String[] A02;
    public static final /* synthetic */ EnumC2624tm[] A03 = null;
    public static final EnumC2624tm A04 = null;
    public static final EnumC2624tm A05 = null;
    public static final EnumC2624tm A06 = null;
    public int A00;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 67);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A01 = new byte[]{46, 35, 44, 38, 49, 33, 35, 50, 39, 77, 82, 79, 73, 79, 92, 84, 73, 102, 125, 96, 99, 118, 112, 122, 117, 122, 118, 119};
    }

    static {
        A02 = new String[]{"rZGvvZMI6I", "wpdicw5jfWUP9Cs9nncu65zzvPXSjTXh", "qXEMgnv7Ct425l7In8PWxhOPFYVbEYpB", "dTodKdBY68fO6HNBSU3LN7qZJ4nOCEpk", "Hkjhu", "mY7TKQYFYXm3BBS2pDypGTbdY20sKsEk", "u0FGaDIimXxXG0l3UqPLAtx16Sc8Y059", "GEphX9PDUn8ir5euMIdeMTZrm9gVIFzw"};
        A02();
        A06 = new EnumC2624tm(A01(17, 11, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE), 0, 0);
        A05 = new EnumC2624tm(A01(9, 8, 94), 1, 1);
        A04 = new EnumC2624tm(A01(0, 9, 33), 2, 2);
        A03 = A03();
    }

    public EnumC2624tm(String r3, int r4, int r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static EnumC2624tm A00(int r5) {
        EnumC2624tm[] r4 = values();
        int r3 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L9;
        EnumC2624tm r7 = r4[r6];
        if (r7.A00 == r5) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L9:
        return A05;
    }

    public static /* synthetic */ EnumC2624tm[] A03() {
        return new EnumC2624tm[]{A06, A05, A04};
    }

    public final int A04() {
        return this.A00;
    }

    public static EnumC2624tm valueOf(String r3) {
        return (EnumC2624tm) Enum.valueOf(EnumC2624tm.class, r3);
    }

    public static EnumC2624tm[] values() {
        Object r3 = A03.clone();
        if (A02[4].length() == 18) goto L7;
        A02[4] = "9YF3oPenjmVnddjujEMQmJq4m";
        return (EnumC2624tm[]) r3;
    L7:
        throw new RuntimeException();
    }
}
