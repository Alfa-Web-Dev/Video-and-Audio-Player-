package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1u, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C1u {
    public static byte[] A00;
    public static String[] A01;

    public /* synthetic */ C1u(AbstractC05801h r3) {
        this();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 70);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-105, -75, -105, -21, -26, -64, -27, -37, -36, -17, -79, -105, -113, -125, -42, -52, -35, -56, -99, -125, -120, 124, -48, -53, -91, -54, -64, -63, -44, -106, 124, 29, 3, 15, 12, 10, -26, 11, 1, 2, 21, -41, -67, -30, -25, -35, -34, -15, -77, -103, 37, 42, 30, 27, 40};
    }

    static {
        A01 = new String[]{"KuTCkc88m5Khn4CyGrhwL", "IxLDI0IPbZApfW", "JVK2BzSuCceVtUDdSj5I07", "lBsBUWPEcrP06ZbqPLvUU4J", "22gZmP1JxBFCsFHb94EDAJ1IphHRhPLW", "4VOii7FoXK5P7l8zZ6nforp6Ebd", "RjeQAgQKhl5JskIp4JuQN5iIalMDBvKB", "EBwOVG6Ugh4W3c0PQTNtiW44jE9"};
        A01();
    }

    public C1u() {
    }

    public final int A02(Collection<?> r7) {
        C1g.A09(r7, A00(31, 1, 116));
        int r3 = 1;
        Iterator<?> r5 = r7.iterator();
    L3:
        boolean r4 = r5.hasNext();
        String[] r6 = A01;
        String r8 = r6[3];
        String r9 = r6[2];
        int r10 = r8.length();
        int hashCode = r9.length();
        if (r10 == hashCode) goto L18;
        String[] r11 = A01;
        r11[6] = "SCwB4moZZna0suClCc4GjhLyaW7wqAtq";
        r11[4] = "mduzLj9uz3KnspGGdaJJ9nMm6LkrQb3g";
        if (r4 == false) goto L16;
        Object r12 = r5.next();
        int r13 = r3 * 31;
        String[] r14 = A01;
        String r15 = r14[3];
        String r16 = r14[2];
        int r17 = r15.length();
        int hashCode2 = r16.length();
        if (r17 == hashCode2) goto L13;
        String[] r18 = A01;
        r18[6] = "hMwjEsxw7wl5skWc3rQN1oqLejAug6sa";
        r18[4] = "wRbKU8F1FGogs5q469JLSPNenN0joauE";
        if (r12 == null) goto L15;
    L11:
        int hashCode3 = r12.hashCode();
    L12:
        r3 = r13 + hashCode3;
    L15:
        hashCode3 = 0;
        goto L12
    L13:
        if (r12 == null) goto L15;
    L16:
        return r3;
    L18:
        throw new RuntimeException();
    }

    public final void A03(int r5, int r6) {
        if (r5 < 0) goto L6;
        if (r5 >= r6) goto L6;
        return;
    L6:
        throw new IndexOutOfBoundsException(A00(43, 7, 51) + r5 + A00(12, 8, 29) + r6);
    }

    public final void A04(int r5, int r6) {
        if (r5 < 0) goto L6;
        if (r5 > r6) goto L6;
        return;
    L6:
        throw new IndexOutOfBoundsException(A00(43, 7, 51) + r5 + A00(12, 8, 29) + r6);
    }

    public final void A05(int r5, int r6, int r7) {
        String r3 = A00(32, 11, 87);
        if (r5 < 0) goto L10;
        if (r6 > r7) goto L10;
        if (r5 > r6) goto L8;
        return;
    L8:
        throw new IllegalArgumentException(r3 + r5 + A00(0, 12, 49) + r6);
    L10:
        throw new IndexOutOfBoundsException(r3 + r5 + A00(20, 11, 22) + r6 + A00(12, 8, 29) + r7);
    }

    public final boolean A06(Collection<?> r6, Collection<?> r7) {
        C1g.A09(r6, A00(31, 1, 116));
        C1g.A09(r7, A00(50, 5, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE));
        if (r6.size() == r7.size()) goto L5;
        return false;
    L5:
        Iterator<?> r3 = r7.iterator();
        Iterator<?> r4 = r6.iterator();
    L7:
        if (r4.hasNext() == false) goto L11;
        if (C1g.A0C(r4.next(), r3.next()) == true) goto L7;
        return false;
    L11:
        return true;
    }
}
