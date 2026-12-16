package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1695eX {
    public static byte[] A02;
    public final List<String> A00;
    public final Map<String, Object> A01;

    static {
        A07();
    }

    public static String A06(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 44);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A07() {
        A02 = new byte[]{-108, -89, -98, -114, -101, -108, -99, -14, 5, -4, -20, -1, -14, -15, -10, -1};
    }

    public C1695eX() {
        this.A01 = new HashMap();
        this.A00 = new ArrayList();
    }

    public static C1695eX A00(C1695eX r3, long r4) {
        return r3.A03(A06(0, 7, 3), r4);
    }

    public static C1695eX A01(C1695eX r3, Uri r4) {
        String r5 = A06(7, 9, 97);
        if (r4 != null) goto L7;
        return r3.A02(r5);
    L7:
        return r3.A05(r5, r4.toString());
    }

    private final C1695eX A02(String r3) {
        this.A00.add(r3);
        this.A01.remove(r3);
        return this;
    }

    private final C1695eX A03(String r3, long r4) {
        return A04(r3, Long.valueOf(r4));
    }

    private C1695eX A04(String r4, Object r5) {
        this.A01.put((String) AbstractC1062Ln.A01(r4), AbstractC1062Ln.A01(r5));
        this.A00.remove(r4);
        return this;
    }

    private final C1695eX A05(String r3, String r4) {
        return A04(r3, r4);
    }

    public final List<String> A08() {
        return Collections.unmodifiableList(new ArrayList(this.A00));
    }

    public final Map<String, Object> A09() {
        HashMap r4 = new HashMap(this.A01);
        Iterator r3 = r4.entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        Map.Entry<String, Object> entry = (Map.Entry) r3.next();
        Object r5 = entry.getValue();
        if ((r5 instanceof byte[]) == false) goto L4;
        byte[] r6 = (byte[]) r5;
        entry.setValue(Arrays.copyOf(r6, r6.length));
        goto L4
    L9:
        return Collections.unmodifiableMap(r4);
    }
}
