package com.facebook.ads.redexgen.X;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1511bY {
    public static String[] A08;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public final StringBuilder A05;
    public final List<C1510bX> A06;
    public final List<SpannableString> A07;

    static {
        A08 = new String[]{"9L1w1wV8uajUNZnJ4CsOiYfBiqoiZfeA", "bzRqQYl6PZHe7cfIHZtstW", "iY6zgtiE4PSYe0KB82pLH9ipKgaa2WMA", "EFWNwk268AsnZ5dtWGIGOBNrPqtnFZY6", "TcLUNR3L8Jh6JezAs", "nVl3z02gaD8dKggnIOCH8XoSTId1zgut", "g04dyTW3dZEIDdz5", "CGmG3KdGn75Yn1mGp9OkuGqxGyDJVKW2"};
    }

    public C1511bY(int r3, int r4) {
        this.A06 = new ArrayList();
        this.A07 = new ArrayList();
        this.A05 = new StringBuilder();
        A0C(r3);
        this.A01 = r4;
    }

    public static /* synthetic */ int A00(C1511bY r3) {
        return r3.A03;
    }

    public static /* synthetic */ int A01(C1511bY r3, int r4) {
        r3.A04 = r4;
        return r4;
    }

    public static /* synthetic */ int A02(C1511bY r3, int r4) {
        r3.A03 = r4;
        return r4;
    }

    public static /* synthetic */ int A03(C1511bY r3, int r4) {
        r3.A02 = r4;
        return r4;
    }

    private SpannableString A04() {
        SpannableStringBuilder r8 = new SpannableStringBuilder(this.A05);
        int r7 = r8.length();
        int color = -1;
        int colorStartPosition = -1;
        int italicStartPosition = 0;
        int underlineStartPosition = -1;
        boolean r16 = false;
        int r12 = -1;
        int nextPosition = 0;
    L4:
        if (nextPosition >= this.A06.size()) goto L49;
        C1510bX r14 = this.A06.get(nextPosition);
        boolean r10 = r14.A02;
        int i3 = r14.A01;
        if (i3 != 8) goto L8;
    L18:
        int i4 = r14.A00;
        if ((nextPosition + 1) >= this.A06.size()) goto L43;
        int r3 = this.A06.get(nextPosition + 1).A00;
    L21:
        if (i4 == r3) goto L22;
        if (color == (-1)) goto L38;
        if (r10 == true) goto L38;
        A06(r8, color, i4);
        color = -1;
    L28:
        if (colorStartPosition == (-1)) goto L34;
        if (r16 == true) goto L34;
        A05(r8, colorStartPosition, i4);
        colorStartPosition = -1;
    L31:
        if (r12 == underlineStartPosition) goto L22;
        A07(r8, italicStartPosition, i4, underlineStartPosition);
        underlineStartPosition = r12;
        italicStartPosition = i4;
    L34:
        if (colorStartPosition != (-1)) goto L31;
        if (r16 == false) goto L31;
        colorStartPosition = i4;
    L38:
        if (A08[3].charAt(11) == 'A') goto L47;
        String[] r15 = A08;
        r15[6] = "tJjIxZh52Hon8r4F";
        r15[1] = "ND4XgMSJMSSQlPzUtCMwPe";
        if (color != (-1)) goto L28;
        if (r10 == false) goto L28;
        color = i4;
        goto L28
    L47:
        throw new RuntimeException();
    L22:
        nextPosition = nextPosition + 1;
        goto L4
    L43:
        r3 = r7;
        goto L21
    L8:
        if (A08[4].length() != 17) goto L10;
        A08[5] = "1HQDujgXs2rhggsqxpROWa3BmQDKwZWY";
        if (i3 != 7) goto L45;
        r16 = true;
    L15:
        if (A08[3].charAt(11) == 'A') goto L10;
        String[] r17 = A08;
        r17[6] = "iZLhIZWcPoahXagK";
        r17[1] = "cZIJ5G220c5SYRAi6VHfsR";
        if (i3 == 7) goto L18;
        r12 = AnonymousClass47.A0T()[i3];
        goto L18
    L45:
        r16 = false;
    L10:
        throw new RuntimeException();
    L49:
        if (A08[0].charAt(6) == 'V') goto L61;
        A08[5] = "uyNco8zRFQWxcg6vklYZpTh4k0kuVlEV";
        if (color == (-1)) goto L54;
    L52:
        if (color == r7) goto L54;
        A06(r8, color, r7);
    L54:
        if (colorStartPosition == (-1)) goto L57;
        if (colorStartPosition == r7) goto L57;
        A05(r8, colorStartPosition, r7);
    L57:
        if (italicStartPosition == r7) goto L60;
        A07(r8, italicStartPosition, r7, underlineStartPosition);
    L60:
        return new SpannableString(r8);
    L61:
        A08[5] = "ALGmKM0I29d69g2LjYJnhb5NsKmkABjL";
        if (color == (-1)) goto L54;
        goto L54
    }

    public static void A05(SpannableStringBuilder r3, int r4, int r5) {
        r3.setSpan(new StyleSpan(2), r4, r5, 33);
    }

    public static void A06(SpannableStringBuilder r3, int r4, int r5) {
        r3.setSpan(new UnderlineSpan(), r4, r5, 33);
    }

    public static void A07(SpannableStringBuilder r3, int r4, int r5, int r6) {
        if (r6 != (-1)) goto L5;
        return;
    L5:
        r3.setSpan(new ForegroundColorSpan(r6), r4, r5, 33);
    }

    public final C1245Tb A08(int r9) {
        int r7 = this.A02 + this.A04;
        int r3 = 32 - r7;
        SpannableStringBuilder r4 = new SpannableStringBuilder();
        int maxTextLength = 0;
    L3:
        int startPadding = this.A07.size();
        if (maxTextLength >= startPadding) goto L6;
        r4.append(N1.A0e(this.A07.get(maxTextLength), r3));
        r4.append('\n');
        maxTextLength = maxTextLength + 1;
        goto L3
    L6:
        r4.append(N1.A0e(A04(), r3));
        int startPadding2 = r4.length();
        if (startPadding2 != 0) goto L10;
        return null;
    L10:
        int startPadding3 = r4.length();
        int r6 = (32 - r7) - startPadding3;
        int startEndPaddingDelta = r7 - r6;
        if (r9 != Integer.MIN_VALUE) goto L13;
        int startPadding4 = this.A00;
        if (startPadding4 != 2) goto L36;
        int maxTextLength2 = Math.abs(startEndPaddingDelta);
        if (maxTextLength2 < 3) goto L35;
        if (r6 >= 0) goto L36;
    L35:
        r9 = 1;
    L36:
        int startPadding5 = this.A00;
        if (startPadding5 != 2) goto L40;
        if (startEndPaddingDelta <= 0) goto L40;
        r9 = 2;
    L40:
        r9 = 0;
    L13:
        switch(r9) {
            case 1: goto L29;
            case 2: goto L24;
            default: goto L14;
        };
    L14:
        float r5 = (0.8f * (r7 / 32.0f)) + 0.1f;
    L15:
        int maxTextLength3 = this.A03;
        if (maxTextLength3 <= 7) goto L20;
        int startPadding6 = this.A03;
        int maxTextLength4 = (startPadding6 - 15) - 2;
    L19:
        return new C1052Ld().A0G(r4).A0F(Layout.Alignment.ALIGN_NORMAL).A07(maxTextLength4, 1).A04(r5).A0A(r9).A0H();
    L20:
        int startPadding7 = this.A00;
        if (startPadding7 != 1) goto L23;
        int maxTextLength5 = this.A03;
        int startPadding8 = this.A01;
        maxTextLength4 = maxTextLength5 - (startPadding8 - 1);
        goto L19
    L23:
        maxTextLength4 = this.A03;
        goto L19
    L24:
        int startPadding9 = 32 - r6;
        float r8 = 0.8f * (startPadding9 / 32.0f);
        String[] r10 = A08;
        String r11 = r10[2];
        String r12 = r10[7];
        int maxTextLength6 = r11.charAt(11);
        int startPadding10 = r12.charAt(11);
        if (maxTextLength6 != startPadding10) goto L27;
        A08[0] = "5EQwUuVt08LvSMecayfpTwcmlaUcj8gt";
        r5 = r8 + 0.1f;
        goto L15
    L27:
        throw new RuntimeException();
    L29:
        r5 = 0.5f;
        goto L15
    }

    public final void A09() {
        int r3 = this.A05.length();
        if (r3 <= 0) goto L9;
        int length = r3 - 1;
        this.A05.delete(length, r3);
        int length2 = this.A06.size();
        int r4 = length2 - 1;
    L5:
        if (r4 < 0) goto L12;
        C1510bX r5 = this.A06.get(r4);
        int length3 = r5.A00;
        if (length3 != r3) goto L13;
        int length4 = r5.A00;
        r5.A00 = length4 - 1;
        r4 = r4 - 1;
        goto L5
    L13:
        return;
    L12:
        return;
    }

    public final void A0A() {
        this.A07.add(A04());
        this.A05.setLength(0);
        this.A06.clear();
        int r4 = Math.min(this.A01, this.A03);
    L3:
        int numRows = this.A07.size();
        if (numRows < r4) goto L10;
        List<SpannableString> r3 = this.A07;
        if (A08[4].length() != 17) goto L8;
        String[] r5 = A08;
        r5[2] = "wHJCFsjRLmJYmOGCiYb2btDMgDXd1Srk";
        r5[7] = "2mSpReiYVVDYMy0V4w8ODhLzaW3OOfiX";
        r3.remove(0);
        goto L3
    L8:
        throw new RuntimeException();
    }

    public final void A0B(char r3) {
        if (this.A05.length() >= 32) goto L6;
        this.A05.append(r3);
        return;
    }

    public final void A0C(int r3) {
        this.A00 = r3;
        this.A06.clear();
        this.A07.clear();
        this.A05.setLength(0);
        this.A03 = 15;
        this.A02 = 0;
        this.A04 = 0;
    }

    public final void A0D(int r3) {
        this.A00 = r3;
    }

    public final void A0E(int r3) {
        this.A01 = r3;
    }

    public final void A0F(int r4, boolean r5) {
        this.A06.add(new C1510bX(r4, r5, this.A05.length()));
    }

    public final boolean A0G() {
        if (this.A06.isEmpty() == true) goto L5;
    L10:
        return false;
    L5:
        if (this.A07.isEmpty() == false) goto L10;
        StringBuilder r3 = this.A05;
        String[] r4 = A08;
        String r5 = r4[2];
        String r6 = r4[7];
        if (r5.charAt(11) != r6.charAt(11)) goto L9;
        A08[5] = "ZUB0lQjssyACEg1ILMogw129NIO2tx51";
        if (r3.length() != 0) goto L10;
        return true;
    L9:
        throw new RuntimeException();
    }
}
