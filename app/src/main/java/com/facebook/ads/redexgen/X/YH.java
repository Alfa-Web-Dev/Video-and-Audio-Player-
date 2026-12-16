package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Formattable;
import javax.annotation.Nullable;
import org.chromium.net.NetError;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class YH {
    public static byte[] A00;
    public static String[] A01;
    public static final Object[] A02 = null;

    public static String A0G(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_CONNECTION_RESET);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0L() {
        A00 = new byte[]{6, -20, -54, -33, -26, -20, -29, -37, -105, -27, -26, -21, -105, -39, -36, -105, -27, -20, -29, -29, -105, -20, -27, -37, -36, -23, -105, -27, -26, -23, -28, -40, -29, -105, -38, -32, -23, -38, -20, -28, -22, -21, -40, -27, -38, -36, -22, -13, -6, -15, -15};
    }

    static {
        A01 = new String[]{"s22ei7jEKUY9529lCkJcZ4gJOWEEq6sw", "duV9wRl87qqwtjVxV5Z0l273mrzPB", "wMMC0QDni77iJPSC6cwStA4u0doNggjm", "8ULfkGAtnNjfoAXaBKqRxFGDDrSAPchC", "VlaoSfTQE6wEJso3tLAiebs4KdKOrk2p", "qxQGNomuCID4prBZS5y4k4PWwIkvdajS", "", "T0faEiDKlZDlpeu3iXR"};
        A0L();
        A02 = new Object[]{null};
    }

    public static int A00(String r7) {
        return A0C(null, r7, 0, null, null, null, null);
    }

    public static int A01(String r5, int r6) {
        int r4 = r5.length();
        char ch = 0;
    L3:
        if (r6 >= r4) goto L14;
        int index = r5.charAt(r6);
        if (index != 37) goto L11;
        int formatLen = A02(r5, r6);
        if (formatLen != (-100)) goto L11;
        int index2 = r6 + 1;
        if (r5.charAt(index2) != 37) goto L12;
        r6 = r6 + 1;
        ch = 1;
        goto L11
    L12:
        int index3 = r6 + 2;
        return index3;
    L11:
        r6 = r6 + 1;
        goto L3
    L14:
        if (ch == 0) goto L17;
        return NetError.ERR_CERT_DATE_INVALID;
    L17:
        return NetError.ERR_CERT_COMMON_NAME_INVALID;
    }

    public static int A02(String r3, int r4) {
        int r5 = r4 + 1;
        int nextIndex = r3.length();
        if (nextIndex <= r5) goto L12;
        char nextChar = r3.charAt(r5);
        if (nextChar != 's') goto L7;
        return -100;
    L7:
        if (nextChar != 'd') goto L9;
        return -100;
    L9:
        if (nextChar != '%') goto L16;
        return -100;
    L16:
        return NetError.ERR_CONNECTION_RESET;
    L12:
        return NetError.ERR_CONNECTION_RESET;
    }

    public static int A03(@Nullable String r3, @Nullable int r4, @Nullable Object r5, @Nullable Object r6, @Nullable Object r7, Object r8, Object[] r9) {
        switch(r4) {
            case 0: goto L13;
            case 1: goto L12;
            case 2: goto L10;
            case 3: goto L8;
            case 4: goto L6;
            default: goto L4;
        };
    L13:
        int r10 = A00(r3);
        if (A01[6].length() == 24) goto L18;
        A01[7] = "WehvTxaaI3lXA2zhZ2U";
        return r10;
    L18:
        throw new RuntimeException();
    L4:
        return A08(r3, r9);
    L6:
        return A07(r3, r5, r6, r7, r8);
    L8:
        return A06(r3, r5, r6, r7);
    L10:
        return A05(r3, r5, r6);
    L12:
        return A04(r3, r5);
    }

    public static int A04(@Nullable String r7, Object r8) {
        return A0C(null, r7, 1, r8, null, null, null);
    }

    public static int A05(@Nullable String r7, @Nullable Object r8, Object r9) {
        return A0C(null, r7, 2, r8, r9, null, null);
    }

    public static int A06(@Nullable String r7, @Nullable Object r8, @Nullable Object r9, Object r10) {
        return A0C(null, r7, 3, r8, r9, r10, null);
    }

    public static int A07(@Nullable String r3, @Nullable Object r4, @Nullable Object r5, @Nullable Object r6, Object r7) {
        return A0C(null, r3, 4, r4, r5, r6, r7);
    }

    public static int A08(@Nullable String r3, Object[] r4) {
        return A0F(null, r3, r4);
    }

    public static int A09(@Nullable StringBuilder r6, @Nullable Object r7) {
        int r5 = 0;
        if (r7 != null) goto L13;
        if (A01[1].length() != 29) goto L7;
        String[] r3 = A01;
        r3[0] = "quS3FtdEJc8pIw7YWoimB41t6YmKEhJj";
        r3[5] = "9yujm8fM67Qfoyy5IiJhg4Ysq7tAQxkw";
        String r4 = A0G(47, 4, 32);
        if (r6 != null) goto L11;
        int length = r4.length();
        r5 = 0 + length;
    L16:
        if (r6 != null) goto L18;
        return r5;
    L18:
        return -3;
    L11:
        r6.append(r4);
    L7:
        throw new RuntimeException();
    L13:
        if ((r7 instanceof Integer) == false) goto L21;
        if (r6 != null) goto L19;
        r5 = 0 + 11;
        goto L16
    L19:
        int length2 = ((Number) r7).intValue();
        r6.append(length2);
        goto L16
    L21:
        if ((r7 instanceof Short) == false) goto L28;
        if (r6 != null) goto L24;
        r5 = 0 + 6;
        goto L16
    L24:
        Number r8 = (Number) r7;
        if (A01[7].length() == 19) goto L27;
        int length3 = r8.intValue();
        r6.append(length3);
        goto L16
    L27:
        A01[4] = "TMPvKOVVzNQQbWd0BUQkkejykTOsNvUF";
        int length4 = r8.intValue();
        r6.append(length4);
        goto L16
    L28:
        boolean r9 = r7 instanceof Byte;
        if (A01[1].length() != 29) goto L7;
        A01[6] = "s3";
        if (r9 == false) goto L36;
        if (r6 != null) goto L35;
        r5 = 0 + 4;
        goto L16
    L35:
        int length5 = ((Number) r7).intValue();
        r6.append(length5);
        goto L16
    L36:
        boolean r10 = r7 instanceof Long;
        if (A01[7].length() == 19) goto L42;
        A01[1] = "iNLd9F0jnEpsxqy1iq2koshjG7Cem";
        if (r10 == false) goto L46;
    L40:
        if (r6 != null) goto L45;
        r5 = 0 + 20;
        goto L16
    L45:
        r6.append(((Long) r7).longValue());
    L46:
        if (r6 != null) goto L50;
        return -1;
    L50:
        throw new AssertionError();
    L42:
        A01[3] = "8oF02HpiiNyioS6v2HdIaX3HTJH9lv2f";
        if (r10 == false) goto L46;
        goto L46
    }

    public static int A0A(@Nullable StringBuilder r3, @Nullable Object r4) {
        if ((r4 instanceof Formattable) == false) goto L13;
        if (r3 != null) goto L12;
        String[] r5 = A01;
        String r6 = r5[0];
        String r7 = r5[5];
        if (r6.charAt(21) != r7.charAt(21)) goto L8;
        String[] r8 = A01;
        r8[0] = "4BKkoEbfngOw5R5InwlEw4FZQQsGPoGb";
        r8[5] = "0QrsJ9emLHdwhPrF0n6J941lHnHZbBBM";
        return -1;
    L8:
        throw new RuntimeException();
    L12:
        throw new AssertionError();
    L13:
        String r9 = null;
        if ((r4 instanceof String) == false) goto L24;
        String str = A01[7];
        if (str.length() == 19) goto L23;
        r9 = (String) r4;
    L18:
        if (r9 != null) goto L20;
        r9 = A0G(47, 4, 32);
    L20:
        if (r3 == null) goto L22;
        r3.append(r9);
        return -3;
    L22:
        return r9.length();
    L23:
        A01[6] = "2Hj2rBW3humzXZ";
        r9 = (String) r4;
        goto L18
    L24:
        if (r4 == null) goto L18;
        r9 = r4.toString();
        goto L18
    }

    public static int A0B(@Nullable StringBuilder r5, String r6, int r7, int r8, boolean r9) {
        int r4 = r6.length();
        int r3 = 0;
    L3:
        if (r7 >= r4) goto L24;
        char r10 = r6.charAt(r7);
        if (r10 != '%') goto L11;
        int formatLen = r7 + 1;
        if (r4 <= formatLen) goto L15;
        int formatLen2 = r7 + 1;
        if (r6.charAt(formatLen2) != 37) goto L15;
        r7 = r7 + 1;
    L15:
        if (r9 == false) goto L23;
        int index = A01[1].length();
        if (index != 29) goto L19;
        A01[6] = "iV8t4Rd0";
        return -1;
    L19:
        throw new RuntimeException();
    L23:
        throw new AssertionError();
    L11:
        if (r5 != null) goto L14;
        r3 = r3 + 1;
    L13:
        r7 = r7 + 1;
        goto L3
    L14:
        r5.append(r10);
        goto L13
    L24:
        if (r9 == true) goto L26;
        return -3;
    L26:
        return r8 + r3;
    }

    public static int A0C(@Nullable StringBuilder r13, @Nullable String r14, @Nullable int length, @Nullable Object r16, @Nullable Object r17, Object r18, Object r19) {
        int argIdx = 0;
        int r4 = 0;
        int r3 = 0;
        if (r13 != null) goto L26;
        boolean r5 = true;
    L6:
        if (length != 0) goto L8;
        r3 = -1;
    L8:
        int r12 = r3;
    L9:
        if (r12 >= length) goto L27;
        int appendLen = A0D(r13, r14, argIdx, r16, r17, r18, r19, r12);
        if (appendLen == (-1)) goto L12;
        if (r5 == false) goto L15;
        r4 = r4 + appendLen;
    L15:
        argIdx = A01(r14, argIdx);
        if (r12 != r3) goto L22;
        int appendLen2 = NetError.ERR_CERT_COMMON_NAME_INVALID;
        if (argIdx != (-200)) goto L23;
        if (r5 == false) goto L23;
        return -2;
    L23:
        if (argIdx < 0) goto L28;
        r12 = r12 + 1;
    L28:
        if (argIdx != appendLen2) goto L30;
    L31:
        if (r5 == false) goto L33;
        return r4;
    L33:
        return -3;
    L30:
        if (argIdx == (-201)) goto L31;
        return A0B(r13, r14, argIdx, r4, r5);
    L22:
        appendLen2 = NetError.ERR_CERT_COMMON_NAME_INVALID;
        goto L23
    L12:
        return -1;
    L27:
        appendLen2 = NetError.ERR_CERT_COMMON_NAME_INVALID;
        goto L28
    L26:
        r5 = false;
        goto L6
    }

    public static int A0D(@Nullable StringBuilder r3, @Nullable String r4, @Nullable int r5, @Nullable Object r6, @Nullable Object r7, Object r8, Object r9, int r10) {
        switch(r10) {
            case -1: goto L14;
            case 0: goto L13;
            case 1: goto L11;
            case 2: goto L9;
            case 3: goto L7;
            default: goto L5;
        };
    L14:
        int r11 = A0E(r3, r4, r5, null, false);
        if (A01[3].charAt(12) != 'o') goto L17;
        A01[1] = "hCwEXGE3aO1xOwN9cf3ilFtdUGpFL";
        return r11;
    L17:
        throw new RuntimeException();
    L5:
        throw new AssertionError();
    L7:
        return A0E(r3, r4, r5, r9, true);
    L9:
        return A0E(r3, r4, r5, r8, true);
    L11:
        return A0E(r3, r4, r5, r7, true);
    L13:
        return A0E(r3, r4, r5, r6, true);
    }

    public static int A0E(@Nullable StringBuilder r7, @Nullable String r8, int r9, Object r10, boolean r11) {
        int r5 = r8.length();
        int r6 = 0;
    L3:
        if (r9 >= r5) goto L29;
        char r3 = r8.charAt(r9);
        if (r3 == '%') goto L7;
        if (r7 != null) goto L35;
        r6 = r6 + 1;
    L34:
        r9 = r9 + 1;
        goto L3
    L35:
        r7.append(r3);
        goto L34
    L7:
        if (A02(r8, r9) != (-100)) goto L36;
        int index = r9 + 1;
        int length = r8.charAt(index);
        if (r11 == true) goto L12;
        if (length == 37) goto L12;
        return -1;
    L12:
        int formatLen = 1;
        if (length != 115) goto L18;
        int index2 = A0A(r7, r10);
    L15:
        if (index2 == (-1)) goto L16;
        if (r7 != null) goto L28;
        r6 = r6 + index2;
    L28:
        if (formatLen == 0) goto L34;
    L16:
        return -1;
    L18:
        if (length != 100) goto L20;
        index2 = A09(r7, r10);
        goto L15
    L20:
        if (length != 37) goto L25;
        formatLen = 0;
        if (r7 == null) goto L24;
        r7.append('%');
    L24:
        index2 = 1;
        r9 = r9 + 1;
        goto L15
    L25:
        index2 = -1;
        goto L15
    L36:
        return -1;
    L29:
        if (r7 != null) goto L31;
        return r6;
    L31:
        return -3;
    }

    public static int A0F(@Nullable StringBuilder r11, @Nullable String r12, Object... r13) {
        int r9 = 0;
        int r8 = 0;
        int r7 = 0;
        if (r11 != null) goto L27;
        boolean r6 = true;
    L5:
        boolean r10 = false;
        if (r13 == null) goto L9;
        int segIdx = r13.length;
        if (segIdx == 0) goto L9;
    L10:
        boolean formatted = false;
        int r4 = r13.length;
    L12:
        if (r7 >= r4) goto L20;
        int length = A0E(r11, r12, r9, r13[r7], !r10);
        if (length == (-1)) goto L15;
        if (r6 == false) goto L18;
        r8 = r8 + length;
    L18:
        r9 = A01(r12, r9);
        if (r9 == (-200)) goto L20;
        if (r9 == (-201)) goto L25;
        formatted = true;
        r7 = r7 + 1;
        goto L12
    L25:
        formatted = true;
        goto L20
    L15:
        return -1;
    L20:
        if (r6 == false) goto L28;
        if (formatted == true) goto L28;
        return -2;
    L28:
        if (r9 == (-200)) goto L30;
        if (r9 == (-201)) goto L30;
        int segIdx2 = A0B(r11, r12, r9, r8, r6);
        return segIdx2;
    L30:
        if (r6 == false) goto L33;
        return r8;
    L33:
        if (A01[1].length() != 29) goto L35;
        A01[6] = "CmNNkHWmndNZo1faI8JZxc9feyzulH";
        return -3;
    L35:
        throw new RuntimeException();
    L9:
        r13 = A02;
        r10 = true;
        goto L10
    L27:
        r6 = false;
        goto L5
    }

    public static String A0H(@Nullable String r5, @Nullable int r6, @Nullable Object r7, @Nullable Object r8, @Nullable Object r9, Object r10, Object[] r11) {
        switch(r6) {
            case 0: goto L15;
            case 1: goto L13;
            case 2: goto L11;
            case 3: goto L9;
            case 4: goto L7;
            default: goto L5;
        };
    L5:
        return A0K(r5, r11);
    L7:
        return A0K(r5, new Object[]{r7, r8, r9, r10});
    L9:
        return A0K(r5, new Object[]{r7, r8, r9});
    L11:
        return A0K(r5, new Object[]{r7, r8});
    L13:
        return A0K(r5, new Object[]{r7});
    L15:
        return A0K(r5, new Object[0]);
    }

    public static String A0I(@Nullable String r3, @Nullable int r4, @Nullable Object r5, @Nullable Object r6, @Nullable Object r7, Object r8, Object[] r9) {
        int r10 = A03(r3, r4, r5, r6, r7, r8, r9);
        if (r10 != (-1)) goto L7;
        return A0H(r3, r4, r5, r6, r7, r8, r9);
    L7:
        if (r10 != (-2)) goto L9;
        return r3;
    L9:
        StringBuilder r11 = new StringBuilder(r10);
        if (r4 != (-1)) goto L14;
        A0F(r11, r3, r9);
    L13:
        return r11.toString();
    L14:
        A0C(r11, r3, r4, r5, r6, r7, r8);
        goto L13
    }

    public static String A0J(@Nullable String r7, Object r8) {
        return A0I(r7, 1, r8, null, null, null, null);
    }

    public static String A0K(@Nullable String r4, Object... r5) {
        return String.format(null, r4, (Object[]) Y9.A00(r5, A0G(2, 45, 18)));
    L6:
        ex = move-exception;
        throw new RuntimeException(ex.getMessage() + A0G(0, 2, 103) + r4);
    }
}
