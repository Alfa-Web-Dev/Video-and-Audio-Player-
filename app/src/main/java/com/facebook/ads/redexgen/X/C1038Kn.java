package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1038Kn {
    public static String[] A0B;
    public final Uri A00;
    public final List<Integer> A01;

    @Deprecated
    public final List<Integer> A02;
    public final Map<String, String> A03;

    @Deprecated
    public final Map<String, String> A04;
    public final UUID A05;

    @Deprecated
    public final UUID A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final byte[] A0A;

    static {
        A0B = new String[]{"CV9ttkJq3ipdAno9FVpa1HA41J1PWgDh", "rBesQKLgUcAICtTUEuecmf5xJI", "HSkINxU2kHpDcnJDZ6xO9F0rp8Jhn8Fi", "Bu5RNgDc8cMmdbWjH4vROtdgFRuK2", "YIlYmgvctRxwzrPFtqaY5akZVKoG0jIf", "N5B1fPV5pszdfZlE0JOlbbHuG1", "6nFeB27B536obMNdJTJPxmpNNIcKbaZ9", "BrriBCweICjgAKfZwzdv6atPGc0qK3AC"};
    }

    public C1038Kn(C1037Km r3) {
        if (C1037Km.A06(r3) == true) goto L5;
    L6:
        boolean r4 = true;
    L7:
        AbstractC1062Ln.A08(r4);
        this.A05 = (UUID) AbstractC1062Ln.A01(C1037Km.A03(r3));
        this.A06 = this.A05;
        this.A00 = C1037Km.A00(r3);
        this.A04 = C1037Km.A02(r3);
        this.A03 = C1037Km.A02(r3);
        this.A08 = C1037Km.A04(r3);
        this.A07 = C1037Km.A06(r3);
        this.A09 = C1037Km.A05(r3);
        this.A02 = C1037Km.A01(r3);
        this.A01 = C1037Km.A01(r3);
        if (C1037Km.A07(r3) == null) goto L12;
        byte[] r5 = Arrays.copyOf(C1037Km.A07(r3), C1037Km.A07(r3).length);
    L10:
        this.A0A = r5;
        return;
    L12:
        r5 = null;
        goto L10
    L5:
        if (C1037Km.A00(r3) != null) goto L6;
        r4 = false;
        goto L7
    }

    public /* synthetic */ C1038Kn(C1037Km r3, C1031Kg r4) {
        this(r3);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof C1038Kn) == true) goto L8;
        return false;
    L8:
        C1038Kn r6 = (C1038Kn) r5;
        String[] r3 = A0B;
        String r4 = r3[2];
        String r7 = r3[0];
        if (r4.charAt(10) != r7.charAt(10)) goto L11;
        A0B[6] = "Dg1eXUJpsBymVZ3fzPBjIHErZnSmbnCn";
        if (this.A05.equals(r6.A05) == true) goto L15;
    L29:
        return false;
    L15:
        if (N1.A1E(this.A00, r6.A00) == false) goto L29;
        if (N1.A1E(this.A03, r6.A03) == false) goto L29;
        if (this.A08 != r6.A08) goto L29;
        if (this.A07 != r6.A07) goto L29;
        if (this.A09 != r6.A09) goto L29;
        if (this.A01.equals(r6.A01) == false) goto L29;
        if (Arrays.equals(this.A0A, r6.A0A) == false) goto L29;
        return true;
    L11:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int r3 = this.A05.hashCode() * 31;
        if (this.A00 == null) goto L7;
        int r4 = this.A00.hashCode();
    L6:
        return ((((((((((((r3 + r4) * 31) + this.A03.hashCode()) * 31) + (this.A08 ? 1 : 0)) * 31) + (this.A07 ? 1 : 0)) * 31) + (this.A09 ? 1 : 0)) * 31) + this.A01.hashCode()) * 31) + Arrays.hashCode(this.A0A);
    L7:
        r4 = 0;
        goto L6
    }
}
