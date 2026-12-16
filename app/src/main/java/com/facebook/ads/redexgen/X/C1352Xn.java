package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C1352Xn {
    public static byte[] A00;
    public static String[] A01;

    public /* synthetic */ C1352Xn(AbstractC05801h r3) {
        this();
    }

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 48);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A07() {
        A00 = new byte[]{123, 120, 121, 126, 127, 124, 125, 114, 115, 112, 113, 118, 119, 116, 117, 106, 107, 104, 105, 110, 111, 108, 109, 98, 99, 96, 91, 88, 89, 94, 95, 92, 93, 82, 83, 80, 81, 86, 87, 84, 85, 74, 75, 72, 73, 78, 79, 76, 77, 66, 67, 64, 10, 11, 8, 9, 14, 15, 12, 13, 2, 3, 17, 21, 68, 71, 85, 67, 98, 67, 74, 82, 71, 10, 92, 61, 26, 46, 63, 50, 52, 11, 59, 4, 8, 26, 12, 15, 1, 8, 88, 93, 29, 21, 83, 73, 105, 85, 79, 84, 94, 117, 84, 20, 14, 43, 20, 24, 10, 28, 31, 17, 24, 72, 77, 82, 73, 117, 82, 84, 79, 72, 65, 14, 8, 8, 8, 15, 76, 95, 72, 73, 83, 85, 84, 101, 60, 123, 108, 108, 60, 36, 60, 77, 87, 68, 91, 65, 91, 70, 93, 91, 91, 90, 65, 83, 95, 70, 65, 93, 95, 78, 60, 99};
    }

    static {
        A01 = new String[]{"qnwqctT6ageO1xl3dFxNmj0l", "6DllNKJrbB", "Q7", "Zsf0dCDvEOjJrtmBer1H6rN5VyjI0QwC", "zVW1DUPU1YxLWRSsgR4pVO2JJMe7GGhC", "QKeXNxXVlWNwk2QLqX4uD4lq1qh3Z9rY", "Il", "E7csg90lErhJ6bkx9OV"};
        A07();
    }

    public C1352Xn() {
    }

    private final long A00(long r4) {
        return (r4 << 1) ^ (r4 >> 63);
    }

    private final long A01(List<C1350Xl> r12, int r13, int r14) {
        HashMap r4 = new HashMap();
        int r5 = r13 + 1;
        int r3 = r13 + r14;
    L3:
        if (r5 >= r3) goto L11;
        long r9 = r12.get(r5).A03();
        long r7 = r12.get(r5).A01();
        Long r6 = Long.valueOf(r9);
        Long r8 = Long.valueOf(r9);
        Object r10 = r4.get(r8);
        if (r10 != null) goto L7;
        r10 = 0;
        r4.put(r8, r10);
    L7:
        r4.put(r6, Integer.valueOf(((Number) r10).intValue() + 1));
        Long r11 = Long.valueOf(r7);
        Long r15 = Long.valueOf(r7);
        Object r16 = r4.get(r15);
        if (r16 != null) goto L10;
        r16 = 0;
        r4.put(r15, r16);
    L10:
        r4.put(r11, Integer.valueOf(((Number) r16).intValue() + 1));
        r5 = r5 + 1;
        goto L3
    L11:
        long r17 = 3333;
        int r18 = 0;
        Iterator r19 = r4.entrySet().iterator();
    L12:
        boolean r20 = r19.hasNext();
        if (A01[7].length() != 19) goto L15;
        String[] r21 = A01;
        r21[6] = "u6";
        r21[2] = "2Z";
        if (r20 == false) goto L25;
        Map.Entry r22 = (Map.Entry) r19.next();
        long r23 = ((Number) r22.getKey()).longValue();
        int r24 = ((Number) r22.getValue()).intValue();
        if (r18 >= r24) goto L12;
        r18 = r24;
        String[] r25 = A01;
        String r26 = r25[4];
        String r27 = r25[5];
        if (r26.charAt(18) != r27.charAt(18)) goto L23;
        A01[0] = "HAyBDUSIlz45orPJ7SvTyDzH";
        r17 = r23;
        goto L12
    L23:
        throw new RuntimeException();
    L25:
        int r28 = r13 + 1;
        int r110 = r13 + r14;
    L26:
        if (r28 >= r110) goto L28;
        r12.get(r28).A09(r12.get(r28).A03() - r17);
        r12.get(r28).A07(r12.get(r28).A01() - r17);
        r28 = r28 + 1;
        goto L26
    L28:
        return r17;
    L15:
        throw new RuntimeException();
    }

    private final String A03(String r12) {
        String r8 = A02(0, 64, 10);
        StringBuilder r7 = new StringBuilder(r12);
        StringBuilder r6 = new StringBuilder();
        StringBuilder r4 = new StringBuilder();
        int r3 = r7.length() % 3;
        if (r3 <= 0) goto L6;
    L4:
        if (r3 >= 3) goto L6;
        r4.append('=');
        r7.append(0);
        r3 = r3 + 1;
    L6:
        int n3 = 0;
    L8:
        if (n3 >= r7.length()) goto L10;
        int r5 = ((r7.charAt(n3) << 16) + (r7.charAt(n3 + 1) << '\b')) + r7.charAt(n3 + 2);
        int r9 = (r5 >> 18) & 63;
        int n4 = (r5 >> 12) & 63;
        int r10 = (r5 >> 6) & 63;
        StringBuilder sb = r6.append(r8.charAt(r9));
        sb.append(r8.charAt(n4)).append(r8.charAt(r10)).append(r8.charAt(r5 & 63));
        n3 = n3 + 3;
        goto L8
    L10:
        StringBuilder r11 = new StringBuilder();
        String base64chars = r6.substring(0, r6.length() - r4.length());
        return r11.append(base64chars).append(r4).toString();
    }

    private final String A04(List<Long> r5) {
        StringBuilder r3 = new StringBuilder();
        Iterator<Long> r4 = r5.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        A08(r3, A00(r4.next().longValue()));
        goto L4
    L6:
        String r6 = r3.toString();
        C1g.A08(r6, A02(Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, 13, 22));
        return A03(r6);
    }

    private final String A05(List<C1350Xl> r14, int r15, int r16, boolean r17) {
        if (r14 != null) goto L5;
        return null;
    L5:
        if (r14.isEmpty() == true) goto L43;
        if (r15 >= 0) goto L8;
        return null;
    L8:
        if (r15 < r14.size()) goto L10;
        return null;
    L10:
        if (r16 > 0) goto L12;
        return null;
    L12:
        if ((r15 + r16) > r14.size()) goto L47;
        Map frameDataMap = new HashMap();
        List<String> r3 = r14.get(r15).A05();
        frameDataMap.put(A02(73, 2, 92), r3);
        frameDataMap.put(A02(128, 7, 10), 1);
        boolean r12 = false;
        boolean r11 = false;
        if (r16 <= 1) goto L34;
        A09(r14, r15, r16);
        Long r4 = Long.valueOf(A01(r14, r15, r16));
        frameDataMap.put(A02(64, 9, 22), r4);
        ArrayList r7 = new ArrayList();
        List framesTimestampList = new ArrayList();
        ArrayList r5 = new ArrayList();
        int r8 = r15 + 1;
        int r18 = r15 + r16;
    L18:
        if (r8 >= r18) goto L27;
        r7.add(Long.valueOf(r14.get(r8).A03()));
        r7.add(Long.valueOf(r14.get(r8).A01()));
        r7.add(Long.valueOf(r14.get(r8).A02()));
        framesTimestampList.add(Long.valueOf(r14.get(r8).A00()));
        if (r14.get(r8).A00() == 0) goto L22;
        r12 = true;
    L22:
        if (r17 == false) goto L26;
        r5.add(Long.valueOf(r14.get(r8).A04()));
        if (r14.get(r8).A04() == 0) goto L26;
        r11 = true;
    L26:
        r8 = r8 + 1;
        goto L18
    L27:
        String[] r6 = A01;
        String r9 = r6[6];
        String r10 = r6[2];
        if (r9.length() != r10.length()) goto L30;
        A01[7] = "7rsfaig8zHVSiLY1BNm";
        frameDataMap.put(A02(92, 2, 75), A04(r7));
        frameDataMap.put(A02(75, 6, 107), A04(framesTimestampList));
        frameDataMap.put(A02(94, 9, 10), Boolean.valueOf(r12));
        if (r17 == false) goto L34;
        frameDataMap.put(A02(81, 11, 93), A04(r5));
        frameDataMap.put(A02(103, 12, 77), Boolean.valueOf(r11));
        goto L34
    L30:
        throw new RuntimeException();
    L34:
        String r13 = A06(frameDataMap);
        if (r13.length() > 900000) goto L37;
        return r13;
    L37:
        return A02(135, 29, 46);
    L47:
        return null;
    L43:
        return null;
    }

    private final String A06(Map<String, ? extends Object> r5) {
        JSONObject json = new JSONObject(r5);
        String r3 = json.toString();
        C1g.A08(r3, A02(Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, 13, 22));
        return r3;
    }

    private final void A08(StringBuilder r7, long r8) {
    L4:
        if (r8 < 128) goto L6;
        long r3 = ((long) (128 - 1)) & r8;
        long v2 = 128;
        r8 = r8 >> 7;
        r7.append((char) (AnonymousClass22.A00((short) (r3 | v2)) & 65535));
        goto L4
    L6:
        r7.append((char) (AnonymousClass22.A00((short) r8) & 65535));
    }

    private final void A09(List<C1350Xl> r13, int r14, int r15) {
        int r5 = (r14 + r15) - 1;
        int r6 = r14 + 1;
        if (r6 > r5) goto L20;
    L4:
        C1350Xl r7 = r13.get(r5);
        long r3 = r13.get(r5).A03();
        if (A01[7].length() != 19) goto L7;
        A01[3] = "0iwomLXeg9YMvBvgcoead3c8N7DnJaUP";
        int i3 = r5 - 1;
        r7.A09(r3 - r13.get(i3).A03());
        int i4 = r5 - 1;
        r13.get(r5).A07(r13.get(r5).A01() - r13.get(i4).A01());
        int i5 = r5 - 1;
        r13.get(r5).A08(r13.get(r5).A02() - r13.get(i5).A02());
        C1350Xl r9 = r13.get(r5);
        int i6 = r5 - 1;
        long r4 = 0;
        if (r13.get(i6).A00() != (-1)) goto L19;
        long r8 = 0;
    L11:
        r9.A06(r8);
        C1350Xl r10 = r13.get(r5);
        int i7 = r5 - 1;
        if (r13.get(i7).A04() != (-1)) goto L18;
    L13:
        r10.A0A(r4);
        if (A01[3].charAt(8) == 'u') goto L7;
        A01[0] = "GWUflG3X1Ler6fL2IZrO2ff1";
        r13.get(r5).A08(r13.get(r5).A02() - r13.get(r5).A01());
        if (r5 == r6) goto L24;
        r5 = r5 - 1;
        goto L4
    L24:
        return;
    L18:
        int i8 = r5 - 1;
        r4 = r13.get(r5).A04() - r13.get(i8).A04();
        goto L13
    L19:
        int i9 = r5 - 1;
        r8 = r13.get(r5).A00() - r13.get(i9).A00();
    L7:
        throw new RuntimeException();
    }

    @JvmStatic
    public final String A0A(List<C1350Xl> r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return A05(r3, 0, r3.size(), false);
    }
}
