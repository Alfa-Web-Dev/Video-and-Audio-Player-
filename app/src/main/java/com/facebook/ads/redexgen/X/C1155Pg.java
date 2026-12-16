package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1155Pg extends AbstractC1396Zg {
    public static byte[] A03;
    public static String[] A04;
    public long A00;
    public long[] A01;
    public long[] A02;

    public static String A04(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 75);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0A() {
        A03 = new byte[]{28, 13, 10, 25, 12, 17, 23, 22, 65, 78, 75, 66, 87, 72, 84, 78, 83, 78, 72, 73, 84, 117, 123, 103, 120, 108, 127, 115, 123, 109, 79, 78, 109, 69, 84, 65, 100, 65, 84, 65, 67, 94, 90, 82, 68};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.AbstractC1396Zg
    public final boolean A0C(C1084Mk r12, long r13) {
        if (A00(r12) == 2) goto L5;
        return false;
    L5:
        String r4 = A05(r12);
        if (A04(30, 10, 107).equals(r4) == true) goto L8;
        return false;
    L8:
        int r5 = r12.A07();
        String[] r3 = A04;
        String r6 = r3[0];
        String r7 = r3[1];
        if (r6.charAt(11) != r7.charAt(11)) goto L11;
        String[] r8 = A04;
        r8[2] = "1FAGaxqGi6h67RcariZQWfnJHcGhdGYL";
        r8[4] = "vjnVM9RdtFi4gs5r0XGM4GzGr7DQsZD8";
        if (r5 != 0) goto L16;
        return false;
    L16:
        if (A00(r12) == 8) goto L18;
        return false;
    L18:
        HashMap<String, Object> r9 = A08(r12);
        Object r10 = r9.get(A04(0, 8, 51));
        if ((r10 instanceof Double) == false) goto L23;
        double r11 = ((Double) r10).doubleValue();
        if (r11 <= 0.0d) goto L23;
        this.A00 = (long) (r11 * 1000000.0d);
    L23:
        Object r14 = r9.get(A04(21, 9, 85));
        if ((r14 instanceof Map) == false) goto L42;
        Map r15 = (Map) r14;
        Object r16 = r15.get(A04(8, 13, 108));
        Object r17 = r15.get(A04(40, 5, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE));
        if ((r16 instanceof List) == true) goto L28;
        return false;
    L28:
        if ((r17 instanceof List) == false) goto L44;
        List r18 = (List) r16;
        List r19 = (List) r17;
        int r20 = r19.size();
        this.A02 = new long[r20];
        this.A01 = new long[r20];
        int r21 = 0;
    L30:
        if (r21 >= r20) goto L45;
        Object r110 = r18.get(r21);
        Object r22 = r19.get(r21);
        if ((r22 instanceof Double) == false) goto L36;
        if ((r110 instanceof Double) == false) goto L36;
        this.A02[r21] = (long) (((Double) r22).doubleValue() * 1000000.0d);
        this.A01[r21] = ((Double) r110).longValue();
        r21 = r21 + 1;
    L36:
        this.A02 = new long[0];
        this.A01 = new long[0];
        return false;
    L45:
        return false;
    L44:
        return false;
    L42:
        return false;
    L11:
        throw new RuntimeException();
    }

    static {
        A04 = new String[]{"jiUQo6CKmGGn0bNQq2FDO6241A5SoBaj", "NjcrC4BHBlinI8dn9f8F1PayjJ16z1TY", "gszEQEOFdga7cgdSopt7I1tHcrY2V1VV", "ZchU3", "vHwyJxBJm61GSSTnfDo2XQkKjkB8xeAS", "4pl1YbBfuLwBv1qwuqFo1Vv1gtIn", "fxX", "k5pHGx8UQL"};
        A0A();
    }

    public C1155Pg() {
        super(new Q4());
        this.A00 = -9223372036854775807L;
        this.A02 = new long[0];
        this.A01 = new long[0];
    }

    public static int A00(C1084Mk r3) {
        return r3.A0I();
    }

    public static Boolean A01(C1084Mk r3) {
        boolean r4 = true;
        if (r3.A0I() == 1) goto L5;
        r4 = false;
    L5:
        return Boolean.valueOf(r4);
    }

    public static Double A02(C1084Mk r3) {
        return Double.valueOf(Double.longBitsToDouble(r3.A0P()));
    }

    public static Object A03(C1084Mk r3, int r4) {
        switch(r4) {
            case 0: goto L22;
            case 1: goto L20;
            case 2: goto L18;
            case 3: goto L16;
            case 4: goto L3;
            case 5: goto L3;
            case 6: goto L3;
            case 7: goto L3;
            case 8: goto L14;
            case 9: goto L3;
            case 10: goto L12;
            case 11: goto L10;
            default: goto L3;
        };
    L3:
        String[] r5 = A04;
        String r6 = r5[2];
        String r7 = r5[4];
        if (r6.charAt(15) == r7.charAt(15)) goto L8;
        String[] r8 = A04;
        r8[0] = "2bco4nq6inhnwAsO1K5luPRnDcRGJheZ";
        r8[1] = "EujQlUlWz3enU6jBMlNNXpk1KLfv0DB1";
        return null;
    L8:
        throw new RuntimeException();
    L10:
        return A07(r3);
    L12:
        return A06(r3);
    L14:
        return A08(r3);
    L16:
        return A09(r3);
    L18:
        return A05(r3);
    L20:
        return A01(r3);
    L22:
        return A02(r3);
    }

    public static String A05(C1084Mk r4) {
        int r3 = r4.A0M();
        int r5 = r4.A09();
        r4.A0g(r3);
        return new String(r4.A0l(), r5, r3);
    }

    public static ArrayList<Object> A06(C1084Mk r4) {
        int r3 = r4.A0L();
        ArrayList<Object> r5 = new ArrayList(r3);
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L8;
        int count = A00(r4);
        Object r7 = A03(r4, count);
        if (r7 == null) goto L7;
        r5.add(r7);
    L7:
        r6 = r6 + 1;
        goto L3
    L8:
        return r5;
    }

    public static Date A07(C1084Mk r4) {
        Date r3 = new Date((long) A02(r4).doubleValue());
        r4.A0g(2);
        return r3;
    }

    public static HashMap<String, Object> A08(C1084Mk r5) {
        int r4 = r5.A0L();
        HashMap<String, Object> r3 = new HashMap(r4);
        int i3 = 0;
    L3:
        if (i3 >= r4) goto L8;
        String r6 = A05(r5);
        int count = A00(r5);
        Object r7 = A03(r5, count);
        if (r7 == null) goto L7;
        r3.put(r6, r7);
    L7:
        i3 = i3 + 1;
        goto L3
    L8:
        return r3;
    }

    public static HashMap<String, Object> A09(C1084Mk r4) {
        HashMap<String, Object> r3 = new HashMap();
    L3:
        String r5 = A05(r4);
        int r6 = A00(r4);
        if (r6 == 9) goto L5;
        Object r7 = A03(r4, r6);
        if (r7 == null) goto L3;
        r3.put(r5, r7);
        goto L3
    L5:
        return r3;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1396Zg
    public final boolean A0B(C1084Mk r3) {
        return true;
    }

    public final long A0D() {
        return this.A00;
    }

    public final long[] A0E() {
        return this.A01;
    }

    public final long[] A0F() {
        return this.A02;
    }
}
