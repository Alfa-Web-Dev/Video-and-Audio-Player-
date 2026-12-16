package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2R, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C2R {
    public static byte[] A07;
    public static String[] A08;
    public static final C2S A09 = null;
    public long A00;
    public C2Z A01;
    public Long A02;
    public final Rect A03;
    public final C2V A04;
    public final List<Rect> A05;
    public final Map<String, C2V> A06;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A07, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = r7[r8] - r6;
        if (A08[0].length() != 18) goto L8;
        A08[7] = "3Nx7Oj138nR7xlgx";
        r7[r8] = (byte) (r3 + NetError.ERR_ALPN_NEGOTIATION_FAILED);
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A07 = new byte[]{-12, 43, 29, 44, -27, -9, -10, 26, 41, 32, 32, 10, 29, 25, 43, 7, 40, 21, 40, 25};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final C2U A05() {
        C2V r5 = this.A04.A02();
        Map<String, C2V> r3 = this.A06;
        LinkedHashMap r4 = new LinkedHashMap(AbstractC05650q.A05(r3.size()));
        Iterator<T> r6 = r3.entrySet().iterator();
    L4:
        if (r6.hasNext() == false) goto L7;
        Object r7 = r6.next();
        r4.put(((Map.Entry) r7).getKey(), ((C2V) ((Map.Entry) r7).getValue()).A02());
        goto L4
    L7:
        return new C2U(r5, r4, this.A02);
    }

    static {
        A08 = new String[]{"spDZHuLEVYfj1bXFEB", "zg1zZO2nY11ljXi9raPvyfYvTkdgGdT3", "jCBLOGVaOErk9Gk7TrFIgu882Ez1pDUA", "gP3meJZOYSpwwkWLfBuEFjBL", "BIq2h3m1", "0WbJgtEBZ5T2mmAIwCNjMANJluehxGv2", "too", "7MQ0LfMQLdJAXCHYcxGRSNZIPQ3PRcR"};
        A01();
        A09 = new C2S(null);
    }

    public C2R() {
        this.A05 = new ArrayList();
        this.A03 = new Rect();
        this.A04 = new C2V();
        this.A06 = new HashMap();
        this.A01 = C2Z.A03;
    }

    public final Rect A02() {
        return this.A03;
    }

    public final C2Z A03() {
        return this.A01;
    }

    public final C2V A04() {
        return this.A04;
    }

    public final Long A06() {
        return this.A02;
    }

    public final List<Rect> A07() {
        return this.A05;
    }

    public final Map<String, C2V> A08() {
        return this.A06;
    }

    public final void A09() {
        this.A04.A03();
        this.A06.clear();
        this.A02 = null;
    }

    public final void A0A(long r3) {
        this.A00 = r3;
    }

    public final void A0B(C2Z r4) {
        C1g.A09(r4, A00(0, 7, 62));
        this.A01 = r4;
    }

    public final void A0C(C2U r5) {
        C1g.A09(r5, A00(7, 13, 58));
        this.A04.A05(r5.A02());
        this.A06.clear();
        Iterator<Map.Entry<String, C2V>> r3 = r5.A04().entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        Map.Entry<String, C2V> r4 = r3.next();
        String childInternalKey = r4.getKey();
        C2V r6 = r4.getValue();
        this.A06.put(childInternalKey, r6.A02());
        goto L4
    L6:
        Long r7 = r5.A03();
        if (A08[1].charAt(29) != 'd') goto L9;
        A08[7] = "F";
        this.A02 = r7;
        return;
    L9:
        throw new RuntimeException();
    }

    public final void A0D(Long r3) {
        this.A02 = r3;
    }
}
