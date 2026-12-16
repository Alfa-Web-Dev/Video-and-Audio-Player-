package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ly, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2147ly {
    public static byte[] A0A;
    public int A00;
    public C2148lz A01;
    public AdPlacementType A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public List<C2145lw> A07;
    public JSONObject A08;
    public final boolean A09;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0A, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 109);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A0A = new byte[]{79, 88};
    }

    public C2147ly(C2148lz r3, String r4, String r5, String r6, String r7, boolean r8) {
        this.A00 = 0;
        this.A07 = new ArrayList();
        this.A01 = r3;
        this.A05 = r4;
        this.A03 = r5;
        this.A04 = r6;
        this.A06 = r7;
        if (this.A01 == null) goto L5;
        this.A02 = this.A01.A0D();
    L5:
        this.A09 = r8;
    }

    public final int A02() {
        return this.A07.size();
    }

    public final long A03() {
        if (this.A01 != null) goto L5;
        return -1;
    L5:
        return this.A01.A0C() + ((long) this.A01.A03());
    }

    public final C2145lw A04() {
        if (this.A00 >= this.A07.size()) goto L6;
        this.A00++;
        return this.A07.get(this.A00 - 1);
    L6:
        return null;
    }

    public final C2148lz A05() {
        return this.A01;
    }

    public final AdPlacementType A06() {
        return this.A02;
    }

    public final String A07() {
        return this.A03;
    }

    public final String A08() {
        return this.A04;
    }

    public final String A09() {
        if (this.A00 > 0) goto L5;
        return null;
    L5:
        if (this.A00 <= this.A07.size()) goto L7;
        return null;
    L7:
        return this.A07.get(this.A00 - 1).A04().optString(A00(0, 2, 65));
    }

    public final String A0A() {
        return this.A05;
    }

    public final String A0B() {
        if (this.A07.isEmpty() == false) goto L5;
        return null;
    L5:
        C2145lw r3 = this.A07.get(0);
        if (r3 != null) goto L8;
    L9:
        return null;
    L8:
        if (r3.A04() == null) goto L9;
        return r3.A04().optString(A00(0, 2, 65));
    }

    public final String A0C() {
        return this.A06;
    }

    public final JSONObject A0D() {
        return this.A08;
    }

    public final void A0E(C2145lw r3) {
        this.A07.add(r3);
    }

    public final void A0F(JSONObject r3) {
        this.A08 = r3;
    }

    public final boolean A0G() {
        return this.A09;
    }

    public final boolean A0H() {
        if (this.A01 != null) goto L5;
    L6:
        return true;
    L5:
        if (C2418qS.A00() > (this.A01.A0C() + ((long) this.A01.A03()))) goto L6;
        return false;
    }
}
