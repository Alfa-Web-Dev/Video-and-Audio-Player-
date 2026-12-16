package com.facebook.ads.redexgen.X;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class A2 extends AbstractC1336Wv<String> {
    public static String[] A05;
    public int A00;
    public int A01;
    public final A6 A02;
    public final CharSequence A03;
    public final boolean A04;

    public abstract int A04(int separatorPosition);

    public abstract int A05(int start);

    static {
        A05 = new String[]{"2xW3kd", "ItxLKCV0qT0JgVEhPjz9I0UOKkeNO6MC", "reZhQuzuKxFTxjjIoF3F5uff5mDBgPTu", "iHaWKUzPsyFHihAiZvevOhQteLn4AZBQ", "kBMKziHFvZIHqNb3mqBnk8oLLuCTGe87", "qxtoa2UG", "B8454eguXHwuAIxBTnZZVRLW8YwR1MnO", "PjaXngqAvgHh46C2Zn5dhpjL0FZhguKL"};
    }

    public A2(WA splitter, CharSequence toSplit) {
        this.A01 = 0;
        this.A02 = WA.A01(splitter);
        this.A04 = WA.A05(splitter);
        this.A00 = WA.A00(splitter);
        this.A03 = toSplit;
    }

    @CheckForNull
    private final String A00() {
        int r5 = this.A01;
    L3:
        int nextStart = this.A01;
        if (nextStart == (-1)) goto L50;
        int nextStart2 = this.A01;
        int separatorPosition = A05(nextStart2);
        int start = A05[7].charAt(11);
        if (start == 110) goto L48;
        String[] r3 = A05;
        r3[0] = "xQIWDz";
        r3[5] = "P0OjvAdK";
        if (separatorPosition != (-1)) goto L36;
        separatorPosition = this.A03.length();
        this.A01 = -1;
    L10:
        int nextStart3 = this.A01;
        if (nextStart3 == r5) goto L12;
    L15:
        if (r5 >= separatorPosition) goto L23;
        boolean r7 = this.A02.A09(this.A03.charAt(r5));
        int start2 = A05[6].charAt(18);
        if (start2 == 90) goto L20;
        if (r7 == false) goto L23;
    L19:
        r5 = r5 + 1;
        goto L15
    L20:
        A05[6] = "wRjUoCepA1IDSUo1hQZMmXs1s8PJmBMO";
        if (r7 == true) goto L19;
    L23:
        if (separatorPosition <= r5) goto L33;
        A6 r6 = this.A02;
        int start3 = A05[7].charAt(11);
        if (start3 == 110) goto L29;
        String[] r8 = A05;
        r8[0] = "ZEPEAe";
        r8[5] = "XllPSEBY";
        int nextStart4 = separatorPosition - 1;
        if (r6.A09(this.A03.charAt(nextStart4)) == false) goto L33;
    L28:
        separatorPosition = separatorPosition - 1;
        goto L23
    L29:
        int nextStart5 = separatorPosition - 1;
        if (r6.A09(this.A03.charAt(nextStart5)) == true) goto L28;
    L33:
        if (this.A04 == false) goto L37;
        if (r5 != separatorPosition) goto L37;
        r5 = this.A01;
    L37:
        int nextStart6 = this.A00;
        if (nextStart6 != 1) goto L44;
        separatorPosition = this.A03.length();
        this.A01 = -1;
    L40:
        if (separatorPosition <= r5) goto L46;
        int nextStart7 = separatorPosition - 1;
        if (this.A02.A09(this.A03.charAt(nextStart7)) == false) goto L46;
        separatorPosition = separatorPosition - 1;
    L46:
        return this.A03.subSequence(r5, separatorPosition).toString();
    L44:
        int nextStart8 = this.A00;
        this.A00 = nextStart8 - 1;
        goto L46
    L12:
        int nextStart9 = this.A01;
        this.A01 = nextStart9 + 1;
        int start4 = this.A01;
        int nextStart10 = this.A03.length();
        if (start4 <= nextStart10) goto L3;
        this.A01 = -1;
        goto L3
    L36:
        int nextStart11 = A04(separatorPosition);
        this.A01 = nextStart11;
        goto L10
    L48:
        throw new RuntimeException();
    L50:
        return A02();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1336Wv
    @CheckForNull
    public final /* bridge */ /* synthetic */ String A03() {
        return A00();
    }
}
