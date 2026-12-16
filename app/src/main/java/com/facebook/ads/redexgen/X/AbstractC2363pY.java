package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.res.XmlResourceParser;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2363pY {
    public static int A00;
    public static byte[] A01;
    public static String[] A02;
    public static final AtomicReference<Boolean> A03 = null;
    public static volatile EnumC2362pX A04;

    public static String A06(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 58);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A07() {
        A01 = new byte[]{60, 19, 25, 15, 18, 20, 25, 48, 28, 19, 20, 27, 24, 14, 9, 83, 5, 16, 17, 123, 121, 110, 115, 108, 115, 110, 99, 22, 7, 7, 27, 30, 20, 22, 3, 30, 24, 25, 24, 26, 17, 26, 13, 22, 28, 77, 73, 78, 115, 68, 75, 118, 69, 82, 83, 73, 79, 78, 17, 6, 16, 10, 25, 6, 2, 1, 15, 6, 34, 0, 23, 10, 21, 10, 23, 26, 122, 124, 106, 124, 34, 124, 107, 100};
    }

    static {
        A02 = new String[]{"W5GQ1A2ylrhjGcW6pMhO2KpBuuMbjdB5", "Zx6aawmOn04orHuEArp9Y", "DMoITyb3L57ZarlqFv80uTh", "nsJ3", "1RYBeERStpTg7BOn5NhEUzstvZKMnlwS", "VuYSQW8JaBTDlxPB8JxFHKy", "", "NX"};
        A07();
        A00 = -1;
        A04 = EnumC2362pX.A04;
        A03 = new AtomicReference(null);
    }

    public static /* synthetic */ int A00(int r3) {
        A00 = r3;
        return r3;
    }

    public static int A01(Context r3) {
        if (A04 != EnumC2362pX.A04) goto L6;
        A08(r3);
    L6:
        return A00;
    }

    public static int A02(Context r3) {
        XmlResourceParser parser = r3.getAssets().openXmlResourceParser(A06(0, 19, 71));     // Catch: Throwable -> L4
        return A05(parser);
    L4:
        return 0;
    }

    public static int A03(Context r3) {
        return r3.getPackageManager().getApplicationInfo(r3.getPackageName(), 0).minSdkVersion;
    L5:
        return 0;
    }

    public static /* synthetic */ int A04(Context r3) {
        return A03(r3);
    }

    public static int A05(XmlPullParser r5) throws IOException, XmlPullParserException {
    L3:
        if (r5.next() == 1) goto L16;
        if (r5.getEventType() != 2) goto L3;
        if (r5.getName().equals(A06(76, 8, 53)) == false) goto L3;
        int r4 = 0;
    L9:
        int i3 = r5.getAttributeCount();
        if (r4 >= i3) goto L3;
        if (r5.getAttributeName(r4).equals(A06(45, 13, 26)) == true) goto L13;
        r4 = r4 + 1;
        goto L9
    L13:
        int i4 = Integer.parseInt(r5.getAttributeValue(r4));
        return i4;
    L16:
        return 0;
    }

    public static void A08(Context r3) {
        if (A0B() == false) goto L5;
        return;
    L5:
        A09(r3);
    }

    public static void A09(Context r3) {
        if (A04 == EnumC2362pX.A04) goto L5;
        return;
    L5:
        A04 = EnumC2362pX.A03;
        Executors.newSingleThreadExecutor().execute(new G5(r3));
    }

    public static void A0A(C2097lA r5, Throwable r6) {
        InterfaceC2127le r7 = r5.A08();
        int r4 = AbstractC2128lf.A1c;
        C2129lg r3 = new C2129lg(r6);
        r7.ABz(A06(38, 7, 69), r4, r3);
    }

    public static boolean A0B() {
        if (A04 != EnumC2362pX.A02) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean A0C(C2097lA r7) {
        Boolean cachedValue = A03.get();
        if (cachedValue != null) goto L5;
        XmlResourceParser r3 = null;
        boolean r6 = true;
        r3 = r7.getAssets().openXmlResourceParser(A06(0, 19, 71));     // Catch: Throwable -> L26
    L8:
        if (r3.next() == 1) goto L36;
        if (r3.getEventType() != 2) goto L8;
        if (r3.getName().equals(A06(27, 11, 77)) == true) goto L16;
        if (r3.getName().equals(A06(19, 8, 32)) == false) goto L8;
    L16:
        int r5 = 0;
    L18:
        if (r5 >= r3.getAttributeCount()) goto L8;
        if (r3.getAttributeName(r5).equals(A06(58, 18, 89)) == false) goto L24;
        if (Boolean.parseBoolean(r3.getAttributeValue(r5)) == true) goto L24;
        r6 = false;
    L24:
        r5 = r5 + 1;     // Catch: Throwable -> L26
    L36:
        A03.set(Boolean.valueOf(r6));
        return r6;
    L26:
        th = move-exception;
        A0A(r7, th);
        String[] r4 = A02;
        String r8 = r4[5];
        String r9 = r4[2];
        if (r8.length() != r9.length()) goto L30;
        A02[0] = "eeMQW8Hjee4jIvBA7BhrF0CVQhVUWKRk";
        if (r3 == null) goto L36;
        r3.close();     // Catch: Exception -> L34
    L34:
        e = move-exception;
        A0A(r7, e);
        goto L36
    L30:
        throw new RuntimeException();
    L5:
        return cachedValue.booleanValue();
    }
}
